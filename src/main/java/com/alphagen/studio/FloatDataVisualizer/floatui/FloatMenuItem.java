package com.alphagen.studio.FloatDataVisualizer.floatui;

import com.alphagen.studio.FloatDataVisualizer.floatui.loaders.FontLibrary;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.Region;

public class FloatMenuItem extends FloatLabel {


    public FloatMenuItem(String text, Label label, Node graphic) {
        super(text, graphic);

        setFont(FontLibrary.getJETBRAINS_MONO_PARAGRAPH_FONT_12());
        setWrapText(false);
        setMinWidth(Region.USE_PREF_SIZE);
        setBackground(Background.EMPTY);
        setTextFill(currText);

        label.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
        label.setBackground(Background.EMPTY);
        label.setPadding(new Insets(0, 4, 0, 4));
    }

    public FloatMenuItem(String text, Label label) {
        this(text, label, null);
    }

//    @Override
//    public void changeTheme(Theme theme) {
//        switch (theme) {
//            case DARK -> {
//                currText = darkThemeTextColor;
//            }
//            case LIGHT -> {
//
//            }
//        }
//    }
}
