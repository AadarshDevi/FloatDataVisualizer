package com.alphagen.studio.FloatDataVisualizer.intel;

import lombok.Getter;

public class IntelSystem {
    @Getter
    private final OperatingSystem OPERATING_SYSTEM;

    public IntelSystem() {
        OPERATING_SYSTEM = detectPlatform();
    }

    public static OperatingSystem detectPlatform() {
        String osName = System.getProperty("os.name").toLowerCase();
        if (osName.contains("win")) return OperatingSystem.WINDOWS;
        else if (osName.contains("mac") || osName.contains("darwin")) return OperatingSystem.MACOS;
        else if (osName.contains("linux")) return OperatingSystem.LINUX;
        else return OperatingSystem.OTHER;
    }

    public enum OperatingSystem {
        WINDOWS, MACOS, LINUX, OTHER
    }
}
