package com.alphagen.studio.FloatDataVisualizer.buoyui.backend.settings;

import com.alphagen.studio.FloatDataVisualizer.buoyui.backend.app.theme.Theme;
import com.alphagen.studio.FloatDataVisualizer.buoyui.backend.app.theme.ThemeProcessor;
import com.alphagen.studio.FloatDataVisualizer.intel.IntelAPI;
import lombok.Getter;
import org.apache.logging.log4j.LogManager;

import java.io.*;
import java.util.Properties;

public class SettingsManager {

    private static SettingsManager sm;
    @Getter
    private final SettingsData settingsData;
    private Properties properties;

    private SettingsManager() {
        settingsData = new SettingsData();
        readSettings();
    }

    public static SettingsManager getInstance() {
        if (sm == null) sm = new SettingsManager();
        return sm;
    }

    // todo: read settings
    private void readSettings() {

        properties = new Properties();
        try {
            properties.load(new FileInputStream(IntelAPI.getInstance().getSettingsFile().toFile().toString()));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println(properties.size());

        if (properties.size() == 0) {
            properties.put(SettingsField.theme, Theme.LIGHT.toString());
            properties.put(SettingsField.terminalAutoscroll, Boolean.toString(true));
            properties.put(SettingsField.tableAutoScroll, Boolean.toString(true));
        }

        ThemeProcessor.setTheme(Theme.valueOf(properties.getProperty(SettingsField.theme)));
        settingsData.setAutoscrollTerminal(Boolean.parseBoolean(properties.getProperty(SettingsField.terminalAutoscroll)));
        settingsData.setAutoscrollTable(Boolean.parseBoolean(properties.getProperty(SettingsField.tableAutoScroll)));
    }

    // todo: write settings
    public void writeSettings() {
        try (BufferedWriter writer = new BufferedWriter(new PrintWriter(new FileOutputStream(IntelAPI.getInstance().getSettingsFile().toFile())))) {
            writer.write(SettingsField.theme + "=" + ThemeProcessor.getTheme());
            writer.newLine();
            writer.write(SettingsField.terminalAutoscroll + "=" + settingsData.getAutoscrollTerminal());
            writer.newLine();
            writer.write(SettingsField.tableAutoScroll + "=" + settingsData.getAutoscrollTable());
        } catch (FileNotFoundException e) {
            LogManager.getLogger(SettingsManager.class).error("Unable to find Settings file: {}", e.getMessage());
            LogManager.getLogger(SettingsManager.class).error(e.getStackTrace());
        } catch (IOException e) {
            LogManager.getLogger(SettingsManager.class).error("IOException: {}", e.getMessage());
            LogManager.getLogger(SettingsManager.class).error(e.getStackTrace());
        }
    }


    public boolean getAutoscrollTerminal() {
        return settingsData.getAutoscrollTerminal();
    }

    public void setAutoscrollTerminal(boolean autoscroll) {
        settingsData.setAutoscrollTerminal(autoscroll);
    }

    public boolean getAutoscrollTable() {
        return settingsData.getAutoscrollTable();
    }

    public void setAutoscrollTable(boolean autoscroll) {
        settingsData.setAutoscrollTable(autoscroll);
    }

}