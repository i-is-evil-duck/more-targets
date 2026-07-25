package com.j3ly.taczmoretargets.block;

import com.j3ly.taczmoretargets.block.entity.IndestructibleHostageTargetBlockEntity;
import com.j3ly.taczmoretargets.config.MoreTargetsConfig;
import com.j3ly.taczmoretargets.init.ModBlockEntities;
import com.mojang.authlib.GameProfile;
import com.tacz.guns.block.TargetBlock;
import com.tacz.guns.entity.EntityKineticBullet;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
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

public class IndestructibleHostageTargetBlock extends TargetBlock {
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        if (state.getValue(HALF) == DoubleBlockHalf.LOWER) {
            return new IndestructibleHostageTargetBlockEntity(pos, state);
        }
        return null;
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (state.getValue(HALF) == DoubleBlockHalf.LOWER && level.isClientSide && type == ModBlockEntities.INDESTRUCTIBLE_HOSTAGE_TARGET_BE.get()) {
            return (lvl, pos, st, be) -> IndestructibleHostageTargetBlockEntity.clientTick(lvl, pos, st, (IndestructibleHostageTargetBlockEntity) be);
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

        if (level.getBlockEntity(hitPos) instanceof IndestructibleHostageTargetBlockEntity be) {
            be.hit(level, damage);
        }

        if (!level.isClientSide && projectile.getOwner() instanceof Player player) {
            if (level.getBlockEntity(hitPos) instanceof IndestructibleHostageTargetBlockEntity be) {
                player.displayClientMessage(
                        Component.literal(String.format("Wrong target! Damage: %.1f", be.getAccumulatedDamage())),
                        true);
                level.playSound(null, hitPos, SoundEvents.VILLAGER_NO, SoundSource.PLAYERS, 1.0f, 1.0f);
            }
        }
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (!level.isClientSide) {
            BlockPos belowPos = pos.below();
            BlockState belowState = level.getBlockState(belowPos);
            if (belowState.is(this)) {
                if (level.getBlockEntity(belowPos) instanceof IndestructibleHostageTargetBlockEntity be) {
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
        if (be instanceof IndestructibleHostageTargetBlockEntity ibe && ibe.getCustomName() != null) {
            ItemStack stack = new ItemStack(this);
            stack.setHoverName(ibe.getCustomName());
            return stack;
        }
        return new ItemStack(this);
    }
}
