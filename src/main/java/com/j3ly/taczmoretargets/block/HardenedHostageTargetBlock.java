package com.j3ly.taczmoretargets.block;

import com.j3ly.taczmoretargets.block.entity.HardenedHostageTargetBlockEntity;
import com.j3ly.taczmoretargets.config.MoreTargetsConfig;
import com.j3ly.taczmoretargets.init.ModBlockEntities;
import com.mojang.authlib.GameProfile;
import com.tacz.guns.block.TargetBlock;
import com.tacz.guns.entity.EntityKineticBullet;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import javax.annotation.Nullable;
import java.util.UUID;

public class HardenedHostageTargetBlock extends TargetBlock {
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        if (state.getValue(HALF) == DoubleBlockHalf.LOWER) {
            return new HardenedHostageTargetBlockEntity(pos, state);
        }
        return null;
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (state.getValue(HALF) == DoubleBlockHalf.LOWER && level.isClientSide && type == ModBlockEntities.HARDENED_HOSTAGE_TARGET_BE.get()) {
            return (lvl, pos, st, be) -> HardenedHostageTargetBlockEntity.clientTick(lvl, pos, st, (HardenedHostageTargetBlockEntity) be);
        }
        return null;
    }

    @Override
    public void onProjectileHit(Level level, BlockState state, BlockHitResult hitResult, Projectile projectile) {
        if (hitResult.getDirection().getOpposite() != state.getValue(FACING)) return;

        BlockPos hitPos = hitResult.getBlockPos();

        float damage = 0;
        if (projectile instanceof EntityKineticBullet bullet) {
            damage = bullet.getDamage(hitResult.getLocation());
        }

        if (level.getBlockEntity(hitPos) instanceof HardenedHostageTargetBlockEntity be) {
            be.hit(level, state, hitResult, damage);
        }

        if (!level.isClientSide && projectile.getOwner() instanceof Player player) {
            if (level.getBlockEntity(hitPos) instanceof HardenedHostageTargetBlockEntity be) {
                player.displayClientMessage(
                        Component.literal(String.format("Wrong target! Health: %.1f / %.1f", be.getHealth(), be.getMaxHealth())),
                        true);
                level.playSound(null, hitPos, SoundEvents.VILLAGER_NO, SoundSource.PLAYERS, 1.0f, 1.0f);
            }
        }
    }

    @Override
    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        boolean wasStanding = state.getValue(STAND);
        super.tick(state, level, pos, random);
        if (!wasStanding && level.getBlockEntity(pos) instanceof HardenedHostageTargetBlockEntity be) {
            be.resetDamage();
        }
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (!level.isClientSide) {
            BlockPos belowPos = pos.below();
            BlockState belowState = level.getBlockState(belowPos);
            if (belowState.is(this)) {
                if (level.getBlockEntity(belowPos) instanceof HardenedHostageTargetBlockEntity be) {
                    if (stack.hasCustomHoverName()) {
                        be.setOwner(new GameProfile((UUID) null, stack.getHoverName().getString()));
                        be.setCustomName(stack.getHoverName());
                    }
                    be.refresh();
                }
            }
        }
    }

    @Override
    public ItemStack getCloneItemStack(BlockState state, HitResult target, BlockGetter level, BlockPos pos, Player player) {
        BlockEntity be = state.getValue(HALF) == DoubleBlockHalf.LOWER
                ? ((LevelAccessor) level).getBlockEntity(pos)
                : ((LevelAccessor) level).getBlockEntity(pos.below());
        if (be instanceof HardenedHostageTargetBlockEntity hbe && hbe.getCustomName() != null) {
            ItemStack stack = new ItemStack(this);
            stack.setHoverName(hbe.getCustomName());
            return stack;
        }
        return new ItemStack(this);
    }
}
