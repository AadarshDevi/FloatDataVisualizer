package com.alphagen.studio.FloatDataVisualizer;


import com.alphagen.studio.FloatDataVisualizer.buoyui.backend.settings.SettingsManager;
import com.alphagen.studio.FloatDataVisualizer.buoyui.frontend.managers.StageManager;
import com.alphagen.studio.FloatDataVisualizer.floatui.FloatBorderPane;
import com.alphagen.studio.FloatDataVisualizer.floatui.FloatButton;
import com.alphagen.studio.FloatDataVisualizer.intel.IntelAPI;
import com.alphagen.studio.FloatDataVisualizer.intel.Theme;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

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

        AtomicReference<Theme> themeAtomicReference = new AtomicReference<>();
        themeAtomicReference.set(Theme.DARK);
        FloatBorderPane bp = new FloatBorderPane();
        bp.setPrefSize(800, 600);
        FloatButton testButton = new FloatButton("Change");
        testButton.setOnAction(e -> {
            themeAtomicReference.set((themeAtomicReference.get() == Theme.DARK) ? Theme.LIGHT : Theme.DARK);
            testButton.changeTheme(themeAtomicReference.get());
            bp.changeTheme(themeAtomicReference.get());
        });
        bp.setCenter(testButton);
        Scene scene2 = new Scene(bp);
        scene2.setFill(null);
        Stage stage2 = new Stage();
        stage2.setScene(scene2);
        stage2.setTitle("Float Data Visualizer");
        stage2.show();

        // todo: read settings file
        SettingsManager sm = SettingsManager.getInstance();

        StageManager.setConnectionsScene();
        Scene scene = StageManager.getConnectionsScene();
        stage.setScene(scene);
        stage.setTitle("Float Data Visualizer");
        stage.getIcons().add(new Image(Objects.requireNonNull(Launcher.class.getResourceAsStream("buoyui/logos/ImageLogo.png"))));

        logger.info("Opening App");
        stage.show();
    }
}
