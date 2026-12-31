package com.alphagen.studio.FloatDataVisualizer.floatui;

import com.alphagen.studio.FloatDataVisualizer.floatui.control.FloatButton;
import com.alphagen.studio.FloatDataVisualizer.floatui.control.FloatLabel;
import com.alphagen.studio.FloatDataVisualizer.floatui.loaders.FontLibrary;
import com.alphagen.studio.FloatDataVisualizer.floatui.pane.FloatHBox;
import com.alphagen.studio.FloatDataVisualizer.floatui.pane.FloatScrollPane;
import com.alphagen.studio.FloatDataVisualizer.intel.IntelAPI;
import com.alphagen.studio.FloatDataVisualizer.intel.Theme;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;

public class ConnectionsPage extends RootPane {
    private final FloatScrollPane scrollPane;

    private final FloatHBox topContainer;
    private final FloatHBox textContainer;

    private final FloatLabel appName;
    private final FloatLabel appVersion;
    private final FloatLabel pageName;
    private final IntelAPI intelApi;

    public ConnectionsPage() {

        intelApi = IntelAPI.getInstance();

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
        appVersion = new FloatLabel(IntelAPI.getInstance().getAppVersion());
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
        setCenter(scrollPane);

        // set bottom
        FloatHBox bottomContainer = new FloatHBox();
    }

    public void readConnections() {

    }

    @Override
    public void changeTheme(Theme theme) {
        super.changeTheme(theme);
        topContainer.changeTheme(theme);
        textContainer.changeTheme(theme);
        appName.changeTheme(theme);
        appVersion.changeTheme(theme);
    }
}
