package com.alphagen.studio.FloatDataVisualizer.floatui.control;

import com.alphagen.studio.FloatDataVisualizer.floatui.loaders.FontLibrary;
import com.alphagen.studio.FloatDataVisualizer.floatui.loaders.SVGLibrary;
import com.alphagen.studio.FloatDataVisualizer.floatui.theme.Themeable;
import com.alphagen.studio.FloatDataVisualizer.intel.Theme;
import javafx.animation.Interpolator;
import javafx.animation.Transition;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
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
public class FloatButton extends Button implements Themeable {

    protected Color lightThemeBackgroundColor = Color.valueOf("#ffffff");
    protected Color lightThemeHoverBackgroundColor = Color.valueOf("#eeeeee");
    protected Color darkThemeBackgroundColor = Color.valueOf("#151b2d");
    protected Color darkThemeHoverBackgroundColor = Color.valueOf("#212e54");

    protected Color currBackground = null;
    protected Color currHover = null;
    protected Color currText = null;

    protected Color lightThemeTextColor = Color.valueOf("#000000");
    protected Color darkThemeTextColor = Color.valueOf("#ececec");

    protected CornerRadii radii = new CornerRadii(7);
    protected Insets insets = Insets.EMPTY;

    protected Transition hoverFade = new Transition() {
        {
            setCycleDuration(Duration.millis(190));
            setInterpolator(Interpolator.EASE_BOTH);
        }

        @Override
        protected void interpolate(double frac) {
            Color color = currBackground.interpolate(currHover, frac);
            setBackground(new Background(new BackgroundFill(color, radii, insets)));
        }
    };
    private Theme theme;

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
        theme = Theme.LIGHT;
        currHover = lightThemeHoverBackgroundColor;
        currBackground = lightThemeBackgroundColor;
        currText = lightThemeTextColor;

        setBackground(new Background(new BackgroundFill(
                currBackground,
                radii,
                insets
        )));
        setTextFill(currText);
        setFont(FontLibrary.getJETBRAINS_MONO_PARAGRAPH_FONT_16());
        setGraphicTextGap(10);
        hoverProperty().addListener((obs, was, is) -> {
            hoverFade.setRate(is ? 1 : -1);
            hoverFade.play();
        });
    }

    public void changeTheme(Theme theme) {
        this.theme = theme;
        BackgroundFill fill = getBackground().getFills().getFirst();
        CornerRadii curRadii = fill.getRadii();
        Insets curInsets = fill.getInsets();

        currBackground = switch (theme) {
            case LIGHT -> lightThemeBackgroundColor;
            case DARK -> darkThemeBackgroundColor;
        };

        currHover = switch (theme) {
            case LIGHT -> lightThemeHoverBackgroundColor;
            case DARK -> darkThemeHoverBackgroundColor;
        };

        currText = switch (theme) {
            case LIGHT -> lightThemeTextColor;
            case DARK -> darkThemeTextColor;
        };

        Color targetColor = isHover() ? currHover : currBackground;
        setBackground(new Background(new BackgroundFill(
                targetColor,
                curRadii,
                curInsets
        )));

        setTextFill(currText);
        hoverFade.setRate(isHover() ? 1 : -1);
    }
}
