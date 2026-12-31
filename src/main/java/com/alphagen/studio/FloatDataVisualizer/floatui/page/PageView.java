package com.alphagen.studio.FloatDataVisualizer.floatui.page;

import javafx.scene.layout.BorderPane;

public class PageView {
    private static PageView instance;
    BorderPane root;

    public PageView() {
        root = new BorderPane();
        
    }

    public static PageView getInstance() {
        if (instance == null) instance = new PageView();
        return instance;
    }

    public void setConnectionsPage() {
    }

    public void setSettingsPage() {
    }

    public void setGraphPage() {
    }
}
