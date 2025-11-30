package com.baranhan123.undefeatables.handlers;

import com.baranhan123.undefeatables.Main;
import com.baranhan123.undefeatables.customdrops.CustomDropsRegistry;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class MobDeathHandler {

	@SubscribeEvent
	public void onMonsterDeath(LivingDeathEvent e) {
		if(!e.getEntity().level.isClientSide) {
			if(MethodHelper.isUndefeatable(e.getEntity())) {
				DropFactory dropFactory = new DropFactory(MethodHelper.getTier(e.getEntity()));
				dropFactory.generate();
				ItemStack stack = dropFactory.getItem().copy();
				ItemEntity ie = new ItemEntity(e.getEntity().level, e.getEntity().getX(), e.getEntity().getY(), e.getEntity().getZ(), stack);
				e.getEntity().level.addFreshEntity(ie);
				dropFactory.clear();
				
				//// FOR CUSTOM DROPS ////
				
				int tier = MethodHelper.getTier(e.getEntity());
				String[] inputs = CustomDropsRegistry.custom_drops_entry.getDrops(tier);
				for(String input : inputs) {
					String[] parts = input.split(":");
					String amountVal = parts[2];
					String[] amountParts = amountVal.split("-");
					int minAmount = Integer.parseInt(amountParts[0]);
					int maxAmount = Integer.parseInt(amountParts[1]);
					String chanceVal = parts[3];
					String[] chanceParts = chanceVal.split("-");
					int chance = Integer.parseInt(chanceParts[0]);
					int chanceIn = Integer.parseInt(chanceParts[1]);
					Item item = CustomDropsRegistry.custom_drops_entry.getItemFromString(input);
					if(Main.RAND.nextInt(chanceIn)<chance) {
						ItemStack generated = new ItemStack(item, Main.RAND.nextInt(maxAmount-minAmount+1)+minAmount);
						ItemEntity itemEntity = new ItemEntity(e.getEntity().level, e.getEntity().getX(), e.getEntity().getY(), e.getEntity().getZ(), generated);
						e.getEntity().level.addFreshEntity(itemEntity);
					}
				}
				
				//////////////////////////
			}
		}
	}
	
}
