package com.baranhan123.undefeatables.blacklist;

import java.util.ArrayList;
import java.util.List;

import com.google.gson.annotations.Expose;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.registries.ForgeRegistries;

public class BlacklistEntry {
	
	@Expose
    private String[] mobBlacklist;
    
    
	public BlacklistEntry(String[] mobBlacklist) {
		this.mobBlacklist = mobBlacklist;
	}
	
	public String[] getMobs() {
		return mobBlacklist;
	}
	
	public List<EntityType<?>> getTypesFromStrings(String[] inputs) {
        final List<EntityType<?>> types = new ArrayList<>();
        for(String input : inputs) {
        	final String[] parts = input.split(":");
            if (parts.length > 1) {
            	final ResourceLocation itemLocation = new ResourceLocation(parts[0], parts[1]);
              	EntityType<?> type = ForgeRegistries.ENTITY_TYPES.getValue(itemLocation);
              	if(type != null) {
              		types.add(type);
              	}
            }
        }
        return types;
    }
	
}
