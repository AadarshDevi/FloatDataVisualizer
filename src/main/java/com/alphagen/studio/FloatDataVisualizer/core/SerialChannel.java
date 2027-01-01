package com.alphagen.studio.FloatDataVisualizer.core;

import com.alphagen.studio.FloatDataVisualizer.data.ConnectionType;

public class SerialChannel extends CommunicationChannel {
    public SerialChannel(String port, ConnectionType type) {
        super(port, type);
    }
}
