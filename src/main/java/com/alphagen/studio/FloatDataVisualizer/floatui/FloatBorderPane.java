package com.alphagen.studio.FloatDataVisualizer.floatui;

import javafx.geometry.Insets;
import javafx.scene.layout.*;
import javafx.scene.paint.Paint;

/**
 * FloatBorderPane is the equivalent of the CSS version.
 * <p>
 * The CSS this replaces is:
 * {@snippet lang = "CSS":
 * .root{
 * -fx-background-radius: 20px;
 *    -fx-background-color: #ffffff;
 *    -fx-border-radius: 15px;
 *    -fx-border-width: 2px;
 *    -fx-border-color: #f4f6fa;
 * }
 *}
 */
public class FloatBorderPane extends BorderPane {

    public static final Paint lightThemeBorderColor = Paint.valueOf("#f4f6fa");
    public static final BorderStrokeStyle borderStroke = BorderStrokeStyle.SOLID;
    public static final BorderWidths borderWidth = new BorderWidths(2.0);
    public static final CornerRadii borderRadius = new CornerRadii(15);
    Paint lightThemeBackgroundColor = Paint.valueOf("#ffffff");

    CornerRadii radii = new CornerRadii(20);
    Insets insets = Insets.EMPTY;

    public FloatBorderPane() {
        setBackground(new Background(new BackgroundFill(
                lightThemeBackgroundColor,
                radii,
                insets
        )));

        setBorder(new Border(new BorderStroke(
                lightThemeBorderColor,
                borderStroke,
                borderRadius,
                borderWidth
        )));
    }
}
