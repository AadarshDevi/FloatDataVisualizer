package com.alphagen.studio.FloatDataVisualizer.floatui.aquasition.visualizer;


import com.alphagen.studio.FloatDataVisualizer.core.data.DataPacket;
import com.alphagen.studio.FloatDataVisualizer.core.data.SensorUnit;
import javafx.application.Platform;
import javafx.scene.Node;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Tab;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.BorderPane;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.function.BiConsumer;

public class GraphTab extends Tab {
    private static final Logger logger = LogManager.getLogger(GraphTab.class);
    private final StylizedScatterChart<Double, Double> scatterChart;
    //    @Setter
    private final BiConsumer<GraphTab, DataPacket> consumer;

    private final SensorUnit xUnit;
    private final SensorUnit yUnit;
    private int oldPacketNum = -1;
    private XYChart.Series<Double, Double> currentSeries;

    public GraphTab(SensorUnit xUnit, SensorUnit yUnit, BiConsumer<GraphTab, DataPacket> consumer) {
        this.consumer = consumer;
        this.xUnit = xUnit;
        this.yUnit = yUnit;

        String graphTitle = xUnit.name() + " x " + yUnit.name();
        setText(graphTitle);

        NumberAxis xAxis = new NumberAxis();
        xAxis.setLabel(xUnit.toString());

        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel(yUnit.toString());

        scatterChart = new StylizedScatterChart<Double, Double>(xAxis, yAxis);
        scatterChart.setTitle(graphTitle);

        BorderPane formatter = new BorderPane();
        formatter.setCenter(scatterChart);
        this.setContent(formatter);

        this.addNewSeries();
    }

    private void addNewSeries() {

        if (packetNum != oldPacketNum) {
            currentSeries = new XYChart.Series<>();
            currentSeries.setName("Profile " + packetNum);
            scatterChart.getData().add(currentSeries);
            oldPacketNum = packetNum;
        }

    public void addData(double xVal, double yVal) {
        XYChart.Data<Double, Double> datapoint = new XYChart.Data<>(xVal, yVal);

        Platform.runLater(() -> {
            Node datapointUI = datapoint.getNode();
            if (datapointUI != null) {
                Tooltip.install(datapointUI, new Tooltip(xVal + ", " + yVal));
            }
        });
        currentSeries.getData().add(datapoint);
    }

    public void resetGraph() {
        scatterChart.getData().clear();
        oldPacketNum = -1;
    }
}
