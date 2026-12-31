package com.alphagen.studio.FloatDataVisualizer.floatui;

import com.alphagen.studio.FloatDataVisualizer.floatui.control.FloatButton;
import com.alphagen.studio.FloatDataVisualizer.intel.Theme;
import javafx.scene.paint.Color;

public class SpecialFloatButton extends FloatButton {
    public SpecialFloatButton(String text, Color baseColor, Color hoverColor, Color textColor) {
        super(text);
        lightThemeBackgroundColor = baseColor;
        darkThemeBackgroundColor = baseColor;
        currBackground = baseColor;

        lightThemeHoverBackgroundColor = hoverColor;
        darkThemeHoverBackgroundColor = hoverColor;
        currHover = baseColor;

        currText = textColor;
        changeTheme(Theme.DARK);
    }
}
