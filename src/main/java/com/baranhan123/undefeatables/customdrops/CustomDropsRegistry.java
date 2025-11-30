package com.baranhan123.undefeatables.customdrops;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import com.baranhan123.undefeatables.Main;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import net.minecraftforge.fml.loading.FMLPaths;

public class CustomDropsRegistry {

	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    public static final File JSON_DIR = new File(FMLPaths.CONFIGDIR.get().toFile() + "/undefeatables/customdrops");
    
    public static CustomDropsEntry custom_drops_entry;
    
    public static void loadResourceEntries () {
        if (!JSON_DIR.exists()) {
            JSON_DIR.mkdirs();
            
            String[] items1 = {
            	"minecraft:iron_ingot:0-15:0-350",
            	"minecraft:diamond:17-28:0-350"};
            
            String[] items2 = {
    			"minecraft:iron_ingot:0-15:0-350"};
            
            String[] items3 = {
    			"minecraft:iron_ingot:0-15:0-350"};
            
            String[] items4 = {
    			"minecraft:iron_ingot:0-15:0-350"};
            
            custom_drops_entry = new CustomDropsEntry(items1, items2, items3, items4);
            
            try(FileWriter writer = new FileWriter(new File(JSON_DIR, "custom_drops" + ".json"))) {
                 GSON.toJson(custom_drops_entry, writer);
                 writer.flush();
              } catch (IOException e) {
                 e.printStackTrace();
            }
            return;
        }
        for (final File file : JSON_DIR.listFiles()) {
            final String fileName = file.getName();
            if (fileName.endsWith(".json")) {
                try (FileReader json = new FileReader(file)) {
                    final CustomDropsEntry entry = GSON.fromJson(json, CustomDropsEntry.class);
                    if (entry != null) {
                    	custom_drops_entry = entry;
                    } else {
                        Main.LOGGER.error("Could not load undefeatable entry from {}.", fileName);
                    }
                } catch (final Exception e) {
                	Main.LOGGER.error("Unable to load file {}. Please make sure it's a valid json.", fileName);
                	Main.LOGGER.catching(e);
                }
            } else {
            	Main.LOGGER.error("Found invalid file {} in the undefeatable config folder. It must be a .json file!", fileName);
            }
        }
    }
	
}
