package eu.pb4.curiosities.datagen;

import eu.pb4.curiosities.block.CuriositiesBlockTags;
import eu.pb4.curiosities.block.CuriositiesBlockIds;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.references.BlockIds;
import net.minecraft.references.BlockItemIds;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.Collection;
import java.util.concurrent.CompletableFuture;


class BlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {

    public BlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        //noinspection unchecked
        this.tag(CuriositiesBlockTags.ELEVATORS)
                .add(CuriositiesBlockIds.ELEVATOR)
                .addAll((Collection<ResourceKey<Block>>) (Object) CuriositiesBlockIds.COLORED_ELEVATOR.values());

        this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .addOptionalTag(CuriositiesBlockTags.ELEVATORS)
                .add(CuriositiesBlockIds.INVISIBLE_PRESSURE_PLATE)
                .add(CuriositiesBlockIds.CROSS_RAIL)
        ;

        this.tag(CuriositiesBlockTags.UNPHASEABLE)
                .addOptionalTag(CuriositiesBlockTags.ELEVATORS)
                .addOptionalTag(ConventionalBlockTags.OBSIDIANS)
                .addOptionalTag(ConventionalBlockTags.RELOCATION_NOT_SUPPORTED)
                .add(BlockItemIds.BEDROCK.block())
                .add(BlockItemIds.BARRIER.block())
                .add(BlockIds.END_PORTAL)
                .add(BlockIds.NETHER_PORTAL)
                .add(BlockItemIds.END_PORTAL_FRAME.block());

        this.tag(BlockTags.RAILS)
                .add(CuriositiesBlockIds.CROSS_RAIL);
    }
}
