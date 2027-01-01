package com.alphagen.studio.FloatDataVisualizer.core;

import com.alphagen.studio.FloatDataVisualizer.data.ConnectionType;
import lombok.Getter;

public class CommunicationChannel {

    @Getter
    private final String port;
    @Getter
    private final ConnectionType type;

    public CommunicationChannel(String port, ConnectionType type) {
        this.port = port;
        this.type = type;
    }
}
