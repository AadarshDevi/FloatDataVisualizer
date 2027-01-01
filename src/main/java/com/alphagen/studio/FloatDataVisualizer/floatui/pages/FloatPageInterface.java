package com.alphagen.studio.FloatDataVisualizer.floatui.pages;

/**
 * Allows what a FloatPage can and cannot do. It is like a life cycle fo the page
 */
public interface FloatPageInterface {

    /**
     * Any information or data that has to be loaded before showing the UI
     *
     * @return loading data was successful
     */
    boolean load();

    /**
     * Anything that has to run periodically.
     */
    void run();

    /**
     * Any task that has to be saved to disk
     *
     * @return if saving data was successful
     */
    boolean save();

    /**
     * anything that should happen when the ui
     * is hidden. Used for when concurrency stuff
     * has to be turned off temporarily.
     */
    void hide();

    /**
     * this is called when any threading related
     * tasks have to be turned off.
     */
    void stop();
}
