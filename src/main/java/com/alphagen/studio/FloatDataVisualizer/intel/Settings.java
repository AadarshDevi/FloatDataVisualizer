package com.alphagen.studio.FloatDataVisualizer.intel;

import lombok.Getter;
import lombok.Setter;
public class Settings {
    public record AppSettings(
            Theme theme,
            boolean autoscrollTerminal,
            boolean autoscrollTable
    ) {
    }
}
