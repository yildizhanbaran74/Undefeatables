package com.baranhan123.undefeatables.networking;

import com.baranhan123.undefeatables.Main;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

public class Networking {

	public static SimpleChannel INSTANCE;
    private static int ID = 0;

    public static int nextID() {
        return ID++;
    }

    public static void registerMessages() {
        INSTANCE = NetworkRegistry.newSimpleChannel(new ResourceLocation(Main.MOD_ID, "undefeatablespacket"), () -> "1.0", s -> true, s -> true);
        
        INSTANCE.registerMessage(nextID(),
        		SyncValues.class,
        		SyncValues::toBytes,
        		SyncValues::new,
        		SyncValues::handle);
        INSTANCE.registerMessage(nextID(),
        		ParticlePacket.class,
        		ParticlePacket::toBytes,
        		ParticlePacket::new,
        		ParticlePacket::handle);
    }
}
