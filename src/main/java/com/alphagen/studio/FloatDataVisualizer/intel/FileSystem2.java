package com.alphagen.studio.FloatDataVisualizer.intel;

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

    public void generateSystemFolders() throws IOException {
        boolean dataFolderGenerated = FileManager.createFolder(APP_DATA_FOLDER);
        if (!dataFolderGenerated) {
            throw new IOException("Unable to create Data folder");
        }

        boolean settingsFolderGenerated = FileManager.createFolder(APP_SETTINGS_FOLDER);
        if (!settingsFolderGenerated) {
            throw new IOException("Unable to create Settings folder");
        }

        boolean logFolderGenerated = FileManager.createFolder(APP_LOG_FOLDER);
        if (!logFolderGenerated) {
            throw new IOException("Unable to create Log folder");
        }

    }

    public Path getDataFolder(String folderName) {
        Path folderPath = APP_DATA_FOLDER.resolve(folderName);
        try {
            if (!Files.exists(folderPath)) {
                FileManager.createFolder(folderPath);
            }
        } catch (Exception e) {
            logger.error("Unable to create Data folder: {}", e.getMessage());
            logger.error(e.getStackTrace());
            return null;
        }
        return folderPath;
    }

    public Path getSettingsFile() {
        Path settingsPath = APP_SETTINGS_FOLDER.resolve("fdv.settings");
        try {
            if (!Files.exists(settingsPath)) {
                Files.createFile(settingsPath);
            }
        } catch (IOException e) {
            logger.error("Unable to create Settings file: {}", e.getMessage());
            logger.error(e.getStackTrace());
            return null;
        }
        return settingsPath;
    }

    static class FileManager {
        // code
        public static boolean createFolder(Path path) {
            try {
                if (Files.exists(path)) return true;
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
    }
}
