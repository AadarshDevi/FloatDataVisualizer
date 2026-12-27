package com.alphagen.studio.FloatDataVisualizer.intel;

public class InputManager {
    public static boolean isValidString(String input) {
        return input == null || input.isEmpty();
    }

    public static boolean isValidInt(String input) {
        try {
            Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return false;
        }
        return true;
    }
}
