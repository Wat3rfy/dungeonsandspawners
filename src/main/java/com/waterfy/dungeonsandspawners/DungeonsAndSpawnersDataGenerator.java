package com.waterfy.dungeonsandspawners;

import com.waterfy.dungeonsandspawners.datagen.ModBlockTagsProvider;
import com.waterfy.dungeonsandspawners.datagen.ModLanguageProvider;
import com.waterfy.dungeonsandspawners.datagen.ModModelProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class DungeonsAndSpawnersDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		var pack = fabricDataGenerator.createPack();

		pack.addProvider(ModBlockTagsProvider::new);
		pack.addProvider(ModLanguageProvider::new);
		pack.addProvider(ModModelProvider::new);

	}
}
