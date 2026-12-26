package com.alphagen.studio.FloatDataVisualizer.intel;

import com.alphagen.studio.FloatDataVisualizer.comms.ProcessCode;
import com.alphagen.studio.FloatDataVisualizer.comms.Response;
import com.alphagen.studio.FloatDataVisualizer.core.data.ConnectionConfig;

public class ConnectionConfigManager extends FileManager {
    public static final String FLOAT_CONNECTION_FILE_EXTENSION = ".float.connection";

    public Response createConnection(String connectionName, ConnectionConfig connectionConfig) {
        return Response.builder().build(); // fixme: set output
    }

    public Response checkConnectionName(String connectionName) {
        if (connectionName.isBlank()) {
//            error_label_connection_name.setText(ExceptionMessage.CONNECTION_NAME_EMPTY);
//            connectionName.getStyleClass().add(DynamicCSS.ERROR);
            return Response.builder().message("Connection name cannot be empty.").processCode(ProcessCode.INVALID_CONNECTION_NAME).build();
        }

        for (char c : connectionName.toCharArray()) {
            if (!Character.isLetterOrDigit(c) && c != '-' && c != '_' && c != ' ') {
//                error_label_connection_name.setText(ExceptionMessage.CONNECTION_NAME_INVALID_CHARACTERS);
//                connectionName.getStyleClass().add(DynamicCSS.ERROR);
                return Response.builder().message("Connection name has invalid symbols.").processCode(ProcessCode.INVALID_CONNECTION_NAME).build();
            }
        }
        return Response.builder().processCode(ProcessCode.SUCCESS).build();
    }
}
