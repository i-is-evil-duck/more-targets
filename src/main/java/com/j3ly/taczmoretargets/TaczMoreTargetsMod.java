package com.j3ly.taczmoretargets;

import com.j3ly.taczmoretargets.config.MoreTargetsConfig;
import com.j3ly.taczmoretargets.init.ModBlockEntities;
import com.j3ly.taczmoretargets.init.ModBlocks;
import com.j3ly.taczmoretargets.init.ModCreativeTabs;
import com.j3ly.taczmoretargets.init.ModItems;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(TaczMoreTargetsMod.MOD_ID)
public class TaczMoreTargetsMod {
    public static final String MOD_ID = "taczmoretargets";

    public TaczMoreTargetsMod() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, MoreTargetsConfig.SPEC, MOD_ID + "-common.toml");
        ModBlocks.BLOCKS.register(modBus);
        ModBlockEntities.BLOCK_ENTITIES.register(modBus);
        ModItems.ITEMS.register(modBus);
        ModCreativeTabs.CREATIVE_MODE_TABS.register(modBus);
        MinecraftForge.EVENT_BUS.register(this);
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> {
            modBus.addListener(this::registerRenderers);
        });
    }

    private void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ModBlockEntities.ONE_BLOCK_TARGET_BE.get(),
                com.j3ly.taczmoretargets.client.renderer.OneBlockTargetRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.HARDENED_ONE_BLOCK_TARGET_BE.get(),
                com.j3ly.taczmoretargets.client.renderer.HardenedOneBlockTargetRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.INDESTRUCTIBLE_ONE_BLOCK_TARGET_BE.get(),
                com.j3ly.taczmoretargets.client.renderer.IndestructibleOneBlockTargetRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.HOSTAGE_TARGET_BE.get(),
                com.j3ly.taczmoretargets.client.renderer.HostageTargetRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.HARDENED_HOSTAGE_TARGET_BE.get(),
                com.j3ly.taczmoretargets.client.renderer.HardenedHostageTargetRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.INDESTRUCTIBLE_HOSTAGE_TARGET_BE.get(),
                com.j3ly.taczmoretargets.client.renderer.IndestructibleHostageTargetRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.WALL_TARGET_BE.get(),
                com.j3ly.taczmoretargets.client.renderer.WallTargetRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.HARDENED_WALL_TARGET_BE.get(),
                com.j3ly.taczmoretargets.client.renderer.HardenedWallTargetRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.INDESTRUCTIBLE_WALL_TARGET_BE.get(),
                com.j3ly.taczmoretargets.client.renderer.IndestructibleWallTargetRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.COMBAT_DUMMY_BE.get(),
                com.j3ly.taczmoretargets.client.renderer.CombatDummyRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.HARDENED_COMBAT_DUMMY_BE.get(),
                com.j3ly.taczmoretargets.client.renderer.HardenedCombatDummyRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.INDESTRUCTIBLE_COMBAT_DUMMY_BE.get(),
                com.j3ly.taczmoretargets.client.renderer.IndestructibleCombatDummyRenderer::new);
    }
}
