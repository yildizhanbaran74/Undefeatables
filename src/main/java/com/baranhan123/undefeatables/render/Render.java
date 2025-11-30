package com.baranhan123.undefeatables.render;

import com.baranhan123.undefeatables.handlers.MethodHelperClient;
import com.baranhan123.undefeatables.handlers.MethodHelperClient;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import static com.baranhan123.undefeatables.Main.MOD_ID;


@OnlyIn(Dist.CLIENT)
public class Render 
{
	private final static ResourceLocation ICONS = new ResourceLocation(MOD_ID, "textures/icons/icons_undefeatables.png");
	
	public static void renderOuterBossbar(PoseStack matrixStack) {
		Minecraft mc = Minecraft.getInstance();
		if(MethodHelperClient.isBossbarOn(mc.player)) {
			RenderSystem.setShader(GameRenderer::getPositionTexShader);
			mc.textureManager.bindForSetup(ICONS);
			RenderSystem.enableTexture();
			RenderSystem.bindTexture(mc.textureManager.getTexture(ICONS).getId());
			RenderSystem.setShaderTexture(0, ICONS);
			RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0f);
			mc.gui.blit(matrixStack, mc.getWindow().getGuiScaledWidth()/2-84, 30, MethodHelperClient.getOuterBarLocX(), MethodHelperClient.getOuterBarLocY(), 171, 8);
		}
	}
	

	public static void renderInnerBossbar(PoseStack matrixStack) {
		Minecraft mc = Minecraft.getInstance();
		if(MethodHelperClient.isBossbarOn(mc.player)) {
			int health = (int) MethodHelperClient.getInheritedDefaultHealth(mc.player);
			int maxHealth = (int) MethodHelperClient.getInheritedMaxHealth(mc.player);
			float percent =  Math.min(((float)health/(float)maxHealth), 1f);
			RenderSystem.setShader(GameRenderer::getPositionTexShader);
			mc.textureManager.bindForSetup(ICONS);
			RenderSystem.enableTexture();
			RenderSystem.bindTexture(mc.textureManager.getTexture(ICONS).getId());
			RenderSystem.setShaderTexture(0, ICONS);
			RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0f);
			mc.gui.blit(matrixStack, mc.getWindow().getGuiScaledWidth()/2-83, 31, MethodHelperClient.getInnerBarLocX(), MethodHelperClient.getInnerBarLocY(), (int)(percent*169), 6);
		}
	}
	
	public static void renderBarName(PoseStack matrixStack) {
		Minecraft mc = Minecraft.getInstance();
		if(MethodHelperClient.isBossbarOn(mc.player)) {
			String name = MethodHelperClient.getInheritedName(mc.player);
			int stringWidth = mc.font.width(name);
			mc.font.drawShadow(matrixStack, name, mc.getWindow().getGuiScaledWidth() / 2 - stringWidth/2, 17, MethodHelperClient.getHexColor());
		}
	}
	
	public static void renderBossSkull(PoseStack matrixStack) {
		Minecraft mc = Minecraft.getInstance();
		if(MethodHelperClient.isBossbarOn(mc.player)) {
			RenderSystem.setShader(GameRenderer::getPositionTexShader);
			mc.textureManager.bindForSetup(ICONS);
			RenderSystem.enableTexture();
			RenderSystem.bindTexture(mc.textureManager.getTexture(ICONS).getId());
			RenderSystem.setShaderTexture(0, ICONS);
			RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0f);
			mc.gui.blit(matrixStack, mc.getWindow().getGuiScaledWidth()/2-5, 2, MethodHelperClient.getSkullLocX(), MethodHelperClient.getSkullLocY(), 10, 11);
		}
	}

	
}
