package com.alphagen.studio.FloatDataVisualizer.floatui.control;

import com.alphagen.studio.FloatDataVisualizer.floatui.theme.Themeable;
import com.alphagen.studio.FloatDataVisualizer.intel.Theme;
import javafx.geometry.Insets;
import javafx.scene.control.ListView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;

public class FloatListView<T> extends ListView<T> implements Themeable {

    // light theme
    private final Color lightThemeBackgroundColor = Color.valueOf("#");
    private final Color lightThemeTextColor = Color.valueOf("#");
    private final Color lightThemeScrollBarColor = Color.valueOf("#");
    // dark theme
    private final Color darkThemeBackgroundColor = Color.valueOf("#");
    private final Color darkThemeTextColor = Color.valueOf("#");
    private final Color darkThemeScrollBarColor = Color.valueOf("#");
    // other
    private final CornerRadii radii = new CornerRadii(7);
    private final Insets insets = Insets.EMPTY;
    // current theme
    private Color currBackground;
    private Color currText;

    public FloatListView() {
        setBackground(new Background(new BackgroundFill(
                currBackground,
                radii,
                insets
        )));
    }

    @Override
    public void changeTheme(Theme theme) {

    }
}
