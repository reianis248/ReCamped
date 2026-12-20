package net.boundeddev.recamped.common.datagen;

import net.boundeddev.recamped.ReCamped;
import net.boundeddev.recamped.common.block.ReCampedBlocks;
import net.boundeddev.recamped.common.block.plant.ReCampedSaplingBlocks;
import net.boundeddev.recamped.common.item.ReCampedFood;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class RCPItemModelProvider extends ItemModelProvider {
    public RCPItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, ReCamped.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        buttonItem(ReCampedBlocks.ASPEN_BUTTON, ReCampedBlocks.ASPEN_PLANKS);
        fenceItem(ReCampedBlocks.ASPEN_FENCE, ReCampedBlocks.ASPEN_PLANKS);

        buttonItem(ReCampedBlocks.LAVENDER_PINE_BUTTON, ReCampedBlocks.LAVENDER_PINE_PLANKS);
        fenceItem(ReCampedBlocks.LAVENDER_PINE_FENCE, ReCampedBlocks.LAVENDER_PINE_PLANKS);


        saplingItem(ReCampedSaplingBlocks.ASPEN_SAPLING);
        saplingItem(ReCampedSaplingBlocks.RED_OAK_SAPLING);
        saplingItem(ReCampedSaplingBlocks.AUTUMN_OAK_SAPLING);
        saplingItem(ReCampedSaplingBlocks.GOLDEN_BIRCH_SAPLING);
        saplingItem(ReCampedSaplingBlocks.HUGE_OAK_SAPLING);
        saplingItem(ReCampedSaplingBlocks.LAVENDER_PINE_SAPLING);


        basicItem(ReCampedFood.BEAR.get());
        basicItem(ReCampedFood.FOX.get());
        basicItem(ReCampedFood.COOKED_BEAR.get());
        basicItem(ReCampedFood.COOKED_FOX.get());
    }

    private ItemModelBuilder saplingItem(DeferredBlock<Block> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(ReCamped.MOD_ID,"block/" + item.getId().getPath()));
    }

    public void customSimpleBlockItem(DeferredBlock<?> block) {
        this.withExistingParent(block.getId().getPath(),
                ResourceLocation.fromNamespaceAndPath(ReCamped.MOD_ID, "block/" + block.getId().getPath()));
    }

    public void buttonItem(DeferredBlock<?> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/button_inventory"))
                .texture("texture",  ResourceLocation.fromNamespaceAndPath(ReCamped.MOD_ID,
                        "block/" + baseBlock.getId().getPath()));
    }

    public void fenceItem(DeferredBlock<?> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/fence_inventory"))
                .texture("texture",  ResourceLocation.fromNamespaceAndPath(ReCamped.MOD_ID,
                        "block/" + baseBlock.getId().getPath()));
    }

    public void wallItem(DeferredBlock<?> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/wall_inventory"))
                .texture("wall",  ResourceLocation.fromNamespaceAndPath(ReCamped.MOD_ID,
                        "block/" + baseBlock.getId().getPath()));
    }
}
