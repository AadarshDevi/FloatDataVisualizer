package com.alphagen.studio.FloatDataVisualizer.core.system;


import com.alphagen.studio.FloatDataVisualizer.intel.AppData;
import com.alphagen.studio.FloatDataVisualizer.core.data.OperatingSystem;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileSystem {
    private static final Logger LOGGER = LogManager.getLogger(FileSystem.class);

    private final Path rootAppSettingsPath;
    private final Path rootAppDataPath;

    public FileSystem(OperatingSystem os) {

        // setting base file locations
        rootAppDataPath = getRootAppDataPath(os);
        rootAppSettingsPath = getRootAppSettingsPath(os);
    }

    public Path getRootAppSettingsPath(OperatingSystem os) {
        Path path = null;
        switch (os) {
            case WINDOWS:
                String settingsFolderPath = System.getProperty("APPDATA");
                if (settingsFolderPath == null) {
                    path = Path.of(System.getProperty("user.home"), "AppData", "Roaming", AppData.APP_NAME, AppData.APP_RELEASE_VERSION.toString());
                    break;
                }
                path = Path.of(settingsFolderPath, AppData.APP_NAME, AppData.APP_RELEASE_VERSION.toString());
                break;
            case MACOS:
                // todo: implement macos folder paths
                break;
            case LINUX:
                // todo: implement linux folder paths
                break;
            case OTHER:
            default:
                path = Path.of(System.getProperty("user.home"), AppData.APP_NAME, AppData.APP_RELEASE_VERSION.toString());
                break;
        }
        LOGGER.info("App Root > Settings Path: {}", path);

        if (!validFile(path)) {
            try {
                path = createFile("", path);
                LOGGER.info("App Settings File: Created");
            } catch (IOException e) {
                LOGGER.info("App Settings File: Failed to create");
                LOGGER.error(e.getMessage());
                return null;
            }
        }
        return path;
    }

    public Path getRootAppDataPath(OperatingSystem os) {
        Path path = null;
        switch (os) {
            case WINDOWS:
                path = Path.of(System.getProperty("user.home"), "Documents", AppData.APP_NAME, AppData.APP_RELEASE_VERSION.toString());
                break;
            case MACOS:
                // todo: implement macos folder paths
                break;
            case LINUX:
                // todo: implement linux folder paths
                break;
            case OTHER:
            default:
                path = Path.of(System.getProperty("user.home"), AppData.APP_NAME, AppData.APP_RELEASE_VERSION.toString());
                break;
        }
        LOGGER.info("App Root Folder > Data Path: {}", path);

        return path;
    }

    public boolean validFile(String filepath) {
        return validFile(Path.of(filepath));
    }

    public boolean validFile(Path filepath) {
        return Files.isRegularFile(filepath);
    }

    public boolean validFolder(String folderPath) {
        return validFolder(Path.of(folderPath));
    }

    public boolean validFolder(Path folderPath) {
        return Files.isDirectory(folderPath);
    }

    public Path createFile(String filename, String filepath) throws IOException {
        return createFile(filename, Path.of(filepath));
    }

    public Path createFile(String filename, Path filepath) throws IOException {
        Path newFilepath = filepath.resolve(filename);
        if (!validFolder(newFilepath))
            Files.createFile(newFilepath);
        return newFilepath;
    }

    public Path createFolder(String folderName, String folderPath) throws IOException {
        return createFolder(folderName, Path.of(folderPath));
    }

    public Path createFolder(String folderName, Path folderPath) throws IOException {
        Path newFolderPath = folderPath.resolve(folderName);
        if (!validFolder(newFolderPath))
            Files.createDirectories(newFolderPath);
        return newFolderPath;
    }
}
