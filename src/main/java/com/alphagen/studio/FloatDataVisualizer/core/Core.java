package com.alphagen.studio.FloatDataVisualizer.core;

import com.alphagen.studio.FloatDataVisualizer.core.comm.PortListener;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

public class Core {
    private static Core instance;
    @Getter
    @Setter
    private PortListener portListener;

    public static Core getInstance() {
        if (instance == null) instance = new Core();
        return instance;
    }

    public void start() {
    }

    public void stop() {
    }

    public ArrayList<String> getPorts() {
        return new ArrayList<>(portListener.getPorts());
    }
}
