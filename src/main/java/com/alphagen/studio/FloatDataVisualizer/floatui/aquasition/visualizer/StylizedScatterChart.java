package com.alphagen.studio.FloatDataVisualizer.floatui.aquasition.visualizer;


import javafx.geometry.Insets;
import javafx.scene.chart.Axis;
import javafx.scene.chart.ScatterChart;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Paint;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class StylizedScatterChart<D1 extends Double, D2 extends Double> extends ScatterChart {
    private static final Logger logger = LogManager.getLogger(StylizedScatterChart.class);

    public StylizedScatterChart(Axis axis, Axis axis2) {
        super(axis, axis2);

        setBackground(new Background(new BackgroundFill(
                Paint.valueOf("#151b2d"),
                CornerRadii.EMPTY,
                new Insets(5))
        ));

    }
}
