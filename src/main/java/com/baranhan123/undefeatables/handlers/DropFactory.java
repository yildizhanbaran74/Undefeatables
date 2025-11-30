package com.baranhan123.undefeatables.handlers;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Random;

import net.minecraft.core.Registry;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraftforge.registries.ForgeRegistries;

public class DropFactory {

	private ItemStack item = ItemStack.EMPTY;
	private final int tier;

	private Collection<Item> possibilities = new ArrayList<>();
	
	public DropFactory(int tier) {
		this.tier = tier;
		setPossibilities(this.tier);
	}

	public ItemStack getItem() {
		return item;
	}

	public void setItem(ItemStack item) {
		this.item = item;
	}
	
	public void clear() {
		this.item.setCount(0);
		this.possibilities.clear();
	}
	
	public void generate() {
		ItemStack stack = generateStack();
		this.item = stack;
		enchantByType();
	}
	
	private Item rollPossibleItems() {
		Random rnd = new Random();
		int i = rnd.nextInt(possibilities.size());
		return (Item)possibilities.toArray()[i];
	}
	
	public ItemStack generateStack() {
		return new ItemStack(rollPossibleItems());
	}
	
	public void enchantByType() {
		if(item.getItem() instanceof ArmorItem) {
			Random rnd = new Random();
			int chance = rnd.nextInt(4)+1;
			if(chance == 1)item.enchant(Enchantments.BLAST_PROTECTION, rnd.nextInt(tier)+1);
			if(chance == 2)item.enchant(Enchantments.PROJECTILE_PROTECTION, rnd.nextInt(tier)+1);
			if(chance == 3)item.enchant(Enchantments.FIRE_PROTECTION, rnd.nextInt(tier)+1);
			if(chance == 4)item.enchant(Enchantments.ALL_DAMAGE_PROTECTION, rnd.nextInt(tier)+1);
			if(rnd.nextInt(10)+1 < 6)item.enchant(Enchantments.UNBREAKING, rnd.nextInt(3)+1);
			if(rnd.nextInt(6)+1 < 3 && Registry.ITEM.getKey(item.getItem()).getPath().contains("chestplate"))item.enchant(Enchantments.THORNS, rnd.nextInt(tier)+1);
			if(rnd.nextInt(15)+1 < 3 && Registry.ITEM.getKey(item.getItem()).getPath().contains("boots"))item.enchant(Enchantments.FALL_PROTECTION, rnd.nextInt(tier)+1);
		}
		else {
			if(Registry.ITEM.getKey(item.getItem()).getPath().contains("sword")) {
				Random rnd = new Random();
				int chance = rnd.nextInt(3)+1;
				if(chance == 1)item.enchant(Enchantments.SHARPNESS, rnd.nextInt(tier)+1);
				if(chance == 2)item.enchant(Enchantments.SMITE, rnd.nextInt(tier)+1);
				if(chance == 3)item.enchant(Enchantments.BANE_OF_ARTHROPODS, rnd.nextInt(tier)+1);
				if(rnd.nextInt(10)+1 < 6)item.enchant(Enchantments.UNBREAKING, rnd.nextInt(3)+1);
				if(rnd.nextInt(10)+1 < 3)item.enchant(Enchantments.FIRE_ASPECT, rnd.nextInt(2)+1);
				if(rnd.nextInt(15)+1 < 2)item.enchant(Enchantments.SWEEPING_EDGE, rnd.nextInt(3)+1);
				if(rnd.nextInt(15)+1 < 2)item.enchant(Enchantments.KNOCKBACK, rnd.nextInt(2)+1);
				if(rnd.nextInt(15)+1 < 1)item.enchant(Enchantments.MOB_LOOTING, rnd.nextInt(3)+1);
			}
			else if(Registry.ITEM.getKey(item.getItem()).getPath().contains("shovel") || Registry.ITEM.getKey(item.getItem()).getPath().contains("pickaxe")) {
				Random rnd = new Random();
				item.enchant(Enchantments.BLOCK_EFFICIENCY, rnd.nextInt(tier)+2);
				if(rnd.nextInt(10)+1 < 7)item.enchant(Enchantments.BLOCK_FORTUNE, rnd.nextInt(3)+1);
				if(rnd.nextInt(10)+1 < 6)item.enchant(Enchantments.UNBREAKING, rnd.nextInt(3)+1);
				if(rnd.nextInt(10)+1 < 1)item.enchant(Enchantments.SILK_TOUCH, 1);
			}
			else if(Registry.ITEM.getKey(item.getItem()).getPath().contains("axe")) {
				Random rnd = new Random();
				if(rnd.nextInt(2)+1==1) {
					int chance = rnd.nextInt(3)+1;
					if(chance == 1)item.enchant(Enchantments.SHARPNESS, rnd.nextInt(tier)+1);
					if(chance == 2)item.enchant(Enchantments.SMITE, rnd.nextInt(tier)+1);
					if(chance == 3)item.enchant(Enchantments.BANE_OF_ARTHROPODS, rnd.nextInt(tier)+1);
					if(rnd.nextInt(10)+1 < 6)item.enchant(Enchantments.UNBREAKING, rnd.nextInt(3)+1);
					if(rnd.nextInt(10)+1 < 3)item.enchant(Enchantments.FIRE_ASPECT, rnd.nextInt(2)+1);
					if(rnd.nextInt(15)+1 < 2)item.enchant(Enchantments.KNOCKBACK, rnd.nextInt(2)+1);
					if(rnd.nextInt(15)+1 < 1)item.enchant(Enchantments.MOB_LOOTING, rnd.nextInt(3)+1);
				}
				else {
					item.enchant(Enchantments.BLOCK_EFFICIENCY, rnd.nextInt(tier)+2);
					if(rnd.nextInt(10)+1 < 7)item.enchant(Enchantments.BLOCK_FORTUNE, rnd.nextInt(3)+1);
					if(rnd.nextInt(10)+1 < 6)item.enchant(Enchantments.UNBREAKING, rnd.nextInt(3)+1);
					if(rnd.nextInt(10)+1 < 1)item.enchant(Enchantments.SILK_TOUCH, 1);
				}
			}
		}
	}
	
