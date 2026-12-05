package com.gaiaryde.magicofgaiar;

import com.gaiaryde.magicofgaiar.item.ModItems;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MagicOfGaiar implements ModInitializer {

	public static final String MOD_ID = "magic-of-gaiar";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerItems();
		LOGGER.info("Magic of Gaiar initialized!");
	}
}