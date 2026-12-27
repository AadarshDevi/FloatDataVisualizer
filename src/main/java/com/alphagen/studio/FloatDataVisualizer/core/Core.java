package com.alphagen.studio.FloatDataVisualizer.core;

public class Core {
    private static Core instance;

    public static Core getInstance() {
        if (instance == null) instance = new Core();
        return instance;
    }
}
