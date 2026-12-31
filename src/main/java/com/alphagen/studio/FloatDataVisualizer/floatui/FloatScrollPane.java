package com.alphagen.studio.FloatDataVisualizer.floatui;

import com.alphagen.studio.FloatDataVisualizer.intel.Theme;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.control.ScrollBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;

import java.util.Set;
import java.util.stream.Collectors;

public class FloatScrollPane extends ScrollPane {

    // light theme
    private final Color lightThemeBackgroundColor = Color.valueOf("#ffffff");
    // dark theme
    private final Color darkThemeBackgroundColor = Color.valueOf("#202943");
    // other
    private final CornerRadii radii = new CornerRadii(10);
    private final Insets scrollInsets = Insets.EMPTY;
    private final Color thumbBackgroundColor = Color.valueOf("#028fffff");
    private final CornerRadii thumbRadii = new CornerRadii(20);
    // current theme
    private Color currBackground;

    public FloatScrollPane() {
        super();
        currBackground = lightThemeBackgroundColor;

        setBackground(new Background(new BackgroundFill(
                currBackground,
                radii,
                scrollInsets
        )));

        getStyleClass().clear();

        // viewport skin apply
        skinProperty().addListener((obs, oldSkin, newSkin) -> applyViewport());
        sceneProperty().addListener((obs, oldScene, newScene) -> {
            if (newScene != null) applyViewport();
        });
    }

    public void changeTheme(Theme theme) {
        switch (theme) {
            case LIGHT -> {
                currBackground = lightThemeBackgroundColor;
            }
            case DARK -> {
                currBackground = darkThemeBackgroundColor;
            }
        }

        setBackground(new Background(new BackgroundFill(
                currBackground,
                radii,
                scrollInsets
        )));
        applyViewport();
    }

    private void applyViewport() {

        Platform.runLater(() -> {
            styleRegion(this, ".viewport", currBackground, radii);
            styleRegion(this, ".corner", currBackground, new CornerRadii(0));
            Set<Region> scrollBars = getRegions(".scroll-bar");
            if (scrollBars == null) return;
            for (Region scrollBar : scrollBars) {
                styleThumb(scrollBar, ".thumb", thumbRadii, 3, thumbBackgroundColor);
                styleRegion(scrollBar, ".increment-arrow", thumbBackgroundColor, new CornerRadii(0));
                styleRegion(scrollBar, ".decrement-arrow", thumbBackgroundColor, new CornerRadii(0));
                styleRegion(scrollBar, ".track", currBackground, new CornerRadii(0));
//                styleRegion(scrollBar, ".corner", currBackground, new CornerRadii(0));
                styleRegion(scrollBar, ".track-background", currBackground, new CornerRadii(0));
                styleRegion(scrollBar, ".increment-button", currBackground, new CornerRadii(0));
                styleRegion(scrollBar, ".decrement-button", currBackground, new CornerRadii(0));
            }
        });
    }

    private Set<Region> getRegions(String regionName) {
        return lookupAll(regionName).stream().map(node -> (Region) node).collect(Collectors.toSet());
    }

    private Region getRegion(String regionName) {
        return (Region) lookup(regionName);
    }

    private void styleRegion(Region lookupRegion, String lookup, Color background, CornerRadii radii) {
        styleRegion(lookupRegion, lookup, background, radii, 0);
    }

    private void styleRegion(Region lookupRegion, String lookup, Color background, CornerRadii radii, int insets) {
        Region region = (Region) lookupRegion.lookup(lookup);
        if (region == null) return;

        region.setBackground(new Background(new BackgroundFill(
                background,
                radii,
                insets == 0 ? Insets.EMPTY : new Insets(insets)
        )));
        region.setEffect(null);
        region.setBorder(null);


    }

    private void styleThumb(Region lookupRegion, String lookup, CornerRadii radii, int insets, Color background) {
        if (!(lookupRegion instanceof ScrollBar scrollBar)) return;
        if (!(lookupRegion.lookup(lookup) instanceof Region thumb)) return;

        Insets scrollBarThumbInsets = switch (scrollBar.getOrientation()) {
            case VERTICAL -> new Insets(0, insets, 0, insets);
            case HORIZONTAL -> new Insets(insets, 0, insets, 0);
        };

        thumb.setBackground(new Background(new BackgroundFill(
                background,
                radii,
                scrollBarThumbInsets
        )));
    }

    private void styleArrow(Color background, CornerRadii radii, Insets insets) {
        Set<ScrollBar> scrollBars = lookupAll(".scroll-bar");
    }

    private void styleCorner(Color background, CornerRadii radii, Insets insets) {
        Region corner = (Region) lookup(".corner");
        if (corner == null) return;

        corner.setBackground(new Background(new BackgroundFill(
                background, radii, insets
        )));
    }
}
