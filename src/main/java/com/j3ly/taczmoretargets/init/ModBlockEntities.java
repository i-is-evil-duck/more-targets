package com.j3ly.taczmoretargets.init;

import com.j3ly.taczmoretargets.TaczMoreTargetsMod;
import com.j3ly.taczmoretargets.block.entity.OneBlockTargetBlockEntity;
import com.j3ly.taczmoretargets.block.entity.HardenedOneBlockTargetBlockEntity;
import com.j3ly.taczmoretargets.block.entity.IndestructibleOneBlockTargetBlockEntity;
import com.j3ly.taczmoretargets.block.entity.WallTargetBlockEntity;
import com.j3ly.taczmoretargets.block.entity.HardenedWallTargetBlockEntity;
import com.j3ly.taczmoretargets.block.entity.IndestructibleWallTargetBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, TaczMoreTargetsMod.MOD_ID);

    public static final RegistryObject<BlockEntityType<OneBlockTargetBlockEntity>> ONE_BLOCK_TARGET_BE =
            BLOCK_ENTITIES.register("one_block_target",
                    () -> BlockEntityType.Builder.of(OneBlockTargetBlockEntity::new, ModBlocks.ONE_BLOCK_TARGET.get()).build(null));
    public static final RegistryObject<BlockEntityType<HardenedOneBlockTargetBlockEntity>> HARDENED_ONE_BLOCK_TARGET_BE =
            BLOCK_ENTITIES.register("hardened_one_block_target",
                    () -> BlockEntityType.Builder.of(HardenedOneBlockTargetBlockEntity::new, ModBlocks.HARDENED_ONE_BLOCK_TARGET.get()).build(null));
    public static final RegistryObject<BlockEntityType<IndestructibleOneBlockTargetBlockEntity>> INDESTRUCTIBLE_ONE_BLOCK_TARGET_BE =
            BLOCK_ENTITIES.register("indestructible_one_block_target",
                    () -> BlockEntityType.Builder.of(IndestructibleOneBlockTargetBlockEntity::new, ModBlocks.INDESTRUCTIBLE_ONE_BLOCK_TARGET.get()).build(null));

    public static final RegistryObject<BlockEntityType<WallTargetBlockEntity>> WALL_TARGET_BE =
            BLOCK_ENTITIES.register("wall_target",
                    () -> BlockEntityType.Builder.of(WallTargetBlockEntity::new, ModBlocks.WALL_TARGET.get()).build(null));
    public static final RegistryObject<BlockEntityType<HardenedWallTargetBlockEntity>> HARDENED_WALL_TARGET_BE =
            BLOCK_ENTITIES.register("hardened_wall_target",
                    () -> BlockEntityType.Builder.of(HardenedWallTargetBlockEntity::new, ModBlocks.HARDENED_WALL_TARGET.get()).build(null));
    public static final RegistryObject<BlockEntityType<IndestructibleWallTargetBlockEntity>> INDESTRUCTIBLE_WALL_TARGET_BE =
            BLOCK_ENTITIES.register("indestructible_wall_target",
                    () -> BlockEntityType.Builder.of(IndestructibleWallTargetBlockEntity::new, ModBlocks.INDESTRUCTIBLE_WALL_TARGET.get()).build(null));
}
