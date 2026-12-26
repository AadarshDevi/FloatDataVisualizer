package com.alphagen.studio.FloatDataVisualizer.core;

public class CoreAPI {
    private static CoreAPI instance;

    public static CoreAPI getInstance() {
        if (instance == null) instance = new CoreAPI();
        return instance;
    }
}
