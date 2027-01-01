package com.alphagen.studio.FloatDataVisualizer.core.comm;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.concurrent.CopyOnWriteArrayList;

public abstract class PortListener implements Runnable {
    protected final Logger logger = LogManager.getLogger(getClass());

    public abstract CopyOnWriteArrayList<String> getPorts();
}
