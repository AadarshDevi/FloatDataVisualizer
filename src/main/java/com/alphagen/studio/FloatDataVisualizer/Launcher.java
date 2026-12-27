package com.alphagen.studio.FloatDataVisualizer;

import com.alphagen.studio.FloatDataVisualizer.comms.ProcessCode;
import com.alphagen.studio.FloatDataVisualizer.comms.Response;
import com.alphagen.studio.FloatDataVisualizer.intel.IntelAPI;
import javafx.application.Application;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Launcher {

    static void main(String[] args) {
        IntelAPI intelAPI = IntelAPI.getInstance();
        System.setProperty("app.log.dir", intelAPI.getLogFolder().toString());
        intelAPI.setupAPI();

        final Logger LOGGER = LogManager.getLogger(Launcher.class);

        Response folderCreationResponse = intelAPI.generateSystemFolders();
        if (folderCreationResponse.processCode() == ProcessCode.FOLDER_CREATION_EXCEPTION) {
            // todo use a better exit app
            LOGGER.error("Unable to create folder: {}", folderCreationResponse.message());
            LOGGER.error("Exited FloatData Visualizer with code {}", ProcessCode.FOLDER_CREATION_EXCEPTION);
            System.exit(ProcessCode.FOLDER_CREATION_EXCEPTION.name().hashCode());
        }

        LOGGER.info("Starting FloatDataVisualizer...");
        LOGGER.info("Log Folder: {}", intelAPI.getLogFolder().toString());
        LOGGER.info("Data Folder: {}", intelAPI.getDataFolder().toString());
        LOGGER.info("Settings Folder: {}", intelAPI.getSettingsFolder().toString());
        Application.launch(Main.class, args);
    }
}