package eu.pb4.curiosities.item;

import eu.pb4.curiosities.block.CuriositiesBlockIds;
import eu.pb4.curiosities.block.CuriositiesBlocks;
import eu.pb4.curiosities.entity.CuriositiesEntities;
import eu.pb4.curiosities.item.block.AngelBlockItem;
import eu.pb4.curiosities.item.block.PhaserItem;
import eu.pb4.curiosities.item.tool.CraftingSlateItem;
import eu.pb4.curiosities.item.tool.PolymerMinecartItem;
import eu.pb4.curiosities.item.tool.SlimeBucketItem;
import eu.pb4.curiosities.mixin.LevelLightEngineAccessor;
import eu.pb4.curiosities.other.CuriositiesUtils;
import eu.pb4.curiosities.other.EntityLightEngine;
import eu.pb4.factorytools.api.item.FactoryBlockItem;
import eu.pb4.polymer.core.api.block.PolymerBlock;
import eu.pb4.polymer.core.api.block.PolymerBlockUtils;
import eu.pb4.polymer.core.api.item.PolymerCreativeModeTabUtils;
import eu.pb4.polymer.core.api.item.SimplePolymerItem;
import net.minecraft.core.Registry;
import net.minecraft.core.SectionPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Util;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.level.block.Block;

import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;

import static eu.pb4.curiosities.ModInit.id;

public interface CuriositiesItemIds {
    ResourceKey<Item> PHASER = register("phaser");
    ResourceKey<Item> CRAFTING_SLATE = register("crafting_slate");
    ResourceKey<Item> SLIME_BOOTS = register("slime_boots");
    ResourceKey<Item> MINING_HELMET = register("mining_helmet");
    ResourceKey<Item> JUKEBOX_MINECART = register("jukebox_minecart");
    ResourceKey<Item> SLIME_BUCKET = register("slime_bucket");

    ResourceKey<Item> INVISIBLE_PRESSURE_PLATE = register(CuriositiesBlockIds.INVISIBLE_PRESSURE_PLATE);
    ResourceKey<Item> CROSS_RAIL = register(CuriositiesBlockIds.CROSS_RAIL);
    ResourceKey<Item> ANGEL_BLOCK = register(CuriositiesBlockIds.ANGEL_BLOCK);
    ResourceKey<Item> ELEVATOR = register(CuriositiesBlockIds.ELEVATOR);
    Map<DyeColor, ResourceKey<Item>> COLORED_ELEVATOR = Util.makeEnumMap(DyeColor.class, color -> register(CuriositiesBlockIds.COLORED_ELEVATOR.get(color)));


    static ResourceKey<Item> register(ResourceKey<Block> block) {
        return block.dependent(Registries.ITEM, "");
    }
    static ResourceKey<Item> register(String path) {
        return ResourceKey.create(Registries.ITEM, id(path));
    }
}