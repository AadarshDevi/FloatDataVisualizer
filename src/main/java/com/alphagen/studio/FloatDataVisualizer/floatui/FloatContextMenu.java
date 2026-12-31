package com.alphagen.studio.FloatDataVisualizer.floatui;

import com.alphagen.studio.FloatDataVisualizer.floatui.loaders.FontLibrary;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.WindowEvent;

/**
 * Custom ContextMenu styled with Java
 *
 *
 *
 */
public class FloatContextMenu extends ContextMenu {

    public final Color lightThemeBorderColor = Color.valueOf("#f4f6fa");
    public final BorderStrokeStyle borderStroke = BorderStrokeStyle.SOLID;
    public final BorderWidths borderWidth = new BorderWidths(2.0);
    public final CornerRadii borderRadius = new CornerRadii(15);
    public final Color lightThemeBackgroundColor = Color.valueOf("#ffffff");
    public final Color darkThemeBackgroundColor = Color.valueOf("#151b2d");
    public final Color darkThemeBorderColor = Color.valueOf("#202943");
    public final Color lightThemeHoverBackgroundColor = Color.valueOf("#eeeeee");
    public Color currentBackgroundColor;
    public Color currentHoverBackgroundColor;
    public Color currentBorderColor;
    CornerRadii radii = new CornerRadii(7);
    Insets insets = Insets.EMPTY;

    public FloatContextMenu() {

        currentBackgroundColor = lightThemeBackgroundColor;
        currentBorderColor = lightThemeBorderColor;
        currentHoverBackgroundColor = lightThemeHoverBackgroundColor;


        addEventHandler(WindowEvent.WINDOW_SHOWN, event -> {
            Region contextMenu = (Region) getSkin().getNode();

            if (contextMenu.getScene() != null) {
                contextMenu.getScene().setFill(Color.TRANSPARENT);
            }

            contextMenu.setBackground(new Background(new BackgroundFill(
                    currentBackgroundColor,
                    radii,
                    insets
            )));
            contextMenu.setBorder(new Border(new BorderStroke(
                    currentBorderColor,
                    borderStroke,
                    borderRadius,
                    borderWidth
            )));

            for (Node contextMenuNode : contextMenu.lookupAll(".menu-item")) {
                Region menuItem = (Region) contextMenuNode;
                menuItem.setBackground(new Background(new BackgroundFill(
                        currentBackgroundColor,
                        radii,
                        insets
                )));

                if (menuItem.lookup(".label") instanceof Label label) {
                    if (label.getProperties().putIfAbsent("floatLabelApplied", true) == null) {
                        String text = label.getText();

                        FloatLabel floatLabel = new FloatLabel(text);
                        floatLabel.setFont(FontLibrary.getJETBRAINS_MONO_PARAGRAPH_FONT_12());
                        floatLabel.setWrapText(false);
                        floatLabel.setMinWidth(Region.USE_PREF_SIZE);
                        floatLabel.setBackground(Background.EMPTY);

                        label.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
                        label.setGraphic(floatLabel);
                        label.setBackground(Background.EMPTY);
                        label.setPadding(new Insets(0, 4, 0, 4));
                    }
                }

                if (menuItem.getProperties().putIfAbsent("styled", true) == null) {
                    menuItem.hoverProperty().addListener((obs, was, is) -> {
                        menuItem.setBackground(is ? new Background(new BackgroundFill(
                                lightThemeHoverBackgroundColor,
                                radii,
                                insets
                        )) : new Background(new BackgroundFill(
                                currentBackgroundColor,
                                radii,
                                insets
                        )));
                    });
                }
            }
        });
    }

    public void changeTheme(Theme theme) {
        this.theme = theme;
        switch (theme) {
            case LIGHT -> {
                currContextMenuBackground = lightThemeContextMenuBackgroundColor;
                currContextMenuBorder = lightThemeContextMenuBorderColor;
                currMenuItemBackground = lightThemeMenuItemBackgroundColor;
                currMenuItemHoverBackground = lightThemeMenuItemHoverBackgroundColor;
                currTextColor = lightThemeTextColor;
            }
            case DARK -> {
                currContextMenuBackground = darkThemeContextMenuBackgroundColor;
                currContextMenuBorder = darkThemeContextMenuBorderColor;
                currMenuItemBackground = darkThemeMenuItemBackgroundColor;
                currMenuItemHoverBackground = darkThemeMenuItemHoverBackgroundColor;
                currTextColor = darkThemeTextColor;
            }
        }
    }
}
