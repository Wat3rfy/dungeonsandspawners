package com.waterfy.dungeonsandspawners.datagen;

import com.google.gson.JsonObject;
import com.waterfy.dungeonsandspawners.DungeonsAndSpawners;
import com.waterfy.dungeonsandspawners.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;

import java.nio.file.Path;
import java.util.concurrent.CompletableFuture;

public class ModModelProvider extends FabricModelProvider {

    private final FabricPackOutput output;

    public ModModelProvider(FabricPackOutput output) {
        super(output);
        this.output = output;
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
    }

    @Override
    public CompletableFuture<?> run(CachedOutput cachedOutput) {
        // Generates the default models for registered content (and validates them),
        // then writes our custom spawner item model on top so it matches the vanilla
        // spawner's appearance exactly (cage + the mob rendered by the block entity renderer).
        return super.run(cachedOutput).thenCompose(unused -> {
            Path itemModelPath = output.getOutputFolder(PackOutput.Target.RESOURCE_PACK)
                    .resolve(DungeonsAndSpawners.MOD_ID)
                    .resolve("items")
                    .resolve("zombie_spawner.json");

            JsonObject model = new JsonObject();
            JsonObject modelReference = new JsonObject();
            modelReference.addProperty("type", "minecraft:model");
            modelReference.addProperty("model", "minecraft:block/spawner");
            model.add("model", modelReference);

            return DataProvider.saveStable(cachedOutput, model, itemModelPath);
        });
    }
}
