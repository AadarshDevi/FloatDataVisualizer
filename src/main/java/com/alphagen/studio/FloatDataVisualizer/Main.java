package com.alphagen.studio.FloatDataVisualizer;


import com.alphagen.studio.FloatDataVisualizer.buoyui.backend.settings.SettingsManager;
import com.alphagen.studio.FloatDataVisualizer.buoyui.frontend.managers.StageManager;
import com.alphagen.studio.FloatDataVisualizer.intel.IntelAPI;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.image.Image;
import javafx.stage.Stage;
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

        logger.info("Initializing Backend");

        logger.info("Finding Folders");

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);

        FloatBorderPane bp = new FloatBorderPane();
        bp.setPrefSize(800, 600);
        bp.setCenter(new FloatButton("Create"));
        Scene scene = new Scene(bp);
        scene.setFill(null);
        stage.setScene(scene);
        stage.setTitle("Float Data Visualizer");
        stage.show();

        // todo: read settings file
//        SettingsManager sm = SettingsManager.getInstance();
//
//        StageManager.setConnectionsScene();
//        Scene scene = StageManager.getConnectionsScene();
//        stage.setScene(scene);
//        stage.setTitle("Float Data Visualizer");
//        stage.getIcons().add(new Image(Objects.requireNonNull(Launcher.class.getResourceAsStream("buoyui/logos/ImageLogo.png"))));
//
//        logger.info("Opening App");
//        stage.show();
    }
}
