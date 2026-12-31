package com.alphagen.studio.FloatDataVisualizer;


import com.alphagen.studio.FloatDataVisualizer.buoyui.frontend.managers.StageManager;
import com.alphagen.studio.FloatDataVisualizer.floatui.FloatContextMenu;
import com.alphagen.studio.FloatDataVisualizer.floatui.control.FloatButton;
import com.alphagen.studio.FloatDataVisualizer.floatui.page.PageView;
import com.alphagen.studio.FloatDataVisualizer.floatui.pane.FloatBorderPane;
import com.alphagen.studio.FloatDataVisualizer.floatui.pane.FloatHBox;
import com.alphagen.studio.FloatDataVisualizer.floatui.pane.FloatScrollPane;
import com.alphagen.studio.FloatDataVisualizer.intel.IntelAPI;
import com.alphagen.studio.FloatDataVisualizer.intel.Theme;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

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

        // todo: test pane start
        PageView.getInstance();
        AtomicReference<Theme> themeAtomicReference = new AtomicReference<>();
        themeAtomicReference.set(Theme.LIGHT);
        FloatBorderPane bp = new FloatBorderPane();
        bp.setPrefSize(1153, 661);
        bp.setPadding(new Insets(10));
        FloatHBox hBox = new FloatHBox(5);
        hBox.setAlignment(Pos.CENTER);
        FloatButton testButton = new FloatButton("Change");
        FloatButton exitButton = new FloatButton("Quit");
        FloatContextMenu context = new FloatContextMenu();
        context.getItems().addAll(new MenuItem("Quit"), new MenuItem("Dark"), new MenuItem("Switch"), new MenuItem("Theme"));
        exitButton.setContextMenu(context);
        exitButton.setOnAction(e -> {
            System.exit(0);
        });
        FloatScrollPane scrollPane = new FloatScrollPane();
        BorderPane.setMargin(scrollPane, new Insets(0, 0, 10, 0));
        AnchorPane anchorPane = new AnchorPane();
        anchorPane.setPrefSize(2048, 2048);
        anchorPane.setBackground(Background.EMPTY);
        scrollPane.setContent(anchorPane);
        bp.setCenter(scrollPane);
        hBox.getChildren().addAll(testButton, exitButton);
        testButton.setOnAction(e -> {
            themeAtomicReference.set((themeAtomicReference.get() == Theme.DARK) ? Theme.LIGHT : Theme.DARK);
            testButton.changeTheme(themeAtomicReference.get());
            bp.changeTheme(themeAtomicReference.get());
            hBox.changeTheme(themeAtomicReference.get());
            exitButton.changeTheme(themeAtomicReference.get());
            context.changeTheme(themeAtomicReference.get());
            scrollPane.changeTheme(themeAtomicReference.get());
        });
        bp.setBottom(hBox);
        Scene scene2 = new Scene(bp);
        scene2.setFill(null);
        stage.setScene(scene2);
        stage.setTitle("Float Data Visualizer");
        testButton.fire();
        stage.show();
        // todo: test pane end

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
