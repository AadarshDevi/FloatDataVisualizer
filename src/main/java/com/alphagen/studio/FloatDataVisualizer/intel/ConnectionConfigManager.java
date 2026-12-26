package com.alphagen.studio.FloatDataVisualizer.intel;

import com.alphagen.studio.FloatDataVisualizer.comms.Response;
import com.alphagen.studio.FloatDataVisualizer.core.data.ConnectionConfig;

public class ConnectionConfigManager extends FileManager {
    public static final String FLOAT_CONNECTION_FILE_EXTENSION = ".float.connection";

    public Response createConnection(String connectionName, ConnectionConfig connectionConfig) {
        return Response.builder().build(); // fixme: set output
    }
}
