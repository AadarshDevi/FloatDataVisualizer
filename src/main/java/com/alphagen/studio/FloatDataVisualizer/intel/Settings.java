package com.alphagen.studio.FloatDataVisualizer.intel;

import lombok.Getter;
import lombok.Setter;

/**
 * Data class for writing and reading settings file
 */
public class Settings {
    @Getter
    @Setter
    AppSettings settingsFile;
    public record AppSettings(
            Theme theme,
            boolean autoscrollTerminal,
            boolean autoscrollTable
    ) {
    }
}
