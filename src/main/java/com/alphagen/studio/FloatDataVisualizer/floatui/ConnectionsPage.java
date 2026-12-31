package com.alphagen.studio.FloatDataVisualizer.floatui;

import com.alphagen.studio.FloatDataVisualizer.data.ConnectionConfig;
import com.alphagen.studio.FloatDataVisualizer.data.ConnectionType;
import com.alphagen.studio.FloatDataVisualizer.data.SensorUnit;
import com.alphagen.studio.FloatDataVisualizer.data.TeamInfo;
import com.alphagen.studio.FloatDataVisualizer.floatui.control.FloatButton;
import com.alphagen.studio.FloatDataVisualizer.floatui.control.FloatLabel;
import com.alphagen.studio.FloatDataVisualizer.floatui.loaders.FontLibrary;
import com.alphagen.studio.FloatDataVisualizer.floatui.pane.FloatHBox;
import com.alphagen.studio.FloatDataVisualizer.floatui.pane.FloatScrollPane;
import com.alphagen.studio.FloatDataVisualizer.intel.IntelAPI;
import com.alphagen.studio.FloatDataVisualizer.intel.IntelSystem;
import com.alphagen.studio.FloatDataVisualizer.intel.Theme;
import com.alphagen.studio.FloatDataVisualizer.intel.Version;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.TilePane;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;

public class ConnectionsPage extends RootPane {
    private final FloatScrollPane scrollPane;

    private final FloatHBox topContainer;
    private final FloatHBox textContainer;

    private final FloatLabel appName;
    private final FloatLabel appVersion;
    private final FloatLabel pageName;
    private final IntelAPI intelApi;

    private final FloatHBox bottomContainer;
    private final FloatHBox mainButtonsContainer;
    private final SpecialFloatButton quitButton;
    private final FloatButton createConnectionButton;
    private final FloatButton readManualButton;
    private final FloatButton settingsButton;

    private final TilePane tilePane;

    private final ConnectionView view;

    public ConnectionsPage() {

        intelApi = IntelAPI.getInstance();
        view = intelApi.getConnectionView();

        // set top
        topContainer = new FloatHBox();

        textContainer = new FloatHBox();
        textContainer.setSpacing(10);
        textContainer.setPadding(new Insets(10));
        textContainer.setAlignment(Pos.BASELINE_LEFT);
        textContainer.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(textContainer, Priority.ALWAYS);

        appName = new FloatLabel("FloatDataVisualizer");
        appName.setFont(FontLibrary.getJETBRAINS_MONO_PARAGRAPH_FONT_24());
        appVersion = new FloatLabel("v" + IntelAPI.getInstance().getAppVersion());
        appVersion.setFont(FontLibrary.getJETBRAINS_MONO_PARAGRAPH_FONT_14());

        textContainer.getChildren().addAll(appName, appVersion);

        pageName = new FloatLabel("CONNECTIONS");
        pageName.setFont(FontLibrary.getJETBRAINS_MONO_PARAGRAPH_FONT_18());
        pageName.setPadding(new Insets(0, 18, 0, 0));

        topContainer.getChildren().addAll(textContainer, pageName);
        topContainer.setAlignment(Pos.BASELINE_LEFT);

        setTop(topContainer);

        // set center
        scrollPane = new FloatScrollPane();
        BorderPane.setMargin(scrollPane, new Insets(0, 0, 10, 0));
        scrollPane.setFitToWidth(true);

        tilePane = new TilePane();
        tilePane.setHgap(10);
        tilePane.setVgap(10);
        tilePane.setAlignment(Pos.CENTER);
        tilePane.setTileAlignment(Pos.TOP_CENTER);
        tilePane.setPadding(new Insets(16));
        scrollPane.setContent(tilePane);

        setCenter(scrollPane);

        // set bottom
        bottomContainer = new FloatHBox();
        bottomContainer.setAlignment(Pos.BASELINE_CENTER);
        bottomContainer.setSpacing(10);
        bottomContainer.setPadding(new Insets(10));

        mainButtonsContainer = new FloatHBox();
        mainButtonsContainer.setAlignment(Pos.BASELINE_CENTER);
        mainButtonsContainer.setSpacing(10);
        HBox.setHgrow(mainButtonsContainer, Priority.ALWAYS);

        quitButton = new SpecialFloatButton("Quit", Color.valueOf("#db441e"), Color.valueOf("#ed775a"), Color.WHITE);
        quitButton.setOnAction(e -> {
            intelApi.shutdown();
        });

        createConnectionButton = new FloatButton("Create");
        readManualButton = new FloatButton("Manual");
        settingsButton = new FloatButton("Settings");

        mainButtonsContainer.getChildren().addAll(createConnectionButton, readManualButton);
        bottomContainer.getChildren().addAll(settingsButton, mainButtonsContainer, quitButton);
        setBottom(bottomContainer);

    }

    public ConnectionsPage(Theme theme) {
        this();
        changeTheme(theme);
    }

    public void readConnections() {

    }

    @Override
    public void changeTheme(Theme theme) {
        super.changeTheme(theme);
        scrollPane.changeTheme(theme);
        topContainer.changeTheme(theme);
        textContainer.changeTheme(theme);
        appName.changeTheme(theme);
        appVersion.changeTheme(theme);
        pageName.changeTheme(theme);
        bottomContainer.changeTheme(theme);
        mainButtonsContainer.changeTheme(theme);
        quitButton.changeTheme(theme);
        createConnectionButton.changeTheme(theme);
        readManualButton.changeTheme(theme);
        settingsButton.changeTheme(theme);
    }
}
