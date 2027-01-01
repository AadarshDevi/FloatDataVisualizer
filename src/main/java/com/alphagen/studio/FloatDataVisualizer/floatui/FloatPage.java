package com.alphagen.studio.FloatDataVisualizer.floatui;

import com.alphagen.studio.FloatDataVisualizer.floatui.pane.FloatBorderPane;
import com.alphagen.studio.FloatDataVisualizer.intel.IntelAPI;
import lombok.Getter;
import lombok.NonNull;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class FloatPage extends FloatBorderPane implements FloatPageInterface {
    @Getter
    protected final String pageName;
    protected final IntelAPI intelAPI;
    protected final Logger logger = LogManager.getLogger(getClass());

    public FloatPage(@NonNull String pageName) {
        if (pageName.isEmpty()) throw new IllegalArgumentException("Page Name cannot be empty");
        this.pageName = pageName;
        intelAPI = new IntelAPI();
    }
}
