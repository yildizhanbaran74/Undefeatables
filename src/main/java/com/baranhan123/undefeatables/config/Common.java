package com.baranhan123.undefeatables.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class Common {

	public static ForgeConfigSpec.DoubleValue healthPerTier;
	public static ForgeConfigSpec.DoubleValue attackDamagePerTier;
	public static ForgeConfigSpec.DoubleValue armorPerTier;
	public static ForgeConfigSpec.DoubleValue armorToughnessPerTier;
	public static ForgeConfigSpec.IntValue spawningChance;
	public static ForgeConfigSpec.IntValue spawningChanceIn;
	
	public static void init(ForgeConfigSpec.Builder common) 
	{
		common.comment("Common Config");
		
		healthPerTier = common
				.comment("Health bonus per tier.")
				.defineInRange("common.healthPerTier", 150.0D, 1.0D, 258.0D);
		
		attackDamagePerTier = common
				.comment("Attack damage bonus per tier.")
				.defineInRange("common.attackDamagePerTier", 3.5D, 1.0D, 20.0D);
		
		armorPerTier = common
				.comment("Armor bonus per tier.")
				.defineInRange("common.armorPerTier", 7.5D, 0.0D, 20.0D);
		
		armorToughnessPerTier = common
				.comment("Armor toughness bonus per tier.")
				.defineInRange("common.armorToughnessPerTier", 5.0D, 0.0D, 20.0D);
		
		spawningChance = common
				.comment("Spawning chance.")
				.defineInRange("common.spawningChance", 1, 1, Integer.MAX_VALUE);
		
		spawningChanceIn = common
				.comment("Spawning chance in.")
				.defineInRange("common.spawningChanceIn", 250, 1, Integer.MAX_VALUE);
		
	}
	
}
