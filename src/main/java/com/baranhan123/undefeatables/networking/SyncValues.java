package com.baranhan123.undefeatables.networking;

import com.baranhan123.undefeatables.Main;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

import static com.baranhan123.undefeatables.Main.MOD_ID;

public class SyncValues {

	private final float a;
	private final float b;
	private final int c;
	private final boolean d;
	private final String e;
	
    public SyncValues(FriendlyByteBuf buf) {
    	this.a = buf.readFloat();
    	this.b = buf.readFloat();
    	this.c = buf.readInt();
    	this.d = buf.readBoolean();
    	this.e = buf.readUtf(32767);
    }

    public SyncValues(float a, float b, int c, boolean d, String e) {
        this.a = a;   
        this.b = b;  
        this.c = c; 
        this.d = d;
        this.e = e; 
    }

    public void toBytes(FriendlyByteBuf buf) {
    	buf.writeFloat(a);
    	buf.writeFloat(b);
    	buf.writeInt(c);
    	buf.writeBoolean(d);
    	buf.writeUtf(e);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
        	if(ctx.get().getDirection().getReceptionSide().isClient() && ctx.get().getDirection().getOriginationSide().isServer()) {
	        	Minecraft mc = Minecraft.getInstance();
	        	mc.player.getPersistentData().putBoolean(MOD_ID+"bossbarOn", d);
	        	mc.player.getPersistentData().putFloat(MOD_ID+"inheritedMaxHealth", b);
	        	mc.player.getPersistentData().putFloat(MOD_ID+"inheritedDefaultHealth", a);
	        	mc.player.getPersistentData().putInt(MOD_ID+"inheritedTier", c);
	        	mc.player.getPersistentData().putString(MOD_ID+"inheritedString", e);
        	}
        });
        ctx.get().setPacketHandled(true);
    }
    
}