	public void setPossibilities(int tier) {
		if(tier == 1) {
			possibilities.add(Items.IRON_AXE);
			possibilities.add(Items.IRON_SWORD);
			possibilities.add(Items.IRON_SHOVEL);
			possibilities.add(Items.IRON_PICKAXE);
			possibilities.add(Items.IRON_HELMET);
			possibilities.add(Items.IRON_CHESTPLATE);
			possibilities.add(Items.IRON_LEGGINGS);
			possibilities.add(Items.IRON_BOOTS);
		}
		if(tier == 2) {
			possibilities.add(Items.IRON_AXE);
			possibilities.add(Items.IRON_SWORD);
			possibilities.add(Items.IRON_SHOVEL);
			possibilities.add(Items.IRON_PICKAXE);
			possibilities.add(Items.IRON_HELMET);
			possibilities.add(Items.IRON_CHESTPLATE);
			possibilities.add(Items.IRON_LEGGINGS);
			possibilities.add(Items.IRON_BOOTS);
			possibilities.add(Items.DIAMOND_AXE);
			possibilities.add(Items.DIAMOND_SWORD);
			possibilities.add(Items.DIAMOND_SHOVEL);
			possibilities.add(Items.DIAMOND_PICKAXE);
			possibilities.add(Items.DIAMOND_HELMET);
			possibilities.add(Items.DIAMOND_CHESTPLATE);
			possibilities.add(Items.DIAMOND_LEGGINGS);
			possibilities.add(Items.DIAMOND_BOOTS);
		}
		if(tier == 3) {
			possibilities.add(Items.DIAMOND_AXE);
			possibilities.add(Items.DIAMOND_SWORD);
			possibilities.add(Items.DIAMOND_SHOVEL);
			possibilities.add(Items.DIAMOND_PICKAXE);
			possibilities.add(Items.DIAMOND_HELMET);
			possibilities.add(Items.DIAMOND_CHESTPLATE);
			possibilities.add(Items.DIAMOND_LEGGINGS);
			possibilities.add(Items.DIAMOND_BOOTS);
		}
		if(tier == 4) {
			possibilities.add(Items.DIAMOND_AXE);
			possibilities.add(Items.DIAMOND_SWORD);
			possibilities.add(Items.DIAMOND_SHOVEL);
			possibilities.add(Items.DIAMOND_PICKAXE);
			possibilities.add(Items.DIAMOND_HELMET);
			possibilities.add(Items.DIAMOND_CHESTPLATE);
			possibilities.add(Items.DIAMOND_LEGGINGS);
			possibilities.add(Items.DIAMOND_BOOTS);
			possibilities.add(Items.NETHERITE_AXE);
			possibilities.add(Items.NETHERITE_SWORD);
			possibilities.add(Items.NETHERITE_SHOVEL);
			possibilities.add(Items.NETHERITE_PICKAXE);
			possibilities.add(Items.NETHERITE_HELMET);
			possibilities.add(Items.NETHERITE_CHESTPLATE);
			possibilities.add(Items.NETHERITE_LEGGINGS);
			possibilities.add(Items.NETHERITE_BOOTS);
			for(Item i : ForgeRegistries.ITEMS.getValues()) {
				if(Registry.ITEM.getKey(i).getPath().contains("enderium_axe")||
					Registry.ITEM.getKey(i).getPath().contains("enderium_sword")||
					Registry.ITEM.getKey(i).getPath().contains("enderium_shovel")||
					Registry.ITEM.getKey(i).getPath().contains("enderium_pickaxe")||
					Registry.ITEM.getKey(i).getPath().contains("enderium_helmet")||
					Registry.ITEM.getKey(i).getPath().contains("enderium_chestplate")||
					Registry.ITEM.getKey(i).getPath().contains("enderium_leggings")||
					Registry.ITEM.getKey(i).getPath().contains("enderium_boots"))possibilities.add(i);
			}
		}
	}
	
}
