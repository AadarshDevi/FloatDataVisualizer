package com.alphagen.studio.FloatDataVisualizer.intel;

import com.alphagen.studio.FloatDataVisualizer.comms.Response;
import com.alphagen.studio.FloatDataVisualizer.core.Core;
import com.alphagen.studio.FloatDataVisualizer.data.ConnectionConfig;
import com.alphagen.studio.FloatDataVisualizer.floatui.pages.RootPage;
import com.alphagen.studio.FloatDataVisualizer.intel.file.ConnectionConfigManager;
import com.alphagen.studio.FloatDataVisualizer.intel.file.FileManager;
import com.alphagen.studio.FloatDataVisualizer.intel.file.FileSystem2;
import com.alphagen.studio.FloatDataVisualizer.intel.file.SettingsManager;
import lombok.Getter;

import java.nio.file.Path;
import java.util.ArrayList;

public class IntelAPI {
    private static IntelAPI instance;
    @Getter
    private final FileSystem2 FILE_SYSTEM;
    @Getter
    private final IntelSystem INTEL_SYSTEM;
    @Getter
    private final SettingsManager SETTINGS_MANAGER;
    @Getter
    private final ConnectionConfigManager CONNECTION_MANAGER;
    @Getter
    private final Core core;

    public IntelAPI() {
        INTEL_SYSTEM = new IntelSystem();
        FILE_SYSTEM = new FileSystem2(INTEL_SYSTEM.getOPERATING_SYSTEM());
        SETTINGS_MANAGER = new SettingsManager();
        CONNECTION_MANAGER = new ConnectionConfigManager();
        core = new Core();
    }

    public static IntelAPI getInstance() {
        return instance = (instance == null) ? new IntelAPI() : instance;
    }

    public Path getLogFolder() {
        return FILE_SYSTEM.getAPP_LOG_FOLDER();
    }

    public Path getDataFolder() {
        return FILE_SYSTEM.getAPP_DATA_FOLDER();
    }

    public Path getSettingsFolder() {
        return FILE_SYSTEM.getAPP_SETTINGS_FOLDER();
    }

    public void setupAPI() {
        FileManager.setLogger();
        CONNECTION_MANAGER.setConnectionFolderPath(FILE_SYSTEM.getConnectionsFolder());
    }

    public Path getSettingsFile() {
        return FILE_SYSTEM.getSettingsFile();
    }

    public Response generateSystemFolders() {
        return FILE_SYSTEM.generateSystemFolders();
    }

    public IntelSystem.OperatingSystem getOS() {
        return INTEL_SYSTEM.getOPERATING_SYSTEM();
    }

    // todo: write a good shutdown method
    public void shutdown() {
        // save configs and data
        // save any settings
        // close ui
        // close all processes in core
        // exit with JFX Platform or JDK System
    }

    public Response createConnection(ConnectionConfig connectionConfig) {
        return CONNECTION_MANAGER.createConnection(connectionConfig);
    }

    public Response checkConnectionName(String connectionName) {
        return CONNECTION_MANAGER.checkConnectionName(connectionName, FILE_SYSTEM.getConnectionsFolder());
    }

    public Response deleteAll() {
        return CONNECTION_MANAGER.deleteAll();
    }

    public ArrayList<ConnectionConfig> getAllConnections() {
        return CONNECTION_MANAGER.getConnections();
    }

    public Path getConnectionsFolder() {
        return FILE_SYSTEM.getConnectionsFolder();
    }

    public void deleteConnection(String connectionName) {
        CONNECTION_MANAGER.deleteConnection(connectionName);
    }

    public Version getConnectionVersion() {
        return new Version(3, 0, 0, null);
    }

    public String getAppVersion() {
        return AppData.APP_RELEASE_VERSION.toString();
    }

    public RootPage.ConnectionView getConnectionView() {
        return SETTINGS_MANAGER.getConnectionView();
    }

    public RootPage.ConnectionView setConnectionView(RootPage.ConnectionView connectionView) {
        return null;
    }

    public Theme getTheme() {
        return SETTINGS_MANAGER.getSettingsFile().theme();
    }

    public ArrayList<String> getPorts() {
        return core.getPorts();
    }
}
