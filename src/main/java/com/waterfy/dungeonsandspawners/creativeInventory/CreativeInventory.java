package com.waterfy.dungeonsandspawners.creativeInventory;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

import java.util.List;

public class CreativeInventory {

    public void onInitialize(){}

    public static void addToInventory(ResourceKey<CreativeModeTab> creativeTab, Item[] items){
        CreativeModeTabEvents.modifyOutputEvent(creativeTab).register(output -> {
            for (Item i : items) {
                output.accept(i);
            }
        });
    }



}
