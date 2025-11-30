package com.baranhan123.undefeatables.handlers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import com.baranhan123.undefeatables.networking.Networking;
import com.baranhan123.undefeatables.networking.ParticlePacket;
import com.baranhan123.undefeatables.networking.SyncValues;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.TickEvent.PlayerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.network.PacketDistributor;

public class TickHandler 
{

	@SubscribeEvent
	public void searchMobsAndApply(PlayerTickEvent e) {
		if(!e.player.level.isClientSide) {
			Player player = e.player;
			List<Entity> undefeatableList = new ArrayList<Entity>();
			List<Entity> entityList = MethodHelper.getEntitiesInRadius(player, 30);
			Map<Entity, Integer> entityMap = new HashMap<Entity, Integer>();
			for(Entity en: entityList) {
				if(MethodHelper.isUndefeatable(en)) {
					undefeatableList.add(en);
				}
			}
			if(undefeatableList.isEmpty()) {
				MethodHelper.setBossbar(player, false);
				Networking.INSTANCE.send(PacketDistributor.PLAYER.with(() -> ((ServerPlayer)player) ), new SyncValues(MethodHelper.getInheritedDefaultHealth(player),
						MethodHelper.getInheritedMaxHealth(player), MethodHelper.getInheritedTier(player), MethodHelper.isBossbarOn(player), MethodHelper.getInheritedName(player)));
				return;
			}
			else MethodHelper.setBossbar(player, true);
			for(Entity en: undefeatableList) {
				int distance = (int)MethodHelper.getDistanceTo(en, player);
				entityMap.put(en, distance);
				Networking.INSTANCE.send(PacketDistributor.PLAYER.with(() -> ((ServerPlayer)player) ), new ParticlePacket(en.getX(), en.getY()-1, en.getZ(), en.getBbHeight(), en.getBbWidth(), MethodHelper.getTier(en)));
			}
			Entry<Entity, Integer> min = null;
			for(Entry<Entity, Integer> entry: entityMap.entrySet()) {
				if(min == null || min.getValue() > entry.getValue()) {
					min = entry;
				}
			}
			if(MethodHelper.getInheritedDefaultHealth(player) != ((LivingEntity)min.getKey()).getHealth()) {
				MethodHelper.setInheritedDefaultHealth(player, ((LivingEntity)min.getKey()).getHealth());
			}
			if(MethodHelper.getInheritedMaxHealth(player) != ((LivingEntity)min.getKey()).getMaxHealth()) {
				MethodHelper.setInheritedMaxHealth(player, ((LivingEntity)min.getKey()).getMaxHealth());
			}
			if(MethodHelper.getInheritedTier(player) != MethodHelper.getTier(min.getKey())) {
				MethodHelper.setInheritedTier(player, MethodHelper.getTier(min.getKey()));
			}
			if(!MethodHelper.getInheritedName(player).contains(((LivingEntity)min.getKey()).getDisplayName().getString())) {
				MethodHelper.setInheritedName(player, ((LivingEntity)min.getKey()).getDisplayName().getString());
			}
			Networking.INSTANCE.send(PacketDistributor.PLAYER.with(() -> ((ServerPlayer)player) ), new SyncValues(MethodHelper.getInheritedDefaultHealth(player),
					MethodHelper.getInheritedMaxHealth(player), MethodHelper.getInheritedTier(player), MethodHelper.isBossbarOn(player), MethodHelper.getInheritedName(player)));
		}

	}
	
	
}
