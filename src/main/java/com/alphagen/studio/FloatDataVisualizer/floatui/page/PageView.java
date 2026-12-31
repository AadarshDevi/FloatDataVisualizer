package com.alphagen.studio.FloatDataVisualizer.floatui.page;

import com.alphagen.studio.FloatDataVisualizer.floatui.ConnectionsPage;

public class PageView {
    private static PageView instance;
    private ConnectionsPage connectionsPane;

    public PageView() {
    }

    public static PageView getInstance() {
        if (instance == null) instance = new PageView();
        return instance;
    }

    public ConnectionsPage setConnectionsPage() {
        if (connectionsPane == null) connectionsPane = new ConnectionsPage();
        connectionsPane.readConnections();
        return connectionsPane;
    }

    public void setSettingsPage() {
    }

    public void setGraphPage() {
    }
}
