package com.alphagen.studio.FloatDataVisualizer;

import com.alphagen.studio.FloatDataVisualizer.buoyui.BuoyUI;
import com.alphagen.studio.FloatDataVisualizer.intel.IntelAPI;
import javafx.application.Application;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Launcher {
//
//    private static final Logger LOGGER = LogManager.getLogger(Launcher.class);

    static void main(String[] args) {
        IntelAPI intelAPI = IntelAPI.getInstance();
        System.setProperty("app.log.dir", intelAPI.getLogFolder().toString());

        final Logger LOGGER = LogManager.getLogger(Launcher.class);
        LOGGER.info("Starting FloatDataVisualizer...");
        LOGGER.info("Log Folder: {}", intelAPI.getLogFolder().toString());
        LOGGER.info("Data Folder: {}", intelAPI.getDataFolder().toString());
        LOGGER.info("Settings Folder: {}", intelAPI.getSettingsFolder().toString());
        Application.launch(BuoyUI.class, args);
//        Application.launch(Main.class, args);
    }

}