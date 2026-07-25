package com.j3ly.taczmoretargets.init;

import com.j3ly.taczmoretargets.TaczMoreTargetsMod;
import com.j3ly.taczmoretargets.block.entity.OneBlockTargetBlockEntity;
import com.j3ly.taczmoretargets.block.entity.HardenedOneBlockTargetBlockEntity;
import com.j3ly.taczmoretargets.block.entity.IndestructibleOneBlockTargetBlockEntity;
import com.j3ly.taczmoretargets.block.entity.HostageTargetBlockEntity;
import com.j3ly.taczmoretargets.block.entity.HardenedHostageTargetBlockEntity;
import com.j3ly.taczmoretargets.block.entity.IndestructibleHostageTargetBlockEntity;
import com.j3ly.taczmoretargets.block.entity.WallTargetBlockEntity;
import com.j3ly.taczmoretargets.block.entity.HardenedWallTargetBlockEntity;
import com.j3ly.taczmoretargets.block.entity.IndestructibleWallTargetBlockEntity;
import com.j3ly.taczmoretargets.block.entity.CombatDummyBlockEntity;
import com.j3ly.taczmoretargets.block.entity.HardenedCombatDummyBlockEntity;
import com.j3ly.taczmoretargets.block.entity.IndestructibleCombatDummyBlockEntity;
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

    public static final RegistryObject<BlockEntityType<HostageTargetBlockEntity>> HOSTAGE_TARGET_BE =
            BLOCK_ENTITIES.register("hostage_target",
                    () -> BlockEntityType.Builder.of(HostageTargetBlockEntity::new, ModBlocks.HOSTAGE_TARGET.get()).build(null));
    public static final RegistryObject<BlockEntityType<HardenedHostageTargetBlockEntity>> HARDENED_HOSTAGE_TARGET_BE =
            BLOCK_ENTITIES.register("hardened_hostage_target",
                    () -> BlockEntityType.Builder.of(HardenedHostageTargetBlockEntity::new, ModBlocks.HARDENED_HOSTAGE_TARGET.get()).build(null));
    public static final RegistryObject<BlockEntityType<IndestructibleHostageTargetBlockEntity>> INDESTRUCTIBLE_HOSTAGE_TARGET_BE =
            BLOCK_ENTITIES.register("indestructible_hostage_target",
                    () -> BlockEntityType.Builder.of(IndestructibleHostageTargetBlockEntity::new, ModBlocks.INDESTRUCTIBLE_HOSTAGE_TARGET.get()).build(null));

    public static final RegistryObject<BlockEntityType<WallTargetBlockEntity>> WALL_TARGET_BE =
            BLOCK_ENTITIES.register("wall_target",
                    () -> BlockEntityType.Builder.of(WallTargetBlockEntity::new, ModBlocks.WALL_TARGET.get()).build(null));
    public static final RegistryObject<BlockEntityType<HardenedWallTargetBlockEntity>> HARDENED_WALL_TARGET_BE =
            BLOCK_ENTITIES.register("hardened_wall_target",
                    () -> BlockEntityType.Builder.of(HardenedWallTargetBlockEntity::new, ModBlocks.HARDENED_WALL_TARGET.get()).build(null));
    public static final RegistryObject<BlockEntityType<IndestructibleWallTargetBlockEntity>> INDESTRUCTIBLE_WALL_TARGET_BE =
            BLOCK_ENTITIES.register("indestructible_wall_target",
                    () -> BlockEntityType.Builder.of(IndestructibleWallTargetBlockEntity::new, ModBlocks.INDESTRUCTIBLE_WALL_TARGET.get()).build(null));

    public static final RegistryObject<BlockEntityType<CombatDummyBlockEntity>> COMBAT_DUMMY_BE =
            BLOCK_ENTITIES.register("combat_dummy",
                    () -> BlockEntityType.Builder.of(CombatDummyBlockEntity::new, ModBlocks.COMBAT_DUMMY.get()).build(null));
    public static final RegistryObject<BlockEntityType<HardenedCombatDummyBlockEntity>> HARDENED_COMBAT_DUMMY_BE =
            BLOCK_ENTITIES.register("hardened_combat_dummy",
                    () -> BlockEntityType.Builder.of(HardenedCombatDummyBlockEntity::new, ModBlocks.HARDENED_COMBAT_DUMMY.get()).build(null));
    public static final RegistryObject<BlockEntityType<IndestructibleCombatDummyBlockEntity>> INDESTRUCTIBLE_COMBAT_DUMMY_BE =
            BLOCK_ENTITIES.register("indestructible_combat_dummy",
                    () -> BlockEntityType.Builder.of(IndestructibleCombatDummyBlockEntity::new, ModBlocks.INDESTRUCTIBLE_COMBAT_DUMMY.get()).build(null));
}
