package com.alphagen.studio.FloatDataVisualizer;

import com.alphagen.studio.FloatDataVisualizer.buoyui.BuoyUI;
import com.alphagen.studio.FloatDataVisualizer.intel.IntelAPI;
import javafx.application.Application;

public class Launcher {
//
//    private static final Logger LOGGER = LogManager.getLogger(Launcher.class);

    static void main(String[] args) {
        IntelAPI intelAPI = IntelAPI.getInstance();
        System.setProperty("app.log.dir", intelAPI.getLogFolder().toString());
        LOGGER.info("Starting FloatDataVisualizer");
        Application.launch(BuoyUI.class, args);
//        Application.launch(Main.class, args);
    }

}