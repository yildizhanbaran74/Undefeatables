package com.baranhan123.undefeatables.blacklist;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import com.baranhan123.undefeatables.Main;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import net.minecraftforge.fml.loading.FMLPaths;

public class BlacklistRegistry {

	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    public static final File JSON_DIR = new File(FMLPaths.CONFIGDIR.get().toFile() + "/undefeatables/blacklist");
    
    public static BlacklistEntry blacklist_entry;
    
    public static void loadResourceEntries() {
        if (!JSON_DIR.exists()) {
            JSON_DIR.mkdirs();
            
            String[] entities = {
            	"minecraft:pig",
            	"minecraft:cow"};
            
            blacklist_entry = new BlacklistEntry(entities);
            
            try(FileWriter writer = new FileWriter(new File(JSON_DIR, "mob_blacklist" + ".json"))) {
                 GSON.toJson(blacklist_entry, writer);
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
                    final BlacklistEntry entry = GSON.fromJson(json, BlacklistEntry.class);
                    if (entry != null) {
                    	blacklist_entry = entry;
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
