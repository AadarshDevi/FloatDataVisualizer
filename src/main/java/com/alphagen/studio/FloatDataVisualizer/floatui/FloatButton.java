package com.alphagen.studio.FloatDataVisualizer.floatui;

import com.alphagen.studio.FloatDataVisualizer.floatui.loaders.FontLibrary;
import com.alphagen.studio.FloatDataVisualizer.floatui.loaders.SVGLibrary;
import javafx.animation.Interpolator;
import javafx.animation.Transition;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.util.Duration;

public class FloatButton extends Button {

    Paint lightThemeBackgroundColor = Paint.valueOf("#ffffff");
    Paint lightThemeHoverBackgroundColor = Paint.valueOf("#eeeeee");
    Paint darkThemeBackgroundColor = Paint.valueOf("#ffffff");

    CornerRadii radii = new CornerRadii(7);
    Insets insets = Insets.EMPTY;

    public FloatButton(String text, String svgPath) {
        this();
        setGraphic(SVGLibrary.getSVG(svgPath));
        setText(text);
    }

    public FloatButton() {
        setBackground(new Background(
                new BackgroundFill(
                        lightThemeBackgroundColor,
                        radii,
                        insets
                )
        ));
        setFont(FontLibrary.getPARAGRAPH_FONT_15());
        setGraphicTextGap(10);
    }
}
