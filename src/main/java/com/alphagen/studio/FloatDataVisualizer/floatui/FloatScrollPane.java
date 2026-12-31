package com.alphagen.studio.FloatDataVisualizer.floatui;

import com.alphagen.studio.FloatDataVisualizer.intel.Theme;
import javafx.geometry.Insets;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;

public class FloatScrollPane extends ScrollPane {
    
    // light theme
    private final Color lightThemeBackgroundColor = Color.valueOf("#ffffff");
    private final Color lightThemeScrollBarColor = Color.valueOf("#028fffff");
    // dark theme
    private final Color darkThemeBackgroundColor = Color.valueOf("#202943");
    private final Color darkThemeScrollBarColor = Color.valueOf("#028fffff");
    // other
    private final CornerRadii radii = new CornerRadii(10);
    private final Insets insets = Insets.EMPTY;
    // current theme
    private Color currBackground;

    public FloatScrollPane() {

        currBackground = lightThemeBackgroundColor;

        setBackground(new Background(new BackgroundFill(
                currBackground,
                radii,
                insets
        )));
    }

    public void changeTheme(Theme theme) {
        switch (theme) {
            case LIGHT -> {
                currBackground = lightThemeBackgroundColor;
            }
            case DARK -> {
                currBackground = darkThemeBackgroundColor;
            }
        }

        setBackground(new Background(new BackgroundFill(
                currBackground,
                radii,
                insets
        )));
    }
}
