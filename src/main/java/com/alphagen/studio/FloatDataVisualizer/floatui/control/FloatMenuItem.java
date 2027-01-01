package com.alphagen.studio.FloatDataVisualizer.floatui.control;

import com.alphagen.studio.FloatDataVisualizer.floatui.loaders.FontLibrary;
import com.alphagen.studio.FloatDataVisualizer.floatui.theme.Themeable;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Region;

public class FloatMenuItem extends FloatLabel implements Themeable {

    public FloatMenuItem(String text, Label label, Node graphic, Region menu) {

        super(text, graphic);

        currBackground = lightThemeBackgroundColor;
        currHover = lightThemeHoverBackgroundColor;
        currText = lightThemeTextColor;

        setFont(FontLibrary.getJETBRAINS_MONO_PARAGRAPH_FONT_12());
        setWrapText(false);
        setMinWidth(Region.USE_PREF_SIZE);
        setBackground(Background.EMPTY);
        setTextFill(currText);

        label.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
        label.setBackground(Background.EMPTY);
        label.setPadding(new Insets(0, 4, 0, 4));

        menu.hoverProperty().addListener((obs, was, is) -> {
            menu.setBackground(new Background(new BackgroundFill(
                    is ? currHover : currBackground,
                    radii,
                    insets
            )));
        });
    }

    public FloatMenuItem(String text, Label label, Region menu) {
        this(text, label, null, menu);
    }
}
