package com.alphagen.studio.FloatDataVisualizer.core;

import com.alphagen.studio.FloatDataVisualizer.core.processor.CommunicationConnection;
import com.alphagen.studio.FloatDataVisualizer.data.ConnectionConfig;

import java.util.function.Consumer;

public abstract class CommunicationChannel implements CommunicationConnection {

    protected final ConnectionConfig config;
    protected final Consumer<String> consumer;
    protected boolean isConnected;

    public CommunicationChannel(ConnectionConfig config, Consumer<String> consumer) {
        this.consumer = consumer;
        this.config = config;
        this.isConnected = false;
    }

    public synchronized boolean send(String cmd) {
        return false;
    }

    public synchronized boolean isConnected() {
        return false;
    }
}
