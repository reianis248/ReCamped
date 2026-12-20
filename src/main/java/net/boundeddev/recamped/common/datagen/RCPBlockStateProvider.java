package net.boundeddev.recamped.common.datagen;

import net.boundeddev.recamped.ReCamped;
import net.boundeddev.recamped.common.block.ReCampedBlocks;
import net.boundeddev.recamped.common.block.ReCampedNaturalBlocks;
import net.boundeddev.recamped.common.block.custom.holder.RCPButtonBlock;
import net.boundeddev.recamped.common.block.custom.holder.RCPFenceGateBlock;
import net.boundeddev.recamped.common.block.custom.holder.RCPPressurePlateBlock;
import net.boundeddev.recamped.common.block.plant.ReCampedSaplingBlocks;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.Property;
import net.neoforged.neoforge.client.model.generators.BlockModelBuilder;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class RCPBlockStateProvider extends BlockStateProvider {
    public RCPBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, ReCamped.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(ReCampedBlocks.ASPEN_PLANKS);
        blockWithItem(ReCampedBlocks.LAVENDER_PINE_PLANKS);

        stairsBlock(ReCampedBlocks.ASPEN_STAIRS.get(), blockTexture(ReCampedBlocks.ASPEN_PLANKS.get()));
        slabBlock(ReCampedBlocks.ASPEN_SLAB.get(), blockTexture(ReCampedBlocks.ASPEN_PLANKS.get()), blockTexture(ReCampedBlocks.ASPEN_PLANKS.get()));

        buttonBlock(ReCampedBlocks.ASPEN_BUTTON.get(), blockTexture(ReCampedBlocks.ASPEN_PLANKS.get()));
        pressurePlateBlock(ReCampedBlocks.ASPEN_PRESSURE_PLATE.get(), blockTexture(ReCampedBlocks.ASPEN_PLANKS.get()));

        fenceBlock(ReCampedBlocks.ASPEN_FENCE.get(), blockTexture(ReCampedBlocks.ASPEN_PLANKS.get()));

        fenceGateBlock(ReCampedBlocks.ASPEN_FENCE_GATE.get(), blockTexture(ReCampedBlocks.ASPEN_PLANKS.get()));

        doorBlockWithRenderType(ReCampedBlocks.ASPEN_DOOR.get(), modLoc("block/aspen_door_bottom"), modLoc("block/aspen_door_top"), "cutout");
        trapdoorBlockWithRenderType(ReCampedBlocks.ASPEN_TRAPDOOR.get(), modLoc("block/aspen_trapdoor"), true, "cutout");


        stairsBlock(ReCampedBlocks.LAVENDER_PINE_STAIRS.get(), blockTexture(ReCampedBlocks.LAVENDER_PINE_PLANKS.get()));
        slabBlock(ReCampedBlocks.LAVENDER_PINE_SLAB.get(), blockTexture(ReCampedBlocks.LAVENDER_PINE_PLANKS.get()), blockTexture(ReCampedBlocks.LAVENDER_PINE_PLANKS.get()));

        rcpButtonBlock(ReCampedBlocks.LAVENDER_PINE_BUTTON.get(), blockTexture(ReCampedBlocks.LAVENDER_PINE_PLANKS.get()));
        rcpPressurePlateBlock(ReCampedBlocks.LAVENDER_PINE_PRESSURE_PLATE.get(), blockTexture(ReCampedBlocks.LAVENDER_PINE_PLANKS.get()));

        fenceBlock(ReCampedBlocks.LAVENDER_PINE_FENCE.get(), blockTexture(ReCampedBlocks.LAVENDER_PINE_PLANKS.get()));

        rcpFenceGateBlockWithRenderType(ReCampedBlocks.LAVENDER_PINE_FENCE_GATE.get(), blockTexture(ReCampedBlocks.LAVENDER_PINE_PLANKS.get()), "cutout");

//        doorBlockWithRenderType(ReCampedBlocks.LAVENDER_PINE_DOOR.get(), modLoc("block/lavender_pine_door_bottom"), modLoc("block/lavender_pine_door_top"), "cutout");
//        trapdoorBlockWithRenderType(ReCampedBlocks.LAVENDER_PINE_TRAPDOOR.get(), modLoc("block/lavender_pine_trapdoor"), true, "cutout");



        logBlock(((RotatedPillarBlock) ReCampedNaturalBlocks.ASPEN_LOG.get()));
        axisBlock((RotatedPillarBlock) ReCampedNaturalBlocks.ASPEN_WOOD.get(), blockTexture(ReCampedNaturalBlocks.ASPEN_LOG.get()), blockTexture(ReCampedNaturalBlocks.ASPEN_LOG.get()));
        logBlock(((RotatedPillarBlock) ReCampedNaturalBlocks.STRIPPED_ASPEN_LOG.get()));
        axisBlock((RotatedPillarBlock) ReCampedNaturalBlocks.STRIPPED_ASPEN_WOOD.get(), blockTexture(ReCampedNaturalBlocks.STRIPPED_ASPEN_LOG.get()), blockTexture(ReCampedNaturalBlocks.STRIPPED_ASPEN_LOG.get()));

        logBlock(((RotatedPillarBlock) ReCampedNaturalBlocks.LAVENDER_PINE_LOG.get()));
        axisBlock((RotatedPillarBlock) ReCampedNaturalBlocks.LAVENDER_PINE_WOOD.get(), blockTexture(ReCampedNaturalBlocks.LAVENDER_PINE_LOG.get()), blockTexture(ReCampedNaturalBlocks.LAVENDER_PINE_LOG.get()));
        logBlock(((RotatedPillarBlock) ReCampedNaturalBlocks.STRIPPED_LAVENDER_PINE_LOG.get()));
        axisBlock((RotatedPillarBlock) ReCampedNaturalBlocks.STRIPPED_LAVENDER_PINE_WOOD.get(), blockTexture(ReCampedNaturalBlocks.STRIPPED_LAVENDER_PINE_LOG.get()), blockTexture(ReCampedNaturalBlocks.STRIPPED_LAVENDER_PINE_LOG.get()));


        leavesBlock(ReCampedNaturalBlocks.ASPEN_LEAVES);
        leavesBlock(ReCampedNaturalBlocks.RED_OAK_LEAVES);
        leavesBlock(ReCampedNaturalBlocks.ORANGE_OAK_LEAVES);
        leavesBlock(ReCampedNaturalBlocks.YELLOW_OAK_LEAVES);
        leavesBlock(ReCampedNaturalBlocks.GOLDEN_BIRCH_LEAVES);
        leavesBlock(ReCampedNaturalBlocks.DARK_GOLDEN_BIRCH_LEAVES);
        leavesBlock(ReCampedNaturalBlocks.LAVENDER_PINE_LEAVES);


        saplingBlock(ReCampedSaplingBlocks.ASPEN_SAPLING);
        saplingBlock(ReCampedSaplingBlocks.RED_OAK_SAPLING);
        saplingBlock(ReCampedSaplingBlocks.AUTUMN_OAK_SAPLING);
        saplingBlock(ReCampedSaplingBlocks.GOLDEN_BIRCH_SAPLING);
        saplingBlock(ReCampedSaplingBlocks.HUGE_OAK_SAPLING);
        saplingBlock(ReCampedSaplingBlocks.LAVENDER_PINE_SAPLING);



        blockItem(ReCampedBlocks.ASPEN_STAIRS);
        blockItem(ReCampedBlocks.ASPEN_SLAB);
        blockItem(ReCampedBlocks.ASPEN_FENCE_GATE);
        blockItem(ReCampedBlocks.ASPEN_PRESSURE_PLATE);
        blockItem(ReCampedBlocks.ASPEN_TRAPDOOR, "_bottom");

        blockItem(ReCampedBlocks.LAVENDER_PINE_STAIRS);
        blockItem(ReCampedBlocks.LAVENDER_PINE_SLAB);
        blockItem(ReCampedBlocks.LAVENDER_PINE_FENCE_GATE);
        blockItem(ReCampedBlocks.LAVENDER_PINE_PRESSURE_PLATE);


        blockItem(ReCampedNaturalBlocks.ASPEN_LOG);
        blockItem(ReCampedNaturalBlocks.ASPEN_WOOD);
        blockItem(ReCampedNaturalBlocks.STRIPPED_ASPEN_LOG);
        blockItem(ReCampedNaturalBlocks.STRIPPED_ASPEN_WOOD);

        blockItem(ReCampedNaturalBlocks.LAVENDER_PINE_LOG);
        blockItem(ReCampedNaturalBlocks.LAVENDER_PINE_WOOD);
        blockItem(ReCampedNaturalBlocks.STRIPPED_LAVENDER_PINE_LOG);
        blockItem(ReCampedNaturalBlocks.STRIPPED_LAVENDER_PINE_WOOD);


        blockItem(ReCampedNaturalBlocks.ASPEN_LEAVES);
        blockItem(ReCampedNaturalBlocks.RED_OAK_LEAVES);
        blockItem(ReCampedNaturalBlocks.ORANGE_OAK_LEAVES);
        blockItem(ReCampedNaturalBlocks.YELLOW_OAK_LEAVES);
        blockItem(ReCampedNaturalBlocks.GOLDEN_BIRCH_LEAVES);
        blockItem(ReCampedNaturalBlocks.DARK_GOLDEN_BIRCH_LEAVES);
        blockItem(ReCampedNaturalBlocks.LAVENDER_PINE_LEAVES);
    }

    private ResourceLocation key(Block block) {
        return BuiltInRegistries.BLOCK.getKey(block);
    }
    private String name(Block block) {
        return this.key(block).getPath();
    }


    private void blockWithItem(DeferredBlock<?> deferredBlock) {
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }

    private void blockItem(DeferredBlock<?> deferredBlock) {
        itemModels().withExistingParent(deferredBlock.getId().getPath(), modLoc("block/" + deferredBlock.getId().getPath()));
    }
    private void blockItem(DeferredBlock<?> deferredBlock, String appendix) {
        itemModels().withExistingParent(deferredBlock.getId().getPath(), modLoc("block/" + deferredBlock.getId().getPath() + appendix));
    }

    private void saplingBlock(DeferredBlock<Block> blockRegistryObject) {
        simpleBlock(blockRegistryObject.get(),
                models().cross(BuiltInRegistries.BLOCK.getKey(blockRegistryObject.get()).getPath(), blockTexture(blockRegistryObject.get())).renderType("cutout"));
    }

    private void leavesBlock(DeferredBlock<LeavesBlock> blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(),
                models().singleTexture(BuiltInRegistries.BLOCK.getKey(blockRegistryObject.get()).getPath(), ResourceLocation.parse("minecraft:block/leaves"),
                        "all", blockTexture(blockRegistryObject.get())).renderType("cutout"));
    }


    public void rcpButtonBlock(RCPButtonBlock block, ResourceLocation texture) {
        ModelFile button = this.models().button(this.name(block), texture);
        ModelFile buttonPressed = this.models().buttonPressed(this.name(block) + "_pressed", texture);
        this.rcpButtonBlock(block, button, buttonPressed);
    }
    public void rcpButtonBlock(RCPButtonBlock block, ModelFile button, ModelFile buttonPressed) {
        this.getVariantBuilder(block).forAllStates((state) -> {
            Direction facing = (Direction)state.getValue(RCPButtonBlock.FACING);
            AttachFace face = (AttachFace)state.getValue(RCPButtonBlock.FACE);
            boolean powered = (Boolean)state.getValue(RCPButtonBlock.POWERED);
            return ConfiguredModel.builder().modelFile(powered ? buttonPressed : button).rotationX(face == AttachFace.FLOOR ? 0 : (face == AttachFace.WALL ? 90 : 180)).rotationY((int)(face == AttachFace.CEILING ? facing : facing.getOpposite()).toYRot()).uvLock(face == AttachFace.WALL).build();
        });
    }

    public void rcpPressurePlateBlock(RCPPressurePlateBlock block, ResourceLocation texture) {
        ModelFile pressurePlate = this.models().pressurePlate(this.name(block), texture);
        ModelFile pressurePlateDown = this.models().pressurePlateDown(this.name(block) + "_down", texture);
        this.rcpPressurePlateBlock(block, pressurePlate, pressurePlateDown);
    }
    public void rcpPressurePlateBlock(RCPPressurePlateBlock block, ModelFile pressurePlate, ModelFile pressurePlateDown) {
        this.getVariantBuilder(block).partialState().with(RCPPressurePlateBlock.POWERED, true).addModels(new ConfiguredModel[]{new ConfiguredModel(pressurePlateDown)}).partialState().with(RCPPressurePlateBlock.POWERED, false).addModels(new ConfiguredModel[]{new ConfiguredModel(pressurePlate)});
    }

    public void rcpFenceGateBlock(RCPFenceGateBlock block, ResourceLocation texture) {
        this.rcpFenceGateBlockInternal(block, this.key(block).toString(), texture);
    }
    public void rcpFenceGateBlock(RCPFenceGateBlock block, String name, ResourceLocation texture) {
        this.rcpFenceGateBlockInternal(block, name + "_fence_gate", texture);
    }
    public void rcpFenceGateBlockWithRenderType(RCPFenceGateBlock block, ResourceLocation texture, String renderType) {
        this.rcpFenceGateBlockInternalWithRenderType(block, this.key(block).toString(), texture, ResourceLocation.tryParse(renderType));
    }
    public void rcpFenceGateBlockWithRenderType(RCPFenceGateBlock block, String name, ResourceLocation texture, String renderType) {
        this.rcpFenceGateBlockInternalWithRenderType(block, name + "_fence_gate", texture, ResourceLocation.tryParse(renderType));
    }
    public void rcpFenceGateBlockWithRenderType(RCPFenceGateBlock block, ResourceLocation texture, ResourceLocation renderType) {
        this.rcpFenceGateBlockInternalWithRenderType(block, this.key(block).toString(), texture, renderType);
    }
    public void rcpFenceGateBlockWithRenderType(RCPFenceGateBlock block, String name, ResourceLocation texture, ResourceLocation renderType) {
        this.rcpFenceGateBlockInternalWithRenderType(block, name + "_fence_gate", texture, renderType);
    }
    private void rcpFenceGateBlockInternal(RCPFenceGateBlock block, String baseName, ResourceLocation texture) {
        ModelFile gate = this.models().fenceGate(baseName, texture);
        ModelFile gateOpen = this.models().fenceGateOpen(baseName + "_open", texture);
        ModelFile gateWall = this.models().fenceGateWall(baseName + "_wall", texture);
        ModelFile gateWallOpen = this.models().fenceGateWallOpen(baseName + "_wall_open", texture);
        this.rcpFenceGateBlock(block, gate, gateOpen, gateWall, gateWallOpen);
    }
    private void rcpFenceGateBlockInternalWithRenderType(RCPFenceGateBlock block, String baseName, ResourceLocation texture, ResourceLocation renderType) {
        ModelFile gate = ((BlockModelBuilder)this.models().fenceGate(baseName, texture)).renderType(renderType);
        ModelFile gateOpen = ((BlockModelBuilder)this.models().fenceGateOpen(baseName + "_open", texture)).renderType(renderType);
        ModelFile gateWall = ((BlockModelBuilder)this.models().fenceGateWall(baseName + "_wall", texture)).renderType(renderType);
        ModelFile gateWallOpen = ((BlockModelBuilder)this.models().fenceGateWallOpen(baseName + "_wall_open", texture)).renderType(renderType);
        this.rcpFenceGateBlock(block, gate, gateOpen, gateWall, gateWallOpen);
    }
    public void rcpFenceGateBlock(RCPFenceGateBlock block, ModelFile gate, ModelFile gateOpen, ModelFile gateWall, ModelFile gateWallOpen) {
        this.getVariantBuilder(block).forAllStatesExcept((state) -> {
            ModelFile model = gate;
            if ((Boolean)state.getValue(RCPFenceGateBlock.IN_WALL)) {
                model = gateWall;
            }

            if ((Boolean)state.getValue(RCPFenceGateBlock.OPEN)) {
                model = model == gateWall ? gateWallOpen : gateOpen;
            }

            return ConfiguredModel.builder().modelFile(model).rotationY((int)((Direction)state.getValue(RCPFenceGateBlock.FACING)).toYRot()).uvLock(true).build();
        }, new Property[]{RCPFenceGateBlock.POWERED});
    }
}
