package com.alphagen.studio.FloatDataVisualizer.intel;

public class IntelAPI {
    private static IntelAPI instance;

    public static IntelAPI getInstance() {
        return instance = (instance == null) ? new IntelAPI() : instance;
    }
}
