package com.alphagen.studio.FloatDataVisualizer.floatui.viewer;

import com.alphagen.studio.FloatDataVisualizer.data.ConnectionConfig;
import com.alphagen.studio.FloatDataVisualizer.floatui.control.FloatLabel;
import com.alphagen.studio.FloatDataVisualizer.intel.Theme;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Paint;

public class ConnectionTile extends Button {
    public ConnectionTile(ConnectionConfig connection) {
        super();
        setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
        setPrefSize(540, 110);
        setBackground(null);

        VBox pane = new VBox();
        pane.setBackground(new Background(new BackgroundFill(
                Paint.valueOf("#"),
                new CornerRadii(5),
                Insets.EMPTY
        )));
        pane.setPadding(new Insets(7));

        FloatLabel name = new FloatLabel(connection.name());
        FloatLabel port = new FloatLabel("Port: " + connection.port());
        FloatLabel baudRate = new FloatLabel("Baud Rate: " + connection.port());

        name.setHoverable(false);
        port.setHoverable(false);

        pane.getChildren().addAll(name, port, baudRate);

        setGraphic(pane);
    }

    public void changeTheme(Theme theme) {

    }
}
