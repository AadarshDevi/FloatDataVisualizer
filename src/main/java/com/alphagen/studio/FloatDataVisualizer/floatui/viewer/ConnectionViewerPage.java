package com.alphagen.studio.FloatDataVisualizer.floatui.viewer;

import com.alphagen.studio.FloatDataVisualizer.floatui.pages.FloatPage;
import lombok.NonNull;

public class ConnectionViewerPage extends FloatPage {
    public ConnectionViewerPage(@NonNull String pageName) {
        super(pageName);
    }

    @Override
    public boolean init() {
        return false;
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
