package com.j3ly.taczmoretargets.init;

import com.j3ly.taczmoretargets.TaczMoreTargetsMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TaczMoreTargetsMod.MOD_ID);
    public static final RegistryObject<CreativeModeTab> TAB = CREATIVE_MODE_TABS.register("tacz_more_targets",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.ONE_BLOCK_TARGET.get()))
                    .title(Component.translatable("itemGroup.taczmoretargets"))
                    .displayItems((params, output) -> {
                        output.accept(ModItems.ONE_BLOCK_TARGET.get());
                        output.accept(ModItems.HARDENED_ONE_BLOCK_TARGET.get());
                        output.accept(ModItems.INDESTRUCTIBLE_ONE_BLOCK_TARGET.get());
                        output.accept(ModItems.HOSTAGE_TARGET.get());
                        output.accept(ModItems.HARDENED_HOSTAGE_TARGET.get());
                        output.accept(ModItems.INDESTRUCTIBLE_HOSTAGE_TARGET.get());
                        output.accept(ModItems.WALL_TARGET.get());
                        output.accept(ModItems.HARDENED_WALL_TARGET.get());
                        output.accept(ModItems.INDESTRUCTIBLE_WALL_TARGET.get());
                        output.accept(ModItems.COMBAT_DUMMY.get());
                        output.accept(ModItems.HARDENED_COMBAT_DUMMY.get());
                        output.accept(ModItems.INDESTRUCTIBLE_COMBAT_DUMMY.get());
                    })
                    .build());
}
