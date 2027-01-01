package com.alphagen.studio.FloatDataVisualizer.floatui;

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

        FloatBorderPane borderPane = new FloatBorderPane();
        borderPane.changeCornerRadii(4);
        borderPane.setPadding(new Insets(7));

        FloatLabel name = new FloatLabel(connection.name());
        name.setHoverable(false);
        borderPane.setTop(name);

        setGraphic(borderPane);
    }

    public void changeTheme(Theme theme) {

    }
}
