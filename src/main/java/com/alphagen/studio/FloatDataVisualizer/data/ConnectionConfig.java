package com.alphagen.studio.FloatDataVisualizer.data;

import com.alphagen.studio.FloatDataVisualizer.intel.IntelSystem;
import com.alphagen.studio.FloatDataVisualizer.intel.Version;
import lombok.Builder;
import lombok.Singular;

import java.io.Serializable;
import java.util.List;

/**
 *
 * A configuration file for a connection with a data receiver.
 * <p>
 * {@link SensorUnit} Sensor measurement's unit and name.
 * <p>
 * {@link TeamInfo} Team num and name are placed here. Start and end flags go directly in to {@link ConnectionConfig}
 *
 * @param name      name of the connection
 * @param os        operating system the connection was created on
 * @param version   version of the connection config format
 * @param type      type of communication with the data receiver
 * @param port      port of the connection
 * @param baudRate  baud rate of the connection
 * @param startFlag flag used to tell the app to start reading data
 * @param endFlag   flag used to tell the app to stop reading data
 * @param teamInfo  name and number of the team
 * @param sensors   the data being measured
 * @param packetNum the string that is used to remove the packet stuff to get the packet number
 * @param graphs    list of int[2] that will have indices of the data that will be used by the graph page
 * @param commands  list of commands that would be sent to data receiver
 * @see TeamInfo
 * @see SensorUnit
 */
@Builder
public record ConnectionConfig(
        String name,
        IntelSystem.OperatingSystem os,
        Version version,
        ConnectionType type,
        String port,
        int baudRate,
        String startFlag,
        String endFlag,
        TeamInfo teamInfo,
        @Singular List<SensorUnit> sensors,
        String packetNum,
        @Singular List<String> commands,
        @Singular List<int[]> graphs
) implements Serializable {
}
