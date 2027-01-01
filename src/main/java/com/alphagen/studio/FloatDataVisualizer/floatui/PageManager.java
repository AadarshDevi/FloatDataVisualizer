package com.alphagen.studio.FloatDataVisualizer.floatui;

import com.alphagen.studio.FloatDataVisualizer.floatui.pages.FloatPage;
import com.alphagen.studio.FloatDataVisualizer.floatui.pages.RootPage;
import com.alphagen.studio.FloatDataVisualizer.intel.IntelAPI;
import lombok.NonNull;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

public class PageManager extends FloatScene {

    private final ArrayList<FloatPage> pageList;
    private final HashMap<String, FloatPage> pageMap;

    private final RootPage rootPage;
    private FloatPage currentPage;

    private PageManager(@NonNull RootPage rootPage) {
        this.rootPage = rootPage;
        super(rootPage);
        pageList = new ArrayList<>();
        pageMap = new HashMap<>();
    }

    public PageManager() {
        this(new RootPage());
    }

    public boolean removePage(@NonNull FloatPage page) {
        if (isRemovable()) return false;
        if (pageMap.containsKey(page.getPageName())) return false;
        return pageList.remove(page);
    }

    public boolean switchPage(@NonNull String pageName) {
        if (currentPage != null) currentPage.save();
        if (isRemovable()) return false;
        if (pageMap.containsKey(pageName)) return false;
        currentPage = pageMap.get(pageName);
        setRoot(currentPage);
        if (!currentPage.isLoaded()) currentPage.load();
        currentPage.changeTheme(IntelAPI.getInstance().getTheme());
        rootPage.changeTheme(IntelAPI.getInstance().getTheme());
        rootPage.setPage(currentPage);
        return true;
    }

    public boolean addPages(@NonNull FloatPage... pages) {
        if (pages.length == 0) return false;
        for (FloatPage page : pages) {
            if (page == null) continue;
            if (pageMap.containsKey(page.getPageName())) continue;
            pageMap.put(page.getPageName(), page);
        }
        return true;
    }

    public boolean addPage(@NonNull FloatPage page) {
        pageList.add(page);
        pageMap.put(page.getPageName(), page);
        return true;
    }

    public boolean addPages(@NonNull Collection<FloatPage> pages) {
        return false; // fixme
    }

    public boolean removePages(@NonNull FloatPage... pages) {
        return false; // fixme
    }

    public boolean removePages(@NonNull Collection<FloatPage> pages) {
        return false; // fixme
    }

    private boolean isRemovable() {
        return pageList.size() < 0;
    }
}
