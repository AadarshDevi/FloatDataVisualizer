package com.alphagen.studio.FloatDataVisualizer.core.serial;

import com.alphagen.studio.FloatDataVisualizer.core.comm.PortListener;
import com.fazecast.jSerialComm.SerialPort;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class SerialPortListener extends PortListener {

    private final CopyOnWriteArrayList<String> serialPorts;

    public SerialPortListener() {
        serialPorts = new CopyOnWriteArrayList<>();
    }

    @Override
    public void run() {
        int lastCount = -1;
        while (!Thread.currentThread().isInterrupted()) {
            if (SerialPort.getCommPorts() == null) continue;
            int currentCount = SerialPort.getCommPorts().length;
            if ((currentCount != lastCount)) {
                lastCount = currentCount;
                logger.info("SerialPort List changed.");
                serialPorts.clear();
                serialPorts.addAll(Arrays.stream(SerialPort.getCommPorts())
                        .map(SerialPort::getSystemPortName)
                        .toList()
                );
            }

            try {
                // Don't spam the OS; check every 1-2 seconds
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    @Override
    public List<String> getPorts() {
        return serialPorts;
    }
}
