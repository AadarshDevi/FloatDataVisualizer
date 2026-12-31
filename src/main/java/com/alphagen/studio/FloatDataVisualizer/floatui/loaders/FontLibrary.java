package com.alphagen.studio.FloatDataVisualizer.floatui.loaders;

import javafx.scene.text.Font;
import lombok.Getter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;

public class FontLibrary {
    private static final Logger logger = LogManager.getLogger(FontLibrary.class);
    private static final String JETBRAINS_MONO_EXTRA_BOLD_PATH = GlobalPath.ROOT_PATH + "/fonts/jetbrains-mono/JetBrainsMono-ExtraBold.ttf";

    @Getter
    private static final Font JETBRAINS_MONO_PARAGRAPH_FONT_24 = getFont(JETBRAINS_MONO_EXTRA_BOLD_PATH, 24);
    @Getter
    private static final Font JETBRAINS_MONO_PARAGRAPH_FONT_18 = getFont(JETBRAINS_MONO_EXTRA_BOLD_PATH, 18);
    @Getter
    private static final Font JETBRAINS_MONO_PARAGRAPH_FONT_16 = getFont(JETBRAINS_MONO_EXTRA_BOLD_PATH, 16);
    @Getter
    private static final Font JETBRAINS_MONO_PARAGRAPH_FONT_14 = getFont(JETBRAINS_MONO_EXTRA_BOLD_PATH, 14);
    @Getter
    private static final Font JETBRAINS_MONO_PARAGRAPH_FONT_12 = getFont(JETBRAINS_MONO_EXTRA_BOLD_PATH, 12);

    public static Font getFont(String fontPath, int fontSize) {
        Font font;
        try (InputStream fontStream = FontLibrary.class.getResourceAsStream(fontPath)) {
            if (fontStream == null)
                throw new IOException("JetBrains Mono Font Unavailable to load.");

            font = Font.loadFont(fontStream, fontSize);
            if (font == null)
                throw new IOException("JetBrains Mono Font Unavailable to load.");
        } catch (IOException e) {
            font = Font.font("Monospace", fontSize);
            logger.warn("Loading Monospace Font...");
        }

        return font;
    }
}
