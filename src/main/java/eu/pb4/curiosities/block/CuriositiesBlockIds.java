package eu.pb4.curiosities.block;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Util;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;

import java.util.Map;
import java.util.function.Function;

import static eu.pb4.curiosities.ModInit.id;

public interface CuriositiesBlockIds {
    ResourceKey<Block> PHASING_BLOCK = register("phasing_block");

    ResourceKey<Block> ANGEL_BLOCK = register("angel_block");

    ResourceKey<Block> INVISIBLE_PRESSURE_PLATE = register("invisible_pressure_plate");
    ResourceKey<Block>CROSS_RAIL = register("cross_rail");
    ResourceKey<Block> ELEVATOR = register("elevator");
    Map<DyeColor, ResourceKey<Block>> COLORED_ELEVATOR = Util.makeEnumMap(DyeColor.class,
            color -> register(color.getSerializedName() + "_elevator"));

    static ResourceKey<Block> register(String path) {
        return ResourceKey.create(Registries.BLOCK, id(path));
    }

    static void init() {
    }
}
