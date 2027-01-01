package com.alphagen.studio.FloatDataVisualizer.floatui.viewer;

import com.alphagen.studio.FloatDataVisualizer.floatui.pages.FloatPage;
import com.alphagen.studio.FloatDataVisualizer.floatui.pane.FloatScrollPane;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.TilePane;

public class ConnectionViewerPage extends FloatPage {

    private final FloatScrollPane scrollPane;
    private final TilePane tilePane;

    public ConnectionViewerPage() {
        super("ConnectionViewer");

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

    }

    @Override
    public boolean load() {
        return false;
    }

    @Override
    public boolean save() {
        return false;
    }
}
