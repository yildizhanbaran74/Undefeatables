package com.baranhan123.undefeatables.handlers;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import java.util.List;
import java.util.Random;

import static com.baranhan123.undefeatables.Main.MOD_ID;

public class MethodHelperClient
{

	public static float getInheritedMaxHealth(Player player) {
		return player.getPersistentData().getFloat(MOD_ID+"inheritedMaxHealth");
	}

	public static void setInheritedMaxHealth(Player player, float value) {
		player.getPersistentData().putFloat(MOD_ID+"inheritedMaxHealth", value);
	}

	public static int getInheritedTier(Player player) {
		return player.getPersistentData().getInt(MOD_ID+"inheritedTier");
	}

	public static void setInheritedTier(Player player, int value) {
		player.getPersistentData().putInt(MOD_ID+"inheritedTier", value);
	}

	public static int getTier(Entity entity) {
		return entity.getPersistentData().getInt("tier");
	}

	public static float getInheritedDefaultHealth(Player player) {
		return player.getPersistentData().getFloat(MOD_ID+"inheritedDefaultHealth");
	}

	public static void setInheritedDefaultHealth(Player player, float value) {
		player.getPersistentData().putFloat(MOD_ID+"inheritedDefaultHealth", value);
	}

	public static String getInheritedName(Player player) {
		return player.getPersistentData().getString(MOD_ID+"inheritedString");
	}

	public static void setInheritedName(Player player, String value) {
		player.getPersistentData().putString(MOD_ID+"inheritedString", value);
	}

	public static boolean isBossbarOn(Player player) {
		return player.getPersistentData().getBoolean(MOD_ID+"bossbarOn");
	}

	public static void setBossbar(Player player, boolean flag) {
		player.getPersistentData().putBoolean(MOD_ID+"bossbarOn", flag);
	}

	public static boolean isUndefeatable(Entity entity) {
		return entity.getPersistentData().getBoolean("isUndefeatable");
	}

	public static double getDistanceTo(Entity entity, BlockPos pos) {
		double deltaX = Math.abs(entity.getX() - pos.getX());
		double deltaY = Math.abs(entity.getY() - pos.getY());
		double deltaZ = Math.abs(entity.getZ() - pos.getZ());

		return Math.cbrt((deltaX * deltaX * deltaX) + (deltaY * deltaY * deltaY) + (deltaZ * deltaZ * deltaZ));
	}

	public static double getDistanceTo(Entity entity, Entity entity2) {
		double deltaX = Math.abs(entity.getX() - entity2.getX());
		double deltaY = Math.abs(entity.getY() - entity2.getY());
		double deltaZ = Math.abs(entity.getZ() - entity2.getZ());

		return Math.cbrt((deltaX * deltaX * deltaX) + (deltaY * deltaY * deltaY) + (deltaZ * deltaZ * deltaZ));
	}

	public static double getDistanceTo(BlockPos pos, BlockPos pos2) {
		double deltaX = Math.abs(pos.getX() - pos2.getX());
		double deltaY = Math.abs(pos.getX() - pos2.getX());
		double deltaZ = Math.abs(pos.getX() - pos2.getX());

		return Math.cbrt((deltaX * deltaX * deltaX) + (deltaY * deltaY * deltaY) + (deltaZ * deltaZ * deltaZ));
	}

	public static List<Entity> getEntitiesAround(Player player){
		List<Entity> list = player.level.getEntitiesOfClass(Entity.class, new AABB(player.getX()-20, player.getY()-20, player.getZ()-20, player.getX()+20, player.getY()+20, player.getZ()+20));
		list.remove(player);
		return list;
	}

	public static List<Entity> getEntitiesInRadius(Player player, int radius){
		List<Entity> list = player.level.getEntitiesOfClass(Entity.class, new AABB(player.getX()-radius, player.getY()-radius, player.getZ()-radius, player.getX()+radius, player.getY()+radius, player.getZ()+radius));
		list.remove(player);
		return list;
	}

	public static int calcRatio(int num1, int num2, int ratioTaken) {
		return (int)(((double)num1/(double)num2)*(double)ratioTaken);
	}
	
	public static String returnRandomName() {
		String[] namelist = {"Baran","Berkan","Batu","Ata","Derek","Berek","Azomyte","Colin","Artaya","Kitava","Malachai",
		"Mordekai","Tukohama","Quin","Alper","Furkan","Ozan","Gruthkul","Garukhan","Kayne","Felix","Janus","Frygon","Sigrismarr","Heredur","Shamx","Bob","Biu"} ;
		String[] titlelist = {"the Brutal","the Savage","the Smart","the Swift","the Tinkerer","the Mighty","the Undefeated","the Shadow",
		"the Unseen","the Heathen","the Magnificent","the Dangereous","the Maniac","the Tremendous","the Insatiable","the Spooky","the Scary","the Menacing","the Deadly"};
		
		return namelist[new Random().nextInt(28)]+ " " +titlelist[new Random().nextInt(19)];
	}

	public static int getSkullLocX() {
		return 243;
	}

	public static int getSkullLocY() {
		Minecraft mc = Minecraft.getInstance();
		int tier = getInheritedTier(mc.player);
		return 2+(tier-1)*14;
	}

	public static int getOuterBarLocX() {
		return 1;
	}

	public static int getOuterBarLocY() {
		Minecraft mc = Minecraft.getInstance();
		int tier = getInheritedTier(mc.player);
		return 1+(tier-1)*15;
	}

	public static int getInnerBarLocX() {
		return 2;
	}

	public static int getInnerBarLocY() {
		Minecraft mc = Minecraft.getInstance();
		int tier = getInheritedTier(mc.player);
		return 9+(tier-1)*15;
	}

	public static int getHexColor() {
		Minecraft mc = Minecraft.getInstance();
		int tier = getInheritedTier(mc.player);
		int color = 0xFFFFFF;
		if(tier==1)color = 0x00FF22;
		if(tier==2)color = 0xFFD500;
		if(tier==3)color = 0xFF0000;
		if(tier==4)color = 0xBC00FF;
		return color;
	}
	
	
	
	
}
