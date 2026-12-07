package eu.pb4.curiosities.block;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

import static eu.pb4.curiosities.ModInit.id;

public interface CuriositiesBlockTags {
    TagKey<Block> ELEVATORS = of("elevators");
    TagKey<Block> UNPHASEABLE = of("unphaseable");

    static TagKey<Block> of(String path) {
        return TagKey.create(Registries.BLOCK, id(path));
    }

    static void init() {
    }
}
