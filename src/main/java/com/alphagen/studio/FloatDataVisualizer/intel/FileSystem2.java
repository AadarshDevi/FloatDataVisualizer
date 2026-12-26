package com.alphagen.studio.FloatDataVisualizer.intel;

import com.alphagen.studio.FloatDataVisualizer.comms.ProcessCode;
import com.alphagen.studio.FloatDataVisualizer.comms.Response;
import lombok.Getter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileSystem2 {

    private static final Path SYSTEM_HOME = Path.of(System.getProperty("user.home"));
    private static Logger logger;
    @Getter
    private final Path APP_SETTINGS_FOLDER;
    @Getter
    private final Path APP_DATA_FOLDER;
    @Getter
    private final Path APP_LOG_FOLDER;
    private final String APP_FOLDER_NAME = AppData.APP_NAME;
    private final String APP_FOLDER_VERSION = AppData.APP_RELEASE_VERSION.toString();

    {
        System.out.printf("[%s v%s]\n", APP_FOLDER_NAME, APP_FOLDER_VERSION);
        System.out.printf("[%s Dev v%s]\n", APP_FOLDER_NAME, AppData.APP_DEVELOPER_VERSION);
    }

    public FileSystem2(IntelSystem.OperatingSystem operatingSystem) {
        APP_SETTINGS_FOLDER = generateSettingsFolder(operatingSystem);
        APP_DATA_FOLDER = generateDataFolder(operatingSystem);
        APP_LOG_FOLDER = generateLogFolder(operatingSystem);
    }

    public Path generateSettingsFolder(IntelSystem.OperatingSystem operatingSystem) {
        return switch (operatingSystem) {
            case WINDOWS -> Path.of(System.getenv("APPDATA"))
                    .resolve(APP_FOLDER_NAME)
                    .resolve(APP_FOLDER_VERSION);
            case MACOS -> SYSTEM_HOME.resolve("Library/Application Support")
                    .resolve(APP_FOLDER_NAME)
                    .resolve(APP_FOLDER_VERSION);
            case LINUX -> SYSTEM_HOME.resolve(".config")
                    .resolve(APP_FOLDER_NAME.toLowerCase())
                    .resolve(APP_FOLDER_VERSION);
            default -> null;
        };
    }

    public Path generateDataFolder(IntelSystem.OperatingSystem operatingSystem) {
        return switch (operatingSystem) {
            case WINDOWS, MACOS -> SYSTEM_HOME.resolve("Documents")
                    .resolve(APP_FOLDER_NAME)
                    .resolve(APP_FOLDER_VERSION);
            case LINUX -> SYSTEM_HOME.resolve(".local/share")
                    .resolve(APP_FOLDER_NAME.toLowerCase())
                    .resolve(APP_FOLDER_VERSION);
            default -> null;
        };
    }

    public Path generateLogFolder(IntelSystem.OperatingSystem operatingSystem) {
        return switch (operatingSystem) {
            case WINDOWS -> Path.of(System.getenv("LOCALAPPDATA"))
                    .resolve(APP_FOLDER_NAME)
                    .resolve(APP_FOLDER_VERSION)
                    .resolve("logs");
            case MACOS -> SYSTEM_HOME.resolve("Library/Logs")
                    .resolve(APP_FOLDER_NAME)
                    .resolve(APP_FOLDER_VERSION);
            case LINUX -> SYSTEM_HOME.resolve(".local/state")
                    .resolve(APP_FOLDER_NAME.toLowerCase())
                    .resolve(APP_FOLDER_VERSION)
                    .resolve("logs");
            default -> null;
        };
    }

    public void setLogger() {
        logger = LogManager.getLogger(FileSystem2.class);
    }

    public Response generateSystemFolders() {
        boolean dataFolderGenerated = FileManager.createFolder(APP_DATA_FOLDER);
        if (!dataFolderGenerated) {
            return Response.builder().processCode(ProcessCode.FOLDER_CREATION_EXCEPTION).message("Data").build();
        }

        boolean settingsFolderGenerated = FileManager.createFolder(APP_SETTINGS_FOLDER);
        if (!settingsFolderGenerated) {
            return Response.builder().processCode(ProcessCode.FOLDER_CREATION_EXCEPTION).message("Settings").build();
        }

        boolean logFolderGenerated = FileManager.createFolder(APP_LOG_FOLDER);
        if (!logFolderGenerated) {
            return Response.builder().processCode(ProcessCode.FOLDER_CREATION_EXCEPTION).message("Log").build();
        }
        return Response.builder().processCode(ProcessCode.SUCCESS).build();
    }

    public Path getDataFolder(String folderName) {
        Path folderPath = APP_DATA_FOLDER.resolve(folderName);
        boolean success = FileManager.createFolder(folderPath);
        if (!success) {
            return null;
        }
        return folderPath;
    }

    public Path getSettingsFile() {
        Path settingsPath = APP_SETTINGS_FOLDER.resolve("fdv.settings");
        boolean success = FileManager.createFile(settingsPath);
        if (!success) {
            return null;
        }
        return settingsPath;
    }

    static class FileManager {
        // code
        public static boolean createFolder(Path path) {
            try {
                if (Files.exists(path) && Files.isDirectory(path)) return true;
                Files.createDirectories(path);
            } catch (IOException e) {
                if (logger != null) {
                    logger.error("Unable to create folder: {}", e.getMessage());
                    logger.error(e.getStackTrace());
                }
                return false;
            }
            return true;
        }

        public static boolean createFile(Path path) {
            try {
                if (Files.exists(path) && Files.isRegularFile(path)) return true;
                Files.createFile(path);
            } catch (IOException e) {
                logger.error("Unable to create Settings file: {}", e.getMessage());
                logger.error(e.getStackTrace());
                return false;
            }
            return true;
        }
    }
}
