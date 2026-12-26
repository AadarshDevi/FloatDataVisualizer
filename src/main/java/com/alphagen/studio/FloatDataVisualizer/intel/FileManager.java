package com.alphagen.studio.FloatDataVisualizer.intel;

import com.alphagen.studio.FloatDataVisualizer.comms.ProcessCode;
import com.alphagen.studio.FloatDataVisualizer.comms.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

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

    public static boolean createFile(Path filePath) {
        if (nullPath(filePath)) return false;
        try {
            if (Files.exists(filePath) && Files.isRegularFile(filePath)) return true;
            Files.createFile(filePath);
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

    public static boolean deleteFile(Path filePath) {
        if (nullPath(filePath)) return false;
        try {
            if (Files.exists(filePath) && Files.isRegularFile(filePath)) {
                Files.deleteIfExists(filePath);
            }
        } catch (IOException e) {
            if (logger != null) {
                logger.error("Unable to delete file: {}", filePath.toString());
                logger.error(e.getStackTrace());
                return false;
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
