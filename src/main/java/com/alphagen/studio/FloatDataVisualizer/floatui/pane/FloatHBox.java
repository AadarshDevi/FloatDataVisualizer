package com.alphagen.studio.FloatDataVisualizer.floatui.pane;

import com.alphagen.studio.FloatDataVisualizer.floatui.theme.Themeable;
import com.alphagen.studio.FloatDataVisualizer.intel.Theme;
import javafx.geometry.Insets;
import javafx.scene.layout.*;
import javafx.scene.paint.Paint;

public class FloatHBox extends HBox implements Themeable {

    public static final Paint lightThemeBorderColor = Paint.valueOf("#f4f6fa");
    public static final BorderStrokeStyle borderStroke = BorderStrokeStyle.SOLID;
    public static final BorderWidths borderWidth = new BorderWidths(2.0);
    public static final CornerRadii borderRadius = new CornerRadii(15);
    public final Paint currentBackgroundColor;
    public final Paint darkThemeBackgroundColor = Paint.valueOf("#151b2d");
    Paint lightThemeBackgroundColor = Paint.valueOf("#ffffff");
    CornerRadii radii = new CornerRadii(0);
    Insets insets = Insets.EMPTY;

    public FloatHBox() {

        currentBackgroundColor = lightThemeBackgroundColor;

        setBackground(new Background(new BackgroundFill(
                currentBackgroundColor,
                radii,
                insets
        )));
    }

    public FloatHBox(int spacing) {
        this();
        setSpacing(spacing);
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
    }
}
