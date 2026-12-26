package com.alphagen.studio.FloatDataVisualizer.intel;

public class Settings {
    public record AppSettings(
            Theme theme,
            boolean autoscrollTerminal,
            boolean autoscrollTable
    ) {
    }
}
