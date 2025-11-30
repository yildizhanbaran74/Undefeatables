package com.baranhan123.undefeatables.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.PortalParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class BossParticlesPurple extends PortalParticle{

	protected BossParticlesPurple(ClientLevel p_i232417_1_, double p_i232417_2_, double p_i232417_4_, double p_i232417_6_,
			double p_i232417_8_, double p_i232417_10_, double p_i232417_12_) {
		super(p_i232417_1_, p_i232417_2_, p_i232417_4_, p_i232417_6_, p_i232417_8_, p_i232417_10_, p_i232417_12_);
		float f = this.random.nextFloat() * 0.6F + 0.4F;
		this.rCol = f * 0.7F;
	    this.gCol = f * 0.2F;
	    this.bCol = f;
	}

	@OnlyIn(Dist.CLIENT)
	   public static class Factory implements ParticleProvider<SimpleParticleType> {
	      private final SpriteSet spriteSet;

	      public Factory(SpriteSet p_i50607_1_) {
	         this.spriteSet = p_i50607_1_;
	      }

	      public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
	    	 BossParticlesPurple bossparticle = new BossParticlesPurple(worldIn, x, y, z, xSpeed, ySpeed, zSpeed);
	    	 bossparticle.pickSprite(this.spriteSet);
	         return bossparticle;
	      }
	   }
}
