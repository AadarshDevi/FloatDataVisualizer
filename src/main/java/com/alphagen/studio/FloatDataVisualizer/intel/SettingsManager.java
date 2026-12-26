package com.alphagen.studio.FloatDataVisualizer.intel;

import lombok.Getter;
import lombok.Setter;

/**
 * Data class for writing and reading settings file
 */
public class SettingsManager extends FileManager {
    @Getter
    @Setter
    AppSettings settingsFile;

    public void writeSettings() {

    }

    public void readSettings() {
        
    }

    public record AppSettings(
            Theme theme,
            boolean autoscrollTerminal,
            boolean autoscrollTable
    ) {
    }
}
