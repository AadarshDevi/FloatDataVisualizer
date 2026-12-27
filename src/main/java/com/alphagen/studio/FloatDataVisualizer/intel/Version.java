package com.alphagen.studio.FloatDataVisualizer.intel;

import java.io.Serializable;

/**
 * A version of some object or project or anything that needs a version number
 *
 * @param major the major version, increased for braking (incompatible) changes
 * @param minor the minor version, increased for new but backwards-compatible changes
 * @param patch the patch version, increased for any backwards-compatibility bug fixes
 * @param build the identifier of the specific build, like the build number
 */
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
