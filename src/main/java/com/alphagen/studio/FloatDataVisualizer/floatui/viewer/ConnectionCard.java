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
import lombok.Getter;

public class ConnectionCard extends Button {
    @Getter
    private final ConnectionConfig config;

    public ConnectionCard(ConnectionConfig connection) {
        super();
        this.config = connection;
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
        FloatLabel infoCard1 = new FloatLabel("Port: " + connection.port());
        FloatLabel infoCard2 = new FloatLabel("Baud Rate: " + connection.port());

        name.setHoverable(false);
        infoCard1.setHoverable(false);
        infoCard2.setHoverable(false);

        pane.getChildren().addAll(name, infoCard1, infoCard2);
        setGraphic(pane);
    }

    public void changeTheme(Theme theme) {

    }
}
