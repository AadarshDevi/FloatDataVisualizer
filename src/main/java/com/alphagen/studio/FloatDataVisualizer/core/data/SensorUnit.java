package com.alphagen.studio.FloatDataVisualizer.core.data;

import com.alphagen.studio.FloatDataVisualizer.buoyui.backend.data.MeasurementConfig;

import java.io.Serializable;

/**
 * The name of the data being measured. Used for the frontend
 * <p>
 * Ex: time (s), depth (m)
 *
 * @param name name of the data recorded
 * @param unit units of the data recorded
 */
public record SensorUnit(String name, String unit) implements Serializable {
    public static SensorUnit toSensorUnit(MeasurementConfig config) {
        return new SensorUnit(config.name(), config.unit());
    }

    public MeasurementConfig toMeasurementConfig() {
        return new MeasurementConfig(name, unit);
    }

    @Override
    public String toString() {
        return name + " (" + unit + ")";
    }
}
