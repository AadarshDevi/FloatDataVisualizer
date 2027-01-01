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

        // todo: test pane start
//        PageView.getInstance();
//        AtomicReference<Theme> themeAtomicReference = new AtomicReference<>();
//        themeAtomicReference.set(Theme.LIGHT);
//        FloatBorderPane bp = new FloatBorderPane();
//        bp.setPrefSize(1153, 661);
//        bp.setPadding(new Insets(10));
//        FloatHBox hBox = new FloatHBox(5);
//        hBox.setAlignment(Pos.CENTER);
//        FloatButton testButton = new FloatButton("Change");
//        FloatButton exitButton = new FloatButton("Quit");
//        FloatContextMenu context = new FloatContextMenu();
//        context.getItems().addAll(new MenuItem("Quit"), new MenuItem("Dark"), new MenuItem("Switch"), new MenuItem("Theme"));
//        exitButton.setContextMenu(context);
//        exitButton.setOnAction(e -> {
//            System.exit(0);
//        });
//        FloatScrollPane scrollPane = new FloatScrollPane();
//        BorderPane.setMargin(scrollPane, new Insets(0, 0, 10, 0));
//        AnchorPane anchorPane = new AnchorPane();
//        anchorPane.setPrefSize(2048, 2048);
//        anchorPane.setBackground(Background.EMPTY);
//        scrollPane.setContent(anchorPane);
//        bp.setCenter(scrollPane);
//        hBox.getChildren().addAll(testButton, exitButton);
//        testButton.setOnAction(e -> {
//            themeAtomicReference.set((themeAtomicReference.get() == Theme.DARK) ? Theme.LIGHT : Theme.DARK);
//            testButton.changeTheme(themeAtomicReference.get());
//            bp.changeTheme(themeAtomicReference.get());
//            hBox.changeTheme(themeAtomicReference.get());
//            exitButton.changeTheme(themeAtomicReference.get());
//            context.changeTheme(themeAtomicReference.get());
//            scrollPane.changeTheme(themeAtomicReference.get());
//        });
//        bp.setBottom(hBox);
//        Scene scene2 = new Scene(bp);
//        scene2.setFill(null);
//        stage.setScene(scene2);
//        stage.setTitle("Float Data Visualizer");
//        testButton.fire();
//        stage.show();
        // todo: test pane end

        // todo: read settings file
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
