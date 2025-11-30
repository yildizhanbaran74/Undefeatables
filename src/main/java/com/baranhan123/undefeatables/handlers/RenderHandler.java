package com.baranhan123.undefeatables.handlers;

import com.baranhan123.undefeatables.render.Render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class RenderHandler {

	@OnlyIn(Dist.CLIENT)
	@SubscribeEvent
	public void render(RenderGuiOverlayEvent.Post e)
	{
		PoseStack ms = e.getPoseStack();
		Render.renderOuterBossbar(ms);
		Render.renderInnerBossbar(ms);
		Render.renderBarName(ms);
		Render.renderBossSkull(ms);

	}
	
	
}
