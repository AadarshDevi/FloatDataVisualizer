package com.alphagen.studio.FloatDataVisualizer.floatui.pane;

import com.alphagen.studio.FloatDataVisualizer.floatui.theme.Themeable;
import com.alphagen.studio.FloatDataVisualizer.intel.Theme;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.NodeOrientation;
import javafx.geometry.Orientation;
import javafx.scene.control.ScrollBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.util.Set;
import java.util.stream.Collectors;

public class FloatScrollPane extends ScrollPane implements Themeable {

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

        Rectangle scrollPaneClip = new Rectangle();
        scrollPaneClip.widthProperty().bind(widthProperty());
        scrollPaneClip.heightProperty().bind(heightProperty());
        scrollPaneClip.setArcHeight(20);
        scrollPaneClip.setArcWidth(20);
        setClip(scrollPaneClip);

        Platform.runLater(() -> {
            styleRegion(this, ".viewport", currBackground, radii);
            styleCorner(currBackground, new CornerRadii(0), Insets.EMPTY);
            Set<Region> scrollBars = getRegions(".scroll-bar");
            if (scrollBars == null) return;
            for (Region region : scrollBars) {
                ScrollBar scrollBar = (ScrollBar) region;
                styleThumb(scrollBar, thumbBackgroundColor, thumbRadii, 3);
                styleRegion(region, ".increment-arrow", thumbBackgroundColor, new CornerRadii(0));
                styleRegion(region, ".decrement-arrow", thumbBackgroundColor, new CornerRadii(0));
                styleRegion(region, ".track", currBackground, new CornerRadii(0));
                styleRegion(region, ".track-background", currBackground, new CornerRadii(0));
                styleRegion(region, ".increment-button", currBackground, new CornerRadii(0));
                styleRegion(region, ".decrement-button", currBackground, new CornerRadii(0));
            }
        });
    }

    private Set<Region> getRegions(String regionName) {
        return lookupAll(regionName).stream().map(node -> (Region) node).collect(Collectors.toSet());
    }

    private Region getRegion(String regionName) {
        return (Region) lookup(regionName);
    }

    public void styleArrowButton(ScrollBar scrollBar, Color background, int radiiSize, int insetsSize) {
        if (scrollBar == null) return;

        int r = Math.max(0, radiiSize);
        Insets fillInsets = new Insets(Math.max(0, insetsSize));
        boolean isRtl = scrollBar.getEffectiveNodeOrientation() == NodeOrientation.RIGHT_TO_LEFT;
        Orientation axis = scrollBar.getOrientation();

        if (scrollBar.lookup(".decrement-button") instanceof Region decBtn) {
            CornerRadii decRadii;
            if (axis == Orientation.VERTICAL) {
                // Top button
                decRadii = new CornerRadii(r, r, 0, 0, false);
            } else if (isRtl) {
                // Right button in RTL
                decRadii = new CornerRadii(0, r, r, 0, false);
            } else {
                // Left button in LTR
                decRadii = new CornerRadii(r, 0, 0, r, false);
            }

            decBtn.setBackground(new Background(new BackgroundFill(background, decRadii, fillInsets)));
            decBtn.setBorder(Border.EMPTY);
            decBtn.setEffect(null);
        }

        if (scrollBar.lookup(".increment-button") instanceof Region incBtn) {
            CornerRadii incRadii;
            if (axis == Orientation.VERTICAL) {
                // Bottom button
                incRadii = new CornerRadii(0, 0, r, r, false);
            } else if (isRtl) {
                // Left button in RTL
                incRadii = new CornerRadii(r, 0, 0, r, false);
            } else {
                // Right button in LTR
                incRadii = new CornerRadii(0, r, r, 0, false);
            }

            incBtn.setBackground(new Background(new BackgroundFill(background, incRadii, fillInsets)));
            incBtn.setBorder(Border.EMPTY);
            incBtn.setEffect(null);
        }

        scrollBar.setBorder(Border.EMPTY);
        scrollBar.setEffect(null);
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

    private void styleThumb(ScrollBar scrollBar, Color background, CornerRadii radii, int insets) {
        if (scrollBar == null) return;
        if (!(scrollBar.lookup(".thumb") instanceof Region thumb)) return;

        Insets scrollBarThumbInsets = switch (scrollBar.getOrientation()) {
            case VERTICAL -> new Insets(0, insets, 0, insets);
            case HORIZONTAL -> new Insets(insets, 0, insets, 0);
        };

        thumb.setBackground(new Background(new BackgroundFill(
                background,
                radii,
                scrollBarThumbInsets
        )));

        scrollBar.setBorder(Border.EMPTY);
        scrollBar.setEffect(null);
    }

    private void styleCorner(Color background, CornerRadii radii, Insets insets) {
        Region corner = (Region) lookup(".corner");
        if (corner == null) return;

        corner.setBackground(new Background(new BackgroundFill(
                background, radii, insets
        )));
    }
}
