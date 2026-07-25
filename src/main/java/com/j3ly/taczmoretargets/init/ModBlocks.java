package com.j3ly.taczmoretargets.init;

import com.j3ly.taczmoretargets.TaczMoreTargetsMod;
import com.j3ly.taczmoretargets.block.OneBlockTargetBlock;
import com.j3ly.taczmoretargets.block.HardenedOneBlockTargetBlock;
import com.j3ly.taczmoretargets.block.IndestructibleOneBlockTargetBlock;
import com.j3ly.taczmoretargets.block.HostageTargetBlock;
import com.j3ly.taczmoretargets.block.HardenedHostageTargetBlock;
import com.j3ly.taczmoretargets.block.IndestructibleHostageTargetBlock;
import com.j3ly.taczmoretargets.block.WallTargetBlock;
import com.j3ly.taczmoretargets.block.HardenedWallTargetBlock;
import com.j3ly.taczmoretargets.block.IndestructibleWallTargetBlock;
import com.j3ly.taczmoretargets.block.CombatDummyBlock;
import com.j3ly.taczmoretargets.block.HardenedCombatDummyBlock;
import com.j3ly.taczmoretargets.block.IndestructibleCombatDummyBlock;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, TaczMoreTargetsMod.MOD_ID);

    public static final RegistryObject<Block> ONE_BLOCK_TARGET = BLOCKS.register("one_block_target", OneBlockTargetBlock::new);
    public static final RegistryObject<Block> HARDENED_ONE_BLOCK_TARGET = BLOCKS.register("hardened_one_block_target", HardenedOneBlockTargetBlock::new);
    public static final RegistryObject<Block> INDESTRUCTIBLE_ONE_BLOCK_TARGET = BLOCKS.register("indestructible_one_block_target", IndestructibleOneBlockTargetBlock::new);

    public static final RegistryObject<Block> HOSTAGE_TARGET = BLOCKS.register("hostage_target", HostageTargetBlock::new);
    public static final RegistryObject<Block> HARDENED_HOSTAGE_TARGET = BLOCKS.register("hardened_hostage_target", HardenedHostageTargetBlock::new);
    public static final RegistryObject<Block> INDESTRUCTIBLE_HOSTAGE_TARGET = BLOCKS.register("indestructible_hostage_target", IndestructibleHostageTargetBlock::new);

    public static final RegistryObject<Block> WALL_TARGET = BLOCKS.register("wall_target", WallTargetBlock::new);
    public static final RegistryObject<Block> HARDENED_WALL_TARGET = BLOCKS.register("hardened_wall_target", HardenedWallTargetBlock::new);
    public static final RegistryObject<Block> INDESTRUCTIBLE_WALL_TARGET = BLOCKS.register("indestructible_wall_target", IndestructibleWallTargetBlock::new);

    public static final RegistryObject<Block> COMBAT_DUMMY = BLOCKS.register("combat_dummy", CombatDummyBlock::new);
    public static final RegistryObject<Block> HARDENED_COMBAT_DUMMY = BLOCKS.register("hardened_combat_dummy", HardenedCombatDummyBlock::new);
    public static final RegistryObject<Block> INDESTRUCTIBLE_COMBAT_DUMMY = BLOCKS.register("indestructible_combat_dummy", IndestructibleCombatDummyBlock::new);
}
