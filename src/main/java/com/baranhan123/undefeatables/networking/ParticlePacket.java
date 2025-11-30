package com.baranhan123.undefeatables.networking;

import com.baranhan123.undefeatables.Main;
import com.baranhan123.undefeatables.config.Client;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.client.Minecraft;
import java.util.Random;
import java.util.function.Supplier;
import net.minecraftforge.network.NetworkEvent;

public class ParticlePacket
{
    private final double x;
    private final double y;
    private final double z;
    private final float height;
    private final float width;
    private final int tier;
    
    public ParticlePacket(FriendlyByteBuf buf) {
        this.x = buf.readDouble();
        this.y = buf.readDouble();
        this.z = buf.readDouble();
        this.height = buf.readFloat();
        this.width = buf.readFloat();
        this.tier = buf.readInt();
    }
    
    public ParticlePacket(double x, double y, double z, float height, float width, int tier) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.height = height;
        this.width = width;
        this.tier = tier;
    }
    
    public void toBytes(FriendlyByteBuf buf) {
        buf.writeDouble(this.x);
        buf.writeDouble(this.y);
        buf.writeDouble(this.z);
        buf.writeFloat(this.height);
        buf.writeFloat(this.width);
        buf.writeInt(this.tier);
    }
    
    public void handle(final Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
        	if (ctx.get().getDirection().getReceptionSide().isClient() && ctx.get().getDirection().getOriginationSide().isServer()) {
	        	Random rand = new Random();
	        	Minecraft mc = Minecraft.getInstance();
                if(Client.particleToggle.get()) {
                    if (this.tier == 1) {
                        for (int i = 0; i < Client.particleThickness.get(); ++i) {
                            mc.level.addParticle(Main.RegistryEvents.BossParticleGreen, this.x + rand.nextFloat() * this.width * 2.0f - this.width, this.y + 1.0 + rand.nextFloat() * this.height, this.z + rand.nextFloat() * this.width * 2.0f - this.width, rand.nextGaussian() * 0.02, rand.nextGaussian() * 0.02, rand.nextGaussian() * 0.02);
                        }
                    }
                    if (this.tier == 2) {
                        for (int j = 0; j < Client.particleThickness.get(); ++j) {
                            mc.level.addParticle(Main.RegistryEvents.BossParticleOrange, this.x + rand.nextFloat() * this.width * 2.0f - this.width, this.y + 1.0 + rand.nextFloat() * this.height, this.z + rand.nextFloat() * this.width * 2.0f - this.width, rand.nextGaussian() * 0.02, rand.nextGaussian() * 0.02, rand.nextGaussian() * 0.02);
                        }
                    }
                    if (this.tier == 3) {
                        for (int k = 0; k < Client.particleThickness.get(); ++k) {
                            mc.level.addParticle(Main.RegistryEvents.BossParticleRed, this.x + rand.nextFloat() * this.width * 2.0f - this.width, this.y + 1.0 + rand.nextFloat() * this.height, this.z + rand.nextFloat() * this.width * 2.0f - this.width, rand.nextGaussian() * 0.02, rand.nextGaussian() * 0.02, rand.nextGaussian() * 0.02);
                        }
                    }
                    if (this.tier == 4) {
                        for (int l = 0; l < Client.particleThickness.get(); ++l) {
                            mc.level.addParticle(Main.RegistryEvents.BossParticlePurple, this.x + rand.nextFloat() * this.width * 2.0f - this.width, this.y + 1.0 + rand.nextFloat() * this.height, this.z + rand.nextFloat() * this.width * 2.0f - this.width, rand.nextGaussian() * 0.02, rand.nextGaussian() * 0.02, rand.nextGaussian() * 0.02);
                        }
                    }
                }
        	}
        });
        ctx.get().setPacketHandled(true);
    }
}