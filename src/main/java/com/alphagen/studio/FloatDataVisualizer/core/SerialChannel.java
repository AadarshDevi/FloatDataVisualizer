package com.alphagen.studio.FloatDataVisualizer.core;

import com.alphagen.studio.FloatDataVisualizer.data.ConnectionType;

public class SerialChannel extends CommunicationChannel {
    public SerialChannel(String port, ConnectionType type) {
        super(port, type);
    }

    @Override
    public boolean isOpen() {
        return false; // fixme
    }

    @Override
    public boolean isConnected() {
        return false; // fixme
    }

    @Override
    public boolean isPortAvailable() {
        return false; // fixme
    }

    @Override
    public void run() {
        // fixme
    }

    @Override
    public boolean send() {
        return false; // fixme
    }
}
