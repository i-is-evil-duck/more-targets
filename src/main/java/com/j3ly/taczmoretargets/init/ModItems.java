package com.j3ly.taczmoretargets.init;

import com.j3ly.taczmoretargets.TaczMoreTargetsMod;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, TaczMoreTargetsMod.MOD_ID);

    public static final RegistryObject<Item> ONE_BLOCK_TARGET = ITEMS.register("one_block_target",
            () -> new BlockItem(ModBlocks.ONE_BLOCK_TARGET.get(), new Item.Properties()));
    public static final RegistryObject<Item> HARDENED_ONE_BLOCK_TARGET = ITEMS.register("hardened_one_block_target",
            () -> new BlockItem(ModBlocks.HARDENED_ONE_BLOCK_TARGET.get(), new Item.Properties()));
    public static final RegistryObject<Item> INDESTRUCTIBLE_ONE_BLOCK_TARGET = ITEMS.register("indestructible_one_block_target",
            () -> new BlockItem(ModBlocks.INDESTRUCTIBLE_ONE_BLOCK_TARGET.get(), new Item.Properties()));

    public static final RegistryObject<Item> WALL_TARGET = ITEMS.register("wall_target",
            () -> new BlockItem(ModBlocks.WALL_TARGET.get(), new Item.Properties()));
    public static final RegistryObject<Item> HARDENED_WALL_TARGET = ITEMS.register("hardened_wall_target",
            () -> new BlockItem(ModBlocks.HARDENED_WALL_TARGET.get(), new Item.Properties()));
    public static final RegistryObject<Item> INDESTRUCTIBLE_WALL_TARGET = ITEMS.register("indestructible_wall_target",
            () -> new BlockItem(ModBlocks.INDESTRUCTIBLE_WALL_TARGET.get(), new Item.Properties()));
}
