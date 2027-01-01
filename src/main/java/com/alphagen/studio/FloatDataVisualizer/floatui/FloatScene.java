package com.alphagen.studio.FloatDataVisualizer.floatui;

import com.alphagen.studio.FloatDataVisualizer.floatui.theme.Themeable;
import com.alphagen.studio.FloatDataVisualizer.intel.Theme;
import javafx.scene.Parent;
import javafx.scene.Scene;

public class FloatScene extends Scene implements Themeable {

    public FloatScene(Parent root) {
        super(root);
        setFill(null);
    }

    @Override
    public void changeTheme(Theme theme) {

    }
}
