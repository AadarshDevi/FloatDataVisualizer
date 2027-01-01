package com.alphagen.studio.FloatDataVisualizer.floatui.pane;

import com.alphagen.studio.FloatDataVisualizer.floatui.theme.Themeable;
import com.alphagen.studio.FloatDataVisualizer.intel.Theme;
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
public class FloatBorderPane extends BorderPane implements Themeable {

    public final Paint currentBackgroundColor;
    public final Paint currentBorderColor;

    public final Paint lightThemeBorderColor = Paint.valueOf("#f4f6fa");
    public final BorderStrokeStyle borderStroke = BorderStrokeStyle.SOLID;
    public final BorderWidths borderWidth = new BorderWidths(2.0);
    public final CornerRadii borderRadius = new CornerRadii(15);
    public final Paint lightThemeBackgroundColor = Paint.valueOf("#ffffff");
    public final Paint darkThemeBackgroundColor = Paint.valueOf("#151b2d");
    public final Paint darkThemeBorderColor = Paint.valueOf("#202943");

    CornerRadii radii = new CornerRadii(15);
    Insets insets = Insets.EMPTY;

    public FloatBorderPane() {

        currentBackgroundColor = lightThemeBackgroundColor;
        currentBorderColor = lightThemeBorderColor;

        setBackground(new Background(new BackgroundFill(
                currentBackgroundColor,
                radii,
                insets
        )));

        setBorder(new Border(new BorderStroke(
                currentBorderColor,
                borderStroke,
                borderRadius,
                borderWidth
        )));
    }

    public void changeCornerRadii(int radius) {
        BackgroundFill fill = getBackground().getFills().getFirst();
        Paint curPaint = fill.getFill();
        Insets curInsets = fill.getInsets();

        setBackground(new Background(new BackgroundFill(
                curPaint,
                new CornerRadii(radius),
                curInsets
        )));

        if (radius == 0) {
            setBorder(Border.EMPTY);
        } else {
            BorderStroke border = getBorder().getStrokes().getFirst();

            setBorder(new Border(new BorderStroke(
                    border.getTopStroke(),
                    border.getTopStyle(),
                    new CornerRadii(radius),
                    border.getWidths()
            )));
        }
    }

    public void changeTheme(Theme theme) {
        BackgroundFill fill = getBackground().getFills().getFirst();
        CornerRadii curRadii = fill.getRadii();
        Insets curInsets = fill.getInsets();

        setBackground(new Background(new BackgroundFill(
                switch (theme) {
                    case LIGHT -> lightThemeBackgroundColor;
                    case DARK -> darkThemeBackgroundColor;
                },
                curRadii,
                curInsets
        )));

        BorderStroke border = getBorder().getStrokes().getFirst();

        setBorder(new Border(new BorderStroke(
                switch (theme) {
                    case LIGHT -> lightThemeBorderColor;
                    case DARK -> darkThemeBorderColor;
                },
                border.getTopStyle(),
                border.getRadii(),
                border.getWidths()
        )));
    }
}
