package com.alphagen.studio.FloatDataVisualizer.floatui;

import com.alphagen.studio.FloatDataVisualizer.floatui.pane.FloatBorderPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import lombok.Getter;
import lombok.Setter;

public class FloatWindow extends Stage {
    public FloatWindow(FloatScene scene, FloatBorderPane root, String name, double width, double height) {

        setScene(scene);
        root.setPrefSize(width, height);
        root.setMaxSize(width, height);
        root.setMinSize(width, height);

        movableStage(this, root);

        setTitle(name);
        setWidth(width);
        setHeight(height);
        initStyle(StageStyle.TRANSPARENT);
        setResizable(false);
    }

    public FloatWindow(FloatScene scene, FloatBorderPane root, String name) {
        this(scene, root, name, scene.getWidth(), scene.getHeight());
    }

    public void movableStage(Stage stage, Pane pane) {
        final DeltaDrag drag = new DeltaDrag();
        pane.setOnMousePressed(event -> {
            drag.setDeltaX(event.getSceneX());
            drag.setDeltaY(event.getSceneY());
        });

        pane.setOnMouseDragged(event -> {
            stage.setX(event.getScreenX() - drag.getDeltaX());
            stage.setY(event.getScreenY() - drag.getDeltaY());
        });
    }

    private static class DeltaDrag {

        @Getter
        @Setter
        private double deltaX;

        @Getter
        @Setter
        private double deltaY;

        public DeltaDrag() {
            this.deltaX = 0;
            this.deltaY = 0;
        }
    }
}
