package com.baranhan123.undefeatables.customdrops;

import java.util.ArrayList;
import java.util.List;

import com.google.gson.annotations.Expose;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.ForgeRegistries;

public class CustomDropsEntry {
	
	@Expose
    private String[] tier1drops;
    
	@Expose
    private String[] tier2drops;
    
	@Expose
    private String[] tier3drops;
    
	@Expose
    private String[] tier4drops;
    
	public CustomDropsEntry(String[] tier1drops, String[] tier2drops, String[] tier3drops, String[] tier4drops) {
		this.tier1drops = tier1drops;
		this.tier2drops = tier2drops;
		this.tier3drops = tier3drops;
		this.tier4drops = tier4drops;
	}
	
	public String[] getDrops(int operation) {
		if(operation==1)return tier1drops;
		if(operation==2)return tier2drops;
		if(operation==3)return tier3drops;
		if(operation==4)return tier4drops;
		else return tier1drops;
	}
	
	public List<Item> getItemsFromString(String[] inputs) {
        final List<Item> items = new ArrayList<>();
        for(String input : inputs) {
        	final String[] parts = input.split(":");
            if (parts.length > 1) {
            	final ResourceLocation itemLocation = new ResourceLocation(parts[0], parts[1]);
              	Item item = ForgeRegistries.ITEMS.getValue(itemLocation);
              	if(item != null) {
              		items.add(item);
              	}
            }
        }
        return items;
    }
	
	public Item getItemFromString(String input) {
        Item items = null;
        final String[] parts = input.split(":");
        if (parts.length > 1) {
        	final ResourceLocation itemLocation = new ResourceLocation(parts[0], parts[1]);
            Item item = ForgeRegistries.ITEMS.getValue(itemLocation);
           	if(item != null) {
           		items = item;
            }
        }
        return items;
    }
  
}
