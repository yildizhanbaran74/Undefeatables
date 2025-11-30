package com.baranhan123.undefeatables.config;

import java.io.File;

import com.electronwill.nightconfig.core.file.CommentedFileConfig;
import com.electronwill.nightconfig.core.io.WritingMode;

import net.minecraftforge.common.ForgeConfigSpec;

public class Config 
{
	
	private static final ForgeConfigSpec.Builder buildercommon = new ForgeConfigSpec.Builder();
	public static final ForgeConfigSpec configcommon;

	private static final ForgeConfigSpec.Builder builderclient = new ForgeConfigSpec.Builder();
	public static final ForgeConfigSpec configclient;

	static 
	{
		Common.init(buildercommon);
		configcommon = buildercommon.build();

		Client.init(builderclient);
		configclient = builderclient.build();
	}
	
	public static void loadConfig(ForgeConfigSpec config, String path)
	{
		final CommentedFileConfig file = CommentedFileConfig.builder(new File(path)).sync().autosave().writingMode(WritingMode.REPLACE).build();
		file.load();
		config.setConfig(file);
	}
	

}
