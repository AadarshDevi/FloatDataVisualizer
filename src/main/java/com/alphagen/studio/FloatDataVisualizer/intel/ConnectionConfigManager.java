package com.alphagen.studio.FloatDataVisualizer.intel;

import com.alphagen.studio.FloatDataVisualizer.comms.ProcessCode;
import com.alphagen.studio.FloatDataVisualizer.comms.Response;
import com.alphagen.studio.FloatDataVisualizer.core.data.ConnectionConfig;
import lombok.Getter;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class ConnectionConfigManager extends FileManager {

    @Getter
    public final String FLOAT_CONNECTION_FILE_EXTENSION = ".float.connection";
    private Path connectionsFolderPath;

    public void setConnectionFolderPath(Path connectionsFolderPath) {
        this.connectionsFolderPath = connectionsFolderPath;
    }

    public Response createConnection(com.alphagen.studio.FloatDataVisualizer.core.data.ConnectionConfig connectionConfig) {
        Path connectionConfigPath = getConnectionPath(connectionConfig.name());
        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(Files.newOutputStream(connectionConfigPath))) {
            objectOutputStream.writeObject(connectionConfig);
        } catch (IOException e) {
            // logs
            return Response.builder().processCode(ProcessCode.CONNECTION_WRITE_ERROR).build();
        }
        return Response.builder().processCode(ProcessCode.SUCCESS).build();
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
            logger.error("Unable to get connections");
            return new ArrayList<>(0);
        }

        @SuppressWarnings("unchecked")
        ArrayList<Path> paths = (ArrayList<Path>) readConnectionsResponse.attachment();

        if (paths.isEmpty()) {
            logger.error("connections folder is empty");
            return new ArrayList<>(0);
        }

        ArrayList<ConnectionConfig> connectionConfigs = new ArrayList<>();

        for (Path path : paths) {
            try (ObjectInputStream objectInputStream = new ObjectInputStream(Files.newInputStream(path))) {
                connectionConfigs.add((ConnectionConfig) objectInputStream.readObject());
            } catch (IOException e) {
                logger.error("Unable to read or write connection config: {}", path);
                return new ArrayList<>(0);
//                throw new RuntimeException(e);
            } catch (ClassNotFoundException e) {
                logger.error("Unable to deserialize ConnectionConfig: {}", path);
                return new ArrayList<>(0);
//                throw new RuntimeException(e);
            }
        }

        return connectionConfigs;
    }

//    private ConnectionConfig parseConnection(Properties properties) {
//
//        String connectionVersion = properties.getProperty("connection_version");
//        boolean validConnectionVersion = InputManager.isValidString(connectionVersion);
//        if (!validConnectionVersion) {
//            return null;
//        }
//
//        Version version = Version.valueOf(connectionVersion);
//
//        String connectionName = properties.getProperty("connection_name");
//        boolean validConnectionName = InputManager.isValidString(connectionName);
//        if (!validConnectionName) {
//            return null;
//        }
//
//        String baudRate = properties.getProperty("connection_baud_rate");
//        boolean validBaudRate = InputManager.isValidString(baudRate);
//        if (!validBaudRate) {
//            return null;
//        }
//
//        String connectionPort = properties.getProperty("connection_port");
//        boolean validConnectionPort = InputManager.isValidString(connectionPort);
//        if (!validConnectionPort) {
//            return null;
//        }
//
//        String connectionPortType = properties.getProperty("connection_port_type");
//        boolean validConnectionPortType = InputManager.isValidString(connectionPortType);
//        if (!validConnectionPortType) {
//            return null;
//        }
//
//        String teamInfo = properties.getProperty("team_info");
//        boolean validTeamInfo = InputManager.isValidString(teamInfo);
//        if (!validTeamInfo) {
//            return null;
//        }
//
//        String packet = properties.getProperty("packet");
//        boolean validPacket = InputManager.isValidString(packet);
//        if (!validPacket) {
//            return null;
//        }
//
//        String startDataTransfer = properties.getProperty("start_data_transfer");
//        boolean validStartDataTransfer = InputManager.isValidString(startDataTransfer);
//        if (!validStartDataTransfer) {
//            return null;
//        }
//
//        String endDataTransfer = properties.getProperty("end_data_transfer");
//        boolean validEndDataTransfer = InputManager.isValidString(endDataTransfer);
//        if (!validEndDataTransfer) {
//            return null;
//        }
//
//        ArrayList<MeasurementConfig> measurementConfigs = new ArrayList<>();
//
//        int i = 0;
//        while (true) {
//            // code
//            String measurementConfigName = properties.getProperty("measurement_name_" + i);
//            boolean validMeasurementConfigName = InputManager.isValidString(measurementConfigName);
//
//            String measurementConfigUnit = properties.getProperty("measurement_unit_" + i);
//            boolean validMeasurementConfigUnit = InputManager.isValidString(measurementConfigUnit);
//
//            if (!validMeasurementConfigName || !validMeasurementConfigUnit) {
//                break;
//            }
//
//            measurementConfigs.add(new MeasurementConfig(measurementConfigName, measurementConfigUnit));
//            i++;
//        }
//
//        return ConnectionConfig.builder()
//                .name(connectionName)
//                .baudRate(Integer.parseInt(baudRate))
//                .port(connectionPort)
//                .type(ConnectionType.valueOf(connectionPortType))
//                .floatConfig(FloatConfig.builder().teamData(teamInfo).pkt(packet).startFlag(startDataTransfer).endFlag(endDataTransfer).build())
//                .measurementConfigs(
//                        measurementConfigs.toArray(MeasurementConfig[]::new)
//                )
//                .build();
//    }

    public Response deleteConnection(String connectionName) {
        if (!InputManager.isValidString(connectionName)) {
            return Response.builder()
                    .message("Invalid connection name")
                    .processCode(ProcessCode.INVALID_CONNECTION_NAME)
                    .build();
        }

        Path connectionPath = getConnectionPath(connectionName);

        if (!validFile(connectionPath)) {
            return Response.builder()
                    .message("Connection doesn't exist in the path")
                    .processCode(ProcessCode.INVALID_CONNECTION)
                    .build();
        }

        try {
            deleteFile(connectionPath);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return Response.builder()
                .processCode(ProcessCode.SUCCESS)
                .build();
    }

    private Path getConnectionPath(String connectionName) {
        return connectionsFolderPath.resolve(connectionName + FLOAT_CONNECTION_FILE_EXTENSION);
    }
}
