package com.alphagen.studio.FloatDataVisualizer.floatui.page;

import com.alphagen.studio.FloatDataVisualizer.floatui.pages.RootPage;
import com.alphagen.studio.FloatDataVisualizer.intel.Theme;

public class PageView {
    private static PageView instance;
    private RootPage connectionsPane;

    public PageView() {
    }

    public static PageView getInstance() {
        if (instance == null) instance = new PageView();
        return instance;
    }

    public RootPage getConnectionsPage() {
        if (connectionsPane == null) connectionsPane = new RootPage(Theme.DARK);
        connectionsPane.readConnections();
        return connectionsPane;
    }

    public void setSettingsPage() {
    }

    public void setGraphPage() {
    }
}
