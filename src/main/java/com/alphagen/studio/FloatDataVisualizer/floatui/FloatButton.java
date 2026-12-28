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

/**
 * FloatButton replaces JavaFX Button with CSS
 * <p>
 * {@snippet lang = "CSS":
 *
 * .buttons {
 *    -fx-background-color: #ffffff;
 *    -fx-background-radius: 7px;
 *
 *    -fx-border-width: 1px;
 *    -fx-border-radius: 7px;
 *    -fx-border-color: transparent;
 *
 *    -fx-font-family: "Bahnschrift SemiBold Condensed";
 *    -fx-text-fill: #000000;
 *    -fx-font-weight: bold;
 *    -fx-font-size: 15px;
 *
 *    transition: -fx-background-color 0.25s;
 * }
 *
 * .buttons:hover {
 *    -fx-background-color: #eeeeee;
 * }
 *}
 */
public class FloatButton extends Button {

    Paint lightThemeBackgroundColor = Paint.valueOf("#ffffff");
    Paint lightThemeHoverBackgroundColor = Paint.valueOf("#eeeeee");
    Paint darkThemeBackgroundColor = Paint.valueOf("#ffffff");

    CornerRadii radii = new CornerRadii(7);
    Insets insets = Insets.EMPTY;

    Transition hoverFade = new Transition() {
        {
            setCycleDuration(Duration.millis(190));
            setInterpolator(Interpolator.EASE_BOTH);
        }

        @Override
        protected void interpolate(double frac) {
            Color color = ((Color) lightThemeBackgroundColor).interpolate(
                    (Color) lightThemeHoverBackgroundColor,
                    frac
            );
            setBackground(new Background(new BackgroundFill(color, radii, insets)));
        }
    };

    public FloatButton(String text, String svgPath) {
        this();
        setGraphic(SVGLibrary.getSVG(svgPath));
        setText(text);
    }

    public FloatButton(String text) {
        this();
        setText(text);
    }

    public FloatButton() {
        setBackground(new Background(new BackgroundFill(
                lightThemeBackgroundColor,
                radii,
                insets
        )));
        setFont(FontLibrary.getJETBRAINS_MONO_PARAGRAPH_FONT_16());
        setGraphicTextGap(10);
        hoverProperty().addListener((obs, was, is) -> {
            hoverFade.setRate(is ? 1 : -1);
            hoverFade.play();
        });
    }
}
