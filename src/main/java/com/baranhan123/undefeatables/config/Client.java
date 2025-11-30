package com.baranhan123.undefeatables.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class Client {


	public static ForgeConfigSpec.IntValue particleThickness;

	public static ForgeConfigSpec.BooleanValue particleToggle;
	
	public static void init(ForgeConfigSpec.Builder client)
	{
		client.comment("Client Config");

		particleThickness = client
				.comment("Particle thickness for undefeatables.")
				.defineInRange("client.particleThickness", 10, 1, 20);

		particleToggle = client
				.comment("Toggles particle effects for undefeatables.")
				.define("client.particleToggle", true);

		
	}
	
}
