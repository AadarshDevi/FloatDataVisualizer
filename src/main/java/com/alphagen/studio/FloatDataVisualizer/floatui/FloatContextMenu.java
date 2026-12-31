package com.alphagen.studio.FloatDataVisualizer.floatui;

import com.alphagen.studio.FloatDataVisualizer.intel.Theme;
import javafx.geometry.Insets;
import javafx.scene.Node;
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


    private final Color lightThemeContextMenuBackgroundColor = Color.valueOf("#ffffff");
    private final Color lightThemeContextMenuBorderColor = Color.valueOf("#f4f6fa");

    private final Color darkThemeContextMenuBackgroundColor = Color.valueOf("#151b2d");
    private final Color darkThemeContextMenuBorderColor = Color.valueOf("#202943");

    // menu item
    private final Color lightThemeMenuItemBackgroundColor = Color.valueOf("#ffffff");
    private final Color lightThemeMenuItemHoverBackgroundColor = Color.valueOf("#028fffff");
    private final Color lightThemeTextColor = Color.valueOf("#000000");

    private final Color darkThemeMenuItemBackgroundColor = Color.valueOf("#151b2d");
    private final Color darkThemeMenuItemHoverBackgroundColor = Color.valueOf("#028fffff");
    private final Color darkThemeTextColor = Color.valueOf("#ffffff");
    // context menu
    private final CornerRadii contextMenuBorderRadii = new CornerRadii(5);
    private final CornerRadii contextMenuBackgroundRadii = new CornerRadii(8);
    private final CornerRadii menuItemBackgroundRadii = new CornerRadii(5);
    // others
    Insets insets = Insets.EMPTY;
    BorderWidths contextMenuBorderWidth = new BorderWidths(2);
    BorderStrokeStyle contextMenuBorderStrokeStyle = BorderStrokeStyle.SOLID;
    // current background
    private Color currMenuItemBackground;
    private Color currMenuItemHoverBackground;
    private Color currContextMenuBackground;
    private Color currContextMenuBorder;
    private Color currTextColor;

    private Theme theme;

    public FloatContextMenu() {

        // set current colors
        currMenuItemBackground = lightThemeMenuItemBackgroundColor;
        currMenuItemHoverBackground = lightThemeMenuItemHoverBackgroundColor;
        currContextMenuBackground = lightThemeContextMenuBackgroundColor;
        currContextMenuBorder = lightThemeContextMenuBorderColor;
        currTextColor = lightThemeTextColor;


        // used to change how menu items and context menu when they are displayed
        addEventHandler(WindowEvent.WINDOW_SHOWN, event -> {

            // context menu
            Region contextMenu = (Region) getSkin().getNode();

            if (contextMenu.getScene() != null) {
                contextMenu.getScene().setFill(Color.TRANSPARENT);
            }
            // remove the background of the context menu scene

            // context menu background
            contextMenu.setBackground(new Background(new BackgroundFill(
                    currentBackgroundColor,
                    radii,
                    insets
            )));

            // context menu border
            contextMenu.setBorder(new Border(new BorderStroke(
                    currentBorderColor,
                    borderStroke,
                    borderRadius,
                    borderWidth
            )));

            // getting each menu item from the context menu
            for (Node contextMenuNode : contextMenu.lookupAll(".menu-item")) {

                // get menu item
                Region menuItem = (Region) contextMenuNode;

                // menu item background
                menuItem.setBackground(new Background(new BackgroundFill(
                        currentBackgroundColor,
                        radii,
                        insets
                )));

                // change the way the menu item is displayed
                if (menuItem.lookup(".label") instanceof Label label) {

                    // check if a menu item doesnt have the style applied already
                    if (label.getProperties().putIfAbsent("floatLabelApplied", true) == null) {

                        // get label text
                        String text = label.getText();

                        FloatLabel floatLabel = new FloatLabel(text);
                        floatLabel.setFont(FontLibrary.getJETBRAINS_MONO_PARAGRAPH_FONT_12());
                        floatLabel.setWrapText(false);
                        floatLabel.setMinWidth(Region.USE_PREF_SIZE);
                        floatLabel.setBackground(Background.EMPTY);
                        // menu item hover color

                        label.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
                        label.setGraphic(floatLabel);
                        label.setBackground(Background.EMPTY);
                        label.setPadding(new Insets(0, 4, 0, 4));
                        // set the graphic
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
