package com.azoolotl.goodforgesd;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Goodforgesd implements ModInitializer {
    public static final String MOD_ID = "goodforgesd";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Goodforgesd initialized.");
    }
}
