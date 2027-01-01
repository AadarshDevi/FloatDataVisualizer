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

        StageManager.setMainStage(stage);
        stage.initStyle(StageStyle.TRANSPARENT);

        logger.info("Initializing Backend");

        logger.info("Finding Folders");

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);

        PageView pageView = PageView.getInstance();
        FloatBorderPane root = pageView.getConnectionsPage();
        Scene scene = new Scene(root);
        scene.setFill(null);
        Stage stage2 = new Stage();
        stage2.setScene(scene);
        stage2.initStyle(StageStyle.TRANSPARENT);
        stage2.setTitle("Float Data Visualizer");
        stage2.getIcons().add(new Image(Objects.requireNonNull(Launcher.class.getResourceAsStream("buoyui/logos/ImageLogo.png"))));
        StageUtil.customTitleBarDrag(stage2, scene, root);
        stage2.show();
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
