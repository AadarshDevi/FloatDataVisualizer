package com.alphagen.studio.FloatDataVisualizer.intel;

import com.alphagen.studio.FloatDataVisualizer.buoyui.backend.data.ConnectionConfig;
import com.alphagen.studio.FloatDataVisualizer.buoyui.backend.data.ConnectionType;
import com.alphagen.studio.FloatDataVisualizer.buoyui.backend.data.FloatConfig;
import com.alphagen.studio.FloatDataVisualizer.buoyui.backend.data.MeasurementConfig;
import com.alphagen.studio.FloatDataVisualizer.comms.ProcessCode;
import com.alphagen.studio.FloatDataVisualizer.comms.Response;
import com.fazecast.jSerialComm.SerialPort;
import lombok.Getter;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Properties;

public class ConnectionConfigManager extends FileManager {

    @Getter
    public final String FLOAT_CONNECTION_FILE_EXTENSION = ".float.connection";
    private Path connectionsFolderPath;

    public void setConnectionFolderPath(Path connectionsFolderPath) {
        this.connectionsFolderPath = connectionsFolderPath;
    }

    public Response createConnection(String connectionName, ConnectionConfig connectionConfig) {
        return Response.builder().build(); // fixme: set output
    }

    public Response checkConnectionName(String connectionName, Path dataPath) {
        if (connectionName.isBlank()) {
            return Response.builder().message("Connection name cannot be empty.").processCode(ProcessCode.INVALID_CONNECTION_NAME).build();
        }

        for (char c : connectionName.toCharArray()) {
            if (!Character.isLetterOrDigit(c) && c != '-' && c != '_' && c != ' ') {
                return Response.builder().message("Connection name has invalid symbols.").processCode(ProcessCode.INVALID_CONNECTION_NAME).build();
            }
        }

        if (fileExists(dataPath.resolve(connectionName + FLOAT_CONNECTION_FILE_EXTENSION))) {
            return Response.builder().message("A connection with this name already exist.").processCode(ProcessCode.INVALID_CONNECTION_NAME).build();
        }

        return Response.builder().processCode(ProcessCode.SUCCESS).build();
    }

    public Response deleteAll() {
        return deleteAllFiles(connectionsFolderPath, FLOAT_CONNECTION_FILE_EXTENSION);
    }

    // todo: get all connections
    public ArrayList<ConnectionConfig> getConnections() {

        Response readConnectionsResponse = readFiles(connectionsFolderPath, FLOAT_CONNECTION_FILE_EXTENSION);

        if (readConnectionsResponse.processCode() != ProcessCode.SUCCESS) {
            return null;
        }

        @SuppressWarnings("unchecked")
        ArrayList<Path> paths = (ArrayList<Path>) readConnectionsResponse.attachment();

        if (paths.isEmpty()) {
            return null;
        }

        ArrayList<ConnectionConfig> connectionConfigs = new ArrayList<>();

        for (Path path : paths) {
            try (InputStream inputStream = Files.newInputStream(path)) {
                Properties properties = new Properties();
                properties.load(inputStream);

                ConnectionConfig connectionConfig = parseConnection(properties);

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        return null;
    }

    private ConnectionConfig parseConnection(Properties properties) {

        return null;
    }
}
