package com.alphagen.studio.FloatDataVisualizer;


import com.alphagen.studio.FloatDataVisualizer.buoyui.backend.settings.SettingsManager;
import com.alphagen.studio.FloatDataVisualizer.buoyui.frontend.managers.StageManager;
import com.alphagen.studio.FloatDataVisualizer.buoyui.frontend.util.StageUtil;
import com.alphagen.studio.FloatDataVisualizer.floatui.page.PageView;
import com.alphagen.studio.FloatDataVisualizer.floatui.pane.FloatBorderPane;
import com.alphagen.studio.FloatDataVisualizer.intel.IntelAPI;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Objects;

public class Main extends Application {
    private static final Logger logger = LogManager.getLogger(Main.class);

    @Override
    public void start(Stage stage) throws Exception {

        // generate connections folder
        IntelAPI intelAPI = IntelAPI.getInstance();
        intelAPI.getConnectionsFolder();
        intelAPI.getSettingsFile();
        logger.info("IntelAPI ready for use.");

        // setup base page
        ConnectionViewerPage viewer = new ConnectionViewerPage();
        PageManager pageManager = new PageManager();
        pageManager.addPage(viewer);
        pageManager.switchPage(viewer.getPageName());
        logger.info("ConnectionViewerPage ready.");

        FloatWindow window = new FloatWindow(
                pageManager, viewer,
                "FloatData Visualizer"
        );
        window.getIcons().add(new Image(Objects.requireNonNull(Launcher.class.getResourceAsStream("buoyui/logos/ImageLogo.png"))));
        logger.info("FloatWindow ready.");
        window.show();

        boolean useOld = false;
        if (useOld) {

            StageManager.setMainStage(stage);
            stage.initStyle(StageStyle.TRANSPARENT);

            SettingsManager sm = SettingsManager.getInstance();

            StageManager.setConnectionsScene();
            Scene scene4 = StageManager.getConnectionsScene();
            stage.setScene(scene4);
            stage.setTitle("Float Data Visualizer");
            stage.getIcons().add(new Image(Objects.requireNonNull(Launcher.class.getResourceAsStream("buoyui/logos/ImageLogo.png"))));

            logger.info("Opening App");
            stage.show();
        }
    }
}
