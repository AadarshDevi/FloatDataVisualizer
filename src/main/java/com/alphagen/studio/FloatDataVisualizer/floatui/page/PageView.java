package com.alphagen.studio.FloatDataVisualizer.floatui.page;

import com.alphagen.studio.FloatDataVisualizer.floatui.ConnectionsPage;
import com.alphagen.studio.FloatDataVisualizer.intel.Theme;

public class PageView {
    private static PageView instance;
    private ConnectionsPage connectionsPane;

    public PageView() {
    }

    public static PageView getInstance() {
        if (instance == null) instance = new PageView();
        return instance;
    }

    public ConnectionsPage getConnectionsPage() {
        if (connectionsPane == null) connectionsPane = new ConnectionsPage(Theme.DARK);
        connectionsPane.readConnections();
        return connectionsPane;
    }

    public void setSettingsPage() {
    }

    public void setGraphPage() {
    }
}
