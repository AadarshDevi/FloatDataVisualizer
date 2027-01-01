package com.alphagen.studio.FloatDataVisualizer.core.comm;


public interface CommunicationConnection extends Runnable {
    boolean isOpen();

    boolean isConnected();

    boolean isPortAvailable();
}
