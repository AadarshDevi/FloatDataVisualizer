package com.alphagen.studio.FloatDataVisualizer.floatui.loaders;

import javafx.scene.text.Font;
import lombok.Getter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;

public class FontLibrary {
    private static final Logger logger = LogManager.getLogger(FontLibrary.class);
    private static final String JETBRAINS_MONO_EXTRA_BOLD_PATH = GlobalPath.ROOT_PATH + "/font/jetbrains-mono/JetBrainsMono-VariableFont_wght.ttf";
    private static final String CASCADIA_MONO_BOLD_PATH = GlobalPath.ROOT_PATH + "/font/cascadia-mono/CascadiaMono-Bold.ttf";

    @Getter
    private static final Font HEADING_FONT_22 = getFont(JETBRAINS_MONO_EXTRA_BOLD_PATH, 22);
    @Getter
    private static final Font PARAGRAPH_FONT_16 = getFont(JETBRAINS_MONO_EXTRA_BOLD_PATH, 16);
    @Getter
    private static final Font PARAGRAPH_FONT_12 = getFont(JETBRAINS_MONO_EXTRA_BOLD_PATH, 12);
    @Getter
    private static final Font PARAGRAPH_FONT_15 = getFont(JETBRAINS_MONO_EXTRA_BOLD_PATH, 15);

    public static Font getFont(String fontPath, int fontSize) {
        Font font;
        try (InputStream fontStream = FontLibrary.class.getResourceAsStream(fontPath)) {
            if (fontStream == null)
                throw new IOException("Cascadia Mono Font Unavailable to load.");

            font = Font.loadFont(fontStream, fontSize);
            if (font == null)
                throw new IOException("Cascadia Mono Font Unavailable to load.");
        } catch (IOException e) {
            font = Font.font("Monospace", fontSize);
            logger.warn("Loading Monospace Font...");
        }

        return font;
    }
}
