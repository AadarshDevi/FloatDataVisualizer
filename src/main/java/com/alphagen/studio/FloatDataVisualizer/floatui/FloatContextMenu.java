package com.alphagen.studio.FloatDataVisualizer.floatui;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;
import javafx.stage.WindowEvent;

public class FloatContextMenu extends ContextMenu {

    private static final Background BOX = new Background(new BackgroundFill(
            Color.WHITE, new CornerRadii(7), Insets.EMPTY));
    private static final Background NORMAL = new Background(new BackgroundFill(
            Color.WHITE, new CornerRadii(5), Insets.EMPTY));
    private static final Background HOVER = new Background(new BackgroundFill(
            Color.web("#eeeeee"), new CornerRadii(5), Insets.EMPTY));

    public FloatContextMenu() {
        addEventHandler(WindowEvent.WINDOW_SHOWN, event -> {
            Node content = getSkin().getNode();
            ((Region) content).setBackground(BOX);

            for (Node node : content.lookupAll(".menu-item")) {
                Region menuItem = (Region) node;
                menuItem.setBackground(NORMAL);

                if (menuItem.lookup(".label") instanceof Label label) {
                    label.setTextFill(Color.BLACK);
                }

                if (menuItem.getProperties().putIfAbsent("styled", true) == null) {
                    menuItem.hoverProperty().addListener((obs, was, is) -> {
                        menuItem.setBackground(is ? HOVER : NORMAL);
                    });
                }
            }
        });
    }
}
