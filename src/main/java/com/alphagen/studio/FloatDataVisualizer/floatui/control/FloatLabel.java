package com.alphagen.studio.FloatDataVisualizer.floatui.control;

import com.alphagen.studio.FloatDataVisualizer.floatui.loaders.FontLibrary;
import com.alphagen.studio.FloatDataVisualizer.floatui.theme.Themeable;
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
import lombok.Setter;

public class FloatLabel extends Label implements Themeable {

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
    @Setter
    protected boolean hoverable = false;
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
            if (!hoverable) return;
            hoverFade.setRate(is ? 1 : -1);
            hoverFade.play();
        });
    }

    public FloatLabel(String text) {
        this(text, null);
    }

    public void changeTheme(Theme theme) {
        this.theme = theme;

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

        if (!getBackground().getFills().isEmpty()) {
            Color targetColor = isHover() ? currHover : currBackground;
            setBackground(new Background(new BackgroundFill(
                    targetColor,
                    curRadii,
                    curInsets
            )));
        }

        setTextFill(currText);
        hoverFade.setRate(isHover() ? 1 : -1);
    }
}
