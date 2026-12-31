package com.alphagen.studio.FloatDataVisualizer.floatui.page;

import com.alphagen.studio.FloatDataVisualizer.floatui.pane.FloatBorderPane;
import com.alphagen.studio.FloatDataVisualizer.floatui.pane.FloatHBox;

public class HomePage {
    public void setConnectionsPage(FloatBorderPane floatBorderPane) {
        FloatHBox hBox = new FloatHBox();
        floatBorderPane.setBottom(hBox);
    }

    public void setSettingsPage(FloatBorderPane floatBorderPane) {
    }
}
