package com.alphagen.studio.FloatDataVisualizer.floatui.loaders;

import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;

public class ColorLoader {

    public static final Paint BASIC_BLUE = Paint.valueOf("#04A4F9");
    public static final Paint BASIC_RED = Paint.valueOf("#ed4934");

    public static Paint getColor(Color color) {
        boolean isLight = !((0.299 * color.getRed() + 0.587 * color.getGreen() + 0.114 * color.getBlue()) > 0.5);

        if (isLight) {
            return (Color.WHITESMOKE);
        } else {
            return (Color.BLACK);
        }
    }
}


