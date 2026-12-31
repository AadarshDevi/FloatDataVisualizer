package com.alphagen.studio.FloatDataVisualizer.floatui;

import com.alphagen.studio.FloatDataVisualizer.floatui.loaders.FontLibrary;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Region;

public class FloatMenuItem extends FloatLabel {


    public FloatMenuItem(String text, Label label, Node graphic) {

        super(text, graphic);

        currBackground = lightThemeBackgroundColor;
        currHover = lightThemeHoverBackgroundColor;
        currText = lightThemeTextColor;

        setFont(FontLibrary.getJETBRAINS_MONO_PARAGRAPH_FONT_12());
        setWrapText(false);
        setMinWidth(Region.USE_PREF_SIZE);
        setBackground(new Background(new BackgroundFill(
                currBackground,
                radii,
                insets
        )));
        setTextFill(currText);

        label.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
        label.setBackground(Background.EMPTY);
        label.setPadding(new Insets(0, 4, 0, 4));

        hoverProperty().addListener((obs, was, is) -> {
            setBackground(new Background(new BackgroundFill(
                    is ? currHover : currBackground,
                    radii,
                    insets
            )));
        });
    }

    public FloatMenuItem(String text, Label label) {
        this(text, label, null);
    }
}
