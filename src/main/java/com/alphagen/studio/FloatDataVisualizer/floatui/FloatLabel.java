package com.alphagen.studio.FloatDataVisualizer.floatui;

import com.alphagen.studio.FloatDataVisualizer.floatui.loaders.FontLibrary;
import com.alphagen.studio.FloatDataVisualizer.intel.Theme;
import javafx.animation.Interpolator;
import javafx.animation.Transition;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.util.Duration;

public class FloatLabel extends Label {

    Color lightThemeBackgroundColor = Color.valueOf("#ffffff");
    Color lightThemeHoverBackgroundColor = Color.valueOf("#eeeeee");
    Color darkThemeBackgroundColor = Color.valueOf("#151b2d");
    Color darkThemeHoverBackgroundColor = Color.valueOf("#212e54");
    Color currBackground = null;
    Color currHover = null;
    Color currText = null;
    Color lightThemeTextColor = Color.valueOf("#000000");
    Color darkThemeTextColor = Color.valueOf("#ececec");
    CornerRadii radii = new CornerRadii(7);
    Insets insets = Insets.EMPTY;
    Transition hoverFade = new Transition() {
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

    public FloatLabel(String text, Node graphic) {
        super(text);
        setGraphic(graphic);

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

    public FloatLabel(String text) {
        this(text, null);
    }

    public void changeTheme(Theme theme) {
        this.theme = theme;
        BackgroundFill fill = getBackground().getFills().getFirst();
        CornerRadii curRadii = fill.getRadii();
        Insets curInsets = fill.getInsets();

        BackgroundFill fill;
        Insets curInsets = null;
        CornerRadii curRadii = null;

        if (!getBackground().getFills().isEmpty()) {
            fill = getBackground().getFills().getFirst();
            curRadii = fill.getRadii();
            curInsets = fill.getInsets();
        }

        switch (theme) {
            case DARK -> {
                currBackground = darkThemeBackgroundColor;
                currHover = darkThemeHoverBackgroundColor;
                currText = darkThemeTextColor;
            }
            case LIGHT -> {
                currBackground = lightThemeBackgroundColor;
                currHover = lightThemeHoverBackgroundColor;
                currText = lightThemeTextColor;
            }
        }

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
