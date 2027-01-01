package com.alphagen.studio.FloatDataVisualizer.core;

import com.alphagen.studio.FloatDataVisualizer.core.processor.CommunicationConnection;
import com.alphagen.studio.FloatDataVisualizer.data.ConnectionType;
import lombok.Getter;

public abstract class CommunicationChannel implements CommunicationConnection {

    protected final ConnectionConfig config;
    protected final Consumer<String> consumer;

    public CommunicationChannel(String port, ConnectionType type) {
        this.port = port;
        this.type = type;
    }
}
