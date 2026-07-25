package com.j3ly.taczmoretargets.block;

import com.j3ly.taczmoretargets.block.entity.HardenedWallTargetBlockEntity;
import com.j3ly.taczmoretargets.config.MoreTargetsConfig;
import com.j3ly.taczmoretargets.init.ModBlockEntities;
import com.mojang.authlib.GameProfile;
import com.tacz.guns.block.TargetBlock;
import com.tacz.guns.entity.EntityKineticBullet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import javax.annotation.Nullable;
import java.util.UUID;

public class HardenedWallTargetBlock extends TargetBlock {
    private static final VoxelShape NORTH_SHAPE = Block.box(0, 0, 0, 16, 16, 2);
    private static final VoxelShape SOUTH_SHAPE = Block.box(0, 0, 14, 16, 16, 16);
    private static final VoxelShape WEST_SHAPE = Block.box(0, 0, 0, 2, 16, 16);
    private static final VoxelShape EAST_SHAPE = Block.box(14, 0, 0, 16, 16, 16);

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return switch (state.getValue(FACING)) {
            case NORTH -> NORTH_SHAPE;
            case SOUTH -> SOUTH_SHAPE;
            case WEST -> WEST_SHAPE;
            case EAST -> EAST_SHAPE;
            default -> Shapes.block();
        };
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Direction face = context.getClickedFace();
        if (!face.getAxis().isVertical()) {
            return defaultBlockState()
                    .setValue(FACING, face)
                    .setValue(HALF, DoubleBlockHalf.LOWER)
                    .setValue(STAND, true)
                    .setValue(OUTPUT_POWER, 0);
        }
        return null;
    }

    @Override
    public boolean canSurvive(BlockState state, net.minecraft.world.level.LevelReader level, BlockPos pos) {
        Direction facing = state.getValue(FACING);
        BlockPos attachedTo = pos.relative(facing.getOpposite());
        return level.getBlockState(attachedTo).isSolidRender(level, attachedTo);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new HardenedWallTargetBlockEntity(pos, state);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide && type == ModBlockEntities.HARDENED_WALL_TARGET_BE.get()) {
            return (lvl, pos, st, be) -> HardenedWallTargetBlockEntity.clientTick(lvl, pos, st, (HardenedWallTargetBlockEntity) be);
        }
        return null;
    }

    @Override
    public void onProjectileHit(Level level, BlockState state, BlockHitResult hitResult, Projectile projectile) {
        if (hitResult.getDirection().getOpposite() != state.getValue(FACING)) return;

        if (level.getBlockEntity(hitResult.getBlockPos()) instanceof HardenedWallTargetBlockEntity be) {
            float damage = 0;
            if (projectile instanceof EntityKineticBullet bullet) {
                damage = bullet.getDamage(hitResult.getLocation());
            }
            be.hit(level, state, hitResult, damage);

            if (!level.isClientSide && projectile.getOwner() instanceof Player player) {
                player.displayClientMessage(
                        Component.literal(String.format("Health: %.1f / %.1f", be.getHealth(), be.getMaxHealth())),
                        true);
            }
        }
    }

    @Override
    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        boolean wasStanding = state.getValue(STAND);
        super.tick(state, level, pos, random);
        if (!wasStanding && level.getBlockEntity(pos) instanceof HardenedWallTargetBlockEntity be) {
            be.resetDamage();
        }
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
        if (!level.isClientSide && placer != null) {
            if (level.getBlockEntity(pos) instanceof HardenedWallTargetBlockEntity be) {
                if (stack.hasCustomHoverName()) {
                    be.setOwner(new GameProfile((UUID) null, stack.getHoverName().getString()));
                    be.setCustomName(stack.getHoverName());
                }
                be.refresh();
            }
        }
    }

    @Override
    public ItemStack getCloneItemStack(BlockState state, HitResult target, BlockGetter level, BlockPos pos, Player player) {
        if (level instanceof net.minecraft.world.level.LevelAccessor la) {
            BlockEntity be = la.getBlockEntity(pos);
            if (be instanceof HardenedWallTargetBlockEntity hbe && hbe.getCustomName() != null) {
                ItemStack stack = new ItemStack(this);
                stack.setHoverName(hbe.getCustomName());
                return stack;
            }
        }
        return new ItemStack(this);
    }

    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        super.onRemove(state, level, pos, newState, isMoving);
    }
}
