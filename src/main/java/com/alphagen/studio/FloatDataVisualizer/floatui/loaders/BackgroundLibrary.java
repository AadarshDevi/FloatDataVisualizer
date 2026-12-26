package com.alphagen.studio.FloatDataVisualizer.floatui.loaders;

import javafx.geometry.Insets;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;

public class BackgroundLibrary {
    public static final Background BASE_BACKGROUND = new Background(new BackgroundFill(
            Color.WHITESMOKE,
            new CornerRadii(4),
            Insets.EMPTY
    ));
    public static final Background BASE_BACKGROUND_DARKER = new Background(new BackgroundFill(
            ((Color) BackgroundLibrary.BASE_BACKGROUND.getFills().getFirst().getFill()).deriveColor(0, 1, 0.9, 1),
            new CornerRadii(4),
            Insets.EMPTY
    ));
}
