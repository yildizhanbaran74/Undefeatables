package com.baranhan123.undefeatables.handlers;

import java.util.Random;

import com.baranhan123.undefeatables.blacklist.BlacklistRegistry;
import com.baranhan123.undefeatables.config.Common;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class MobCreationHandler 
{

	@SubscribeEvent
	public void onSpawn(EntityJoinLevelEvent e) {
		if(!e.getEntity().level.isClientSide) {
			if(!(e.getEntity() instanceof EnderMan) &&
			   !(e.getEntity() instanceof WitherBoss) &&
			   !(e.getEntity() instanceof EnderDragon) &&
			   !(e.getEntity() instanceof Creeper) &&
			   !(e.getEntity() instanceof Player) &&
			    (e.getEntity() instanceof Monster))
			{
				boolean flag = true;
				for(EntityType<?> type : BlacklistRegistry.blacklist_entry.getTypesFromStrings(BlacklistRegistry.blacklist_entry.getMobs())) {
					if(e.getEntity().getType() == type) {
						flag = false;
					}
				}
				if(flag) {
					if (new Random().nextInt(Common.spawningChanceIn.get())< Common.spawningChance.get()) {
						CompoundTag nbt = e.getEntity().getPersistentData();
						nbt.putBoolean("isUndefeatable", true);
						if(new Random().nextInt(100)+1<60)nbt.putInt("tier", 1);
						else if(new Random().nextInt(100)+1<60)nbt.putInt("tier", 2);
						else if(new Random().nextInt(100)+1<70)nbt.putInt("tier", 3);
						else nbt.putInt("tier", 4);
						nbt.putFloat("attackDamage", (float)Common.attackDamagePerTier.get().doubleValue());
						nbt.putFloat("health", (float)Common.healthPerTier.get().doubleValue());
						nbt.putDouble("armor", Common.armorPerTier.get().doubleValue());
						nbt.putDouble("armorT", Common.armorToughnessPerTier.get().doubleValue());
						if(nbt.getInt("tier")==1)nbt.putString("tiercolor", ChatFormatting.GREEN + "");
						if(nbt.getInt("tier")==2)nbt.putString("tiercolor", ChatFormatting.GOLD + "");
						if(nbt.getInt("tier")==3)nbt.putString("tiercolor", ChatFormatting.RED + "");
						if(nbt.getInt("tier")==4)nbt.putString("tiercolor", ChatFormatting.DARK_PURPLE + "");
						if(nbt.getInt("tier")==1)((LivingEntity) e.getEntity()).setItemSlot(EquipmentSlot.HEAD, new ItemStack(Items.GREEN_BANNER));
						if(nbt.getInt("tier")==2)((LivingEntity) e.getEntity()).setItemSlot(EquipmentSlot.HEAD, new ItemStack(Items.YELLOW_BANNER));
						if(nbt.getInt("tier")==3)((LivingEntity) e.getEntity()).setItemSlot(EquipmentSlot.HEAD, new ItemStack(Items.RED_BANNER));
						if(nbt.getInt("tier")==4)((LivingEntity) e.getEntity()).setItemSlot(EquipmentSlot.HEAD, new ItemStack(Items.PURPLE_BANNER));
					// !!!!!!!!!
						AttributeInstance health = ((LivingEntity) e.getEntity()).getAttribute(Attributes.MAX_HEALTH);
						AttributeInstance speed = ((LivingEntity) e.getEntity()).getAttribute(Attributes.MOVEMENT_SPEED);
						AttributeInstance armor = ((LivingEntity) e.getEntity()).getAttribute(Attributes.ARMOR);
						AttributeInstance armorT = ((LivingEntity) e.getEntity()).getAttribute(Attributes.ARMOR_TOUGHNESS);
						AttributeInstance attackD = ((LivingEntity) e.getEntity()).getAttribute(Attributes.ATTACK_DAMAGE);
					// !!!!!!!!!
						health.setBaseValue(nbt.getFloat("health")*nbt.getInt("tier"));
						speed.setBaseValue(speed.getBaseValue() + ((speed.getBaseValue()/5d)* (float)nbt.getInt("tier")));
						armor.setBaseValue(nbt.getDouble("armor")*nbt.getInt("tier"));
						armorT.setBaseValue(nbt.getDouble("armor")*nbt.getInt("tier"));
						attackD.setBaseValue(nbt.getFloat("attackDamage")*nbt.getInt("tier"));
						((LivingEntity) e.getEntity()).heal(nbt.getFloat("health")*nbt.getInt("tier"));
						e.getEntity().setCustomNameVisible(true);
						Component finalname = Component.literal(nbt.getString("tiercolor") + MethodHelper.returnRandomName());
						e.getEntity().setCustomName(finalname);
					}
				}
			}
		
		}
	}
}
