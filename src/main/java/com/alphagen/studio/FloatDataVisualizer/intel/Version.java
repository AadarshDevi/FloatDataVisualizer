package com.alphagen.studio.FloatDataVisualizer.intel;

public record Version(int major, int minor, int patch, String build) {
import java.io.Serializable;

public record Version(int major, int minor, int patch, String build) implements Serializable {
    public static Version valueOf(String connectionVersion) {
        String[] split = connectionVersion.split(".");
        return new Version(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]), null);
    }

    public static Version valueOf(String connectionVersion, String regex) {
        String[] split = connectionVersion.split(regex);
        return new Version(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]), null);
    }

    @Override
    public String toString() {
        if (build == null || build.isBlank()) {
            return major + "." + minor + "." + patch;
        }
        return major + "." + minor + "." + patch + "-" + build;
    }
}
