package org.bnjax3.noitacraft.block.blocks;

import com.mojang.serialization.MapCodec;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.BlockHitResult;
import org.bnjax3.noitacraft.menu.menus.WandAltarMenu;
import org.bnjax3.noitacraft.entityblock.entityblocks.WandAltarEntity;
import org.jetbrains.annotations.NotNull;

import javax.annotation.ParametersAreNonnullByDefault;

// the lion actually concerns himself a little with the small ide that barks
public class WandAltarBlock extends BaseEntityBlock {

    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;

    public WandAltarBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    @Override
    protected @NotNull InteractionResult useWithoutItem(@NotNull BlockState state, Level level, @NotNull BlockPos pos, @NotNull Player player, @NotNull BlockHitResult hitResult) {
        if (!level.isClientSide){
            BlockEntity blockEntity = level.getBlockEntity(pos);
            if (!player.isCrouching()){
                if (blockEntity instanceof WandAltarEntity){
                    player.openMenu(createMenuProvider(level, pos));
                } else {
                    throw new IllegalStateException("The container provider is not¿¿¿");
                }
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }

    private MenuProvider createMenuProvider(Level level, BlockPos pos) {
        return new MenuProvider() {
            @Override
            public @NotNull Component getDisplayName() {
                return Component.translatable("container.noitacraft.wand_altar");
            }

            @Override
            public @NotNull AbstractContainerMenu createMenu(int i, @NotNull Inventory inventory, @NotNull Player player) {
                return new WandAltarMenu(i, inventory, level, pos);
            }

            @Override
            public void writeClientSideData(@NotNull AbstractContainerMenu menu, @NotNull RegistryFriendlyByteBuf buffer) {
                buffer.writeBlockPos(pos);
            }
        };
    }

    @Override
    @ParametersAreNonnullByDefault
    public void onRemove(BlockState blockState, Level world, BlockPos pos, BlockState blockState1, boolean b) {
        BlockEntity blockEntity = world.getBlockEntity(pos);
        if (blockEntity instanceof WandAltarEntity){
            Containers.dropItemStack(world,pos.getX(),pos.getY(),pos.getZ(), ((WandAltarEntity) blockEntity).getWandWithSpells());
        }
        super.onRemove(blockState, world, pos, blockState1, b);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @MethodsReturnNonnullByDefault
    @ParametersAreNonnullByDefault
    @Override
    public BlockState rotate(BlockState blockState, Rotation rotation) {
        return blockState.setValue(FACING, rotation.rotate(blockState.getValue(FACING)));
    }

    @Override
    public BlockEntity newBlockEntity(@NotNull BlockPos pos, @NotNull BlockState state) {
        return new WandAltarEntity(pos, state);
    }

    @Override
    protected @NotNull MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(WandAltarBlock::new);
    }

    @Override
    public @NotNull RenderShape getRenderShape(@NotNull BlockState state) {
        return RenderShape.MODEL;
    }
}
