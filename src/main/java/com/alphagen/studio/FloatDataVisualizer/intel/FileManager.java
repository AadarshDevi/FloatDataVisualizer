package com.alphagen.studio.FloatDataVisualizer.intel;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileManager {
    private static Logger logger;

    // code
    public static boolean createFolder(Path folderPath) {
        if (nullPath(folderPath)) return false;
        try {
            if (Files.exists(folderPath) && Files.isDirectory(folderPath)) return true;
            Files.createDirectories(folderPath);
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
        if (nullPath(path)) return false;
        try {
            if (Files.exists(path) && Files.isRegularFile(path)) return true;
            Files.createFile(path);
        } catch (IOException e) {
            if (logger != null) {
                logger.error("Unable to create Settings file: {}", e.getMessage());
                logger.error(e.getStackTrace());
            }
            return false;
        }
        return true;
    }

    public static void setLogger() {
        logger = LogManager.getLogger(FileManager.class);
    }

    public static boolean fileExists(Path path) {
        return !nullPath(path) && Files.exists(path) && Files.isRegularFile(path);
    }

    public static boolean deleteFile(Path path) {
        if (nullPath(path)) return false;
        try {
            if (Files.exists(path) && Files.isRegularFile(path)) {
                Files.deleteIfExists(path);
            }
        } catch (IOException e) {
            if (logger != null) {
                logger.error("Unable to delete file: {}", path.toString());
                logger.error(e.getStackTrace());
            }
        }
        return true;
    }

    public static boolean deleteFolder(Path folderPath) {
        if (nullPath(folderPath)) return false;
        try {
            if (Files.exists(folderPath) && Files.isDirectory(folderPath)) {
                Files.deleteIfExists(folderPath);
            }
        } catch (IOException e) {
            if (logger != null) {
                logger.error("Unable to delete folder: {}", folderPath.toString());
                logger.error(e.getStackTrace());
                return false;
            }
        }
        return true;
    }

    private static boolean nullPath(Path path) {
        return path == null;
    }
}
