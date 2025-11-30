package com.baranhan123.undefeatables;

import java.util.Random;

import com.baranhan123.undefeatables.blacklist.BlacklistRegistry;
import com.baranhan123.undefeatables.config.Config;
import com.baranhan123.undefeatables.customdrops.CustomDropsRegistry;
import com.baranhan123.undefeatables.handlers.MobCreationHandler;
import com.baranhan123.undefeatables.handlers.MobDeathHandler;
import com.baranhan123.undefeatables.handlers.RenderHandler;
import com.baranhan123.undefeatables.handlers.TickHandler;
import com.baranhan123.undefeatables.networking.Networking;
import com.baranhan123.undefeatables.particles.BossParticlesGreen;
import com.baranhan123.undefeatables.particles.BossParticlesOrange;
import com.baranhan123.undefeatables.particles.BossParticlesPurple;
import com.baranhan123.undefeatables.particles.BossParticlesRed;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.util.thread.SidedThreadGroups;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegisterEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLPaths;
import org.spongepowered.asm.mixin.MixinEnvironment;

@Mod("undefeatables")

public class Main {

    public static Main instance;
    public static final String MOD_ID = "undefeatables";
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);
    public static final Random RAND = new Random();

    public Main(){
        instance = this;
        MinecraftForge.EVENT_BUS.register(this);
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.configcommon);
        Config.loadConfig(Config.configcommon, FMLPaths.CONFIGDIR.get().resolve("undefeatables-common.toml").toString());
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::setup);
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::client);
    }


    private void setup(final FMLCommonSetupEvent event) {
        MinecraftForge.EVENT_BUS.register(new TickHandler());
        MinecraftForge.EVENT_BUS.register(new MobCreationHandler());
        MinecraftForge.EVENT_BUS.register(new MobDeathHandler());
        Networking.registerMessages();
        CustomDropsRegistry.loadResourceEntries();
        BlacklistRegistry.loadResourceEntries();
    }

    private void client(final FMLClientSetupEvent event)
    {
        Config.loadConfig(Config.configclient, FMLPaths.CONFIGDIR.get().resolve("undefeatables-client.toml").toString());
        MinecraftForge.EVENT_BUS.register(new RenderHandler());
    }

    @Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD)
    public static class RegistryEvents{
        public static SimpleParticleType BossParticleRed;
        public static SimpleParticleType BossParticleOrange;
        public static SimpleParticleType BossParticleGreen;
        public static SimpleParticleType BossParticlePurple;

        @SubscribeEvent
        public static void onRegistry(final RegisterEvent event) {
            event.register(ForgeRegistries.Keys.PARTICLE_TYPES, h -> {
                h.register(new ResourceLocation(Main.MOD_ID, "boss_particle_red"), BossParticleRed = new SimpleParticleType(true));
                h.register(new ResourceLocation(Main.MOD_ID, "boss_particle_orange"), BossParticleOrange = new SimpleParticleType(true));
                h.register(new ResourceLocation(Main.MOD_ID, "boss_particle_green"), BossParticleGreen = new SimpleParticleType(true));
                h.register(new ResourceLocation(Main.MOD_ID, "boss_particle_purple"), BossParticlePurple = new SimpleParticleType(true));
            });
        }

        @SubscribeEvent
        @OnlyIn(Dist.CLIENT)
        public static void onParticleFactoryRegistry(RegisterParticleProvidersEvent event) {
            event.register(BossParticleRed, BossParticlesRed.Factory::new);
            event.register(BossParticleOrange, BossParticlesOrange.Factory::new);
            event.register(BossParticleGreen, BossParticlesGreen.Factory::new);
            event.register(BossParticlePurple, BossParticlesPurple.Factory::new);
        }

    }

}



