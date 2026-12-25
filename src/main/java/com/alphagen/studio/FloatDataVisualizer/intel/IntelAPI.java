package com.alphagen.studio.FloatDataVisualizer.intel;

public class IntelAPI {
    private static IntelAPI instance;
    private final FileSystem2 FILE_SYSTEM;
    private final IntelSystem INTEL_SYSTEM;

    public IntelAPI() {
        INTEL_SYSTEM = new IntelSystem();
        FILE_SYSTEM = new FileSystem2(INTEL_SYSTEM.getOPERATING_SYSTEM());
    }

    public static IntelAPI getInstance() {
        return instance = (instance == null) ? new IntelAPI() : instance;
    }
}
