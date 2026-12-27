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
    protected static Logger logger;

    protected static boolean createFolder(Path folderPath) {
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

    protected static boolean createFile(Path filePath) {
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

    protected static void setLogger() {
        logger = LogManager.getLogger(FileManager.class);
    }

    protected static boolean fileExists(Path path) {
        return !nullPath(path) && Files.exists(path) && Files.isRegularFile(path);
    }

    protected static boolean deleteFile(Path filePath) {
        if (nullPath(filePath)) return false;
        try {
            if (Files.exists(filePath) && Files.isRegularFile(filePath)) {
                Files.deleteIfExists(filePath);
            }
        } catch (IOException e) {
            if (logger != null) {
                logger.error("Unable to delete file: {}", filePath.toString());
                logger.error(e.getStackTrace());
            }
            return false;
        }
        return true;
    }

    protected static boolean deleteFolder(Path folderPath) {
        if (nullPath(folderPath)) return false;
        try {
            if (Files.exists(folderPath) && Files.isDirectory(folderPath)) {
                Files.deleteIfExists(folderPath);
            }
        } catch (IOException e) {
            if (logger != null) {
                logger.error("Unable to delete folder: {}", folderPath.toString());
                logger.error(e.getStackTrace());
            }
            return false;
        }
        return true;
    }

    protected static Response readFiles(Path folderPath, String fileExtension) {
        if (nullPath(folderPath))
            return Response.builder().message("Folder Path null").processCode(ProcessCode.INVALID_FOLDER_PATH).build();

        ArrayList<Path> list = new ArrayList<>();

        if (!validFolder(folderPath))
            return Response.builder().message("Path given is not a valid folder").processCode(ProcessCode.INVALID_FOLDER_PATH).build();

        try (DirectoryStream<Path> configs = Files.newDirectoryStream(folderPath)) {
            for (Path config : configs) {
                if (!config.toString().endsWith(fileExtension)) continue;
                if (!validFile(config)) continue;
                list.add(config);
            }
        } catch (IOException e) {
            if (logger != null) {
                logger.error("Unable to get files from folder: {}", folderPath.toString(), e);
                return Response.builder().message("Path given is not a valid folder").processCode(ProcessCode.INVALID_FOLDER_PATH).build();
            }
        }
        return Response.builder().attachment(list).processCode(ProcessCode.SUCCESS).build();
    }


    protected static Response deleteAllFiles(Path folderPath, String fileExtension) {
        if (nullPath(folderPath))
            return Response.builder().message("Folder Path null").processCode(ProcessCode.INVALID_FOLDER_PATH).build();

        if (!validFolder(folderPath))
            return Response.builder().message("Path given is not a valid folder").processCode(ProcessCode.INVALID_FOLDER_PATH).build();

        try (DirectoryStream<Path> configs = Files.newDirectoryStream(folderPath)) {
            for (Path config : configs) {
                if (!config.toString().endsWith(fileExtension)) continue;
                if (!validFile(config)) continue;
                Files.deleteIfExists(config);
            }
        } catch (IOException e) {
            if (logger != null) {
                logger.error("Unable to get files from folder: {}", folderPath.toString());
                logger.error(e.getStackTrace());
                return Response.builder().message("Path given is not a valid folder").processCode(ProcessCode.INVALID_FOLDER_PATH).build();
            }
        }
        return Response.builder().processCode(ProcessCode.SUCCESS).build();
    }

    private static boolean nullPath(Path path) {
        return path == null;
    }

    protected static boolean validFile(Path filePath) {
        return Files.exists(filePath) && Files.isRegularFile(filePath);
    }

    protected static boolean validFolder(Path folderPath) {
        return Files.exists(folderPath) && Files.isDirectory(folderPath);
    }
}
