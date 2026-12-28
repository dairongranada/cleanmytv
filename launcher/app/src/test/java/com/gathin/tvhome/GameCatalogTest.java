package com.gathin.tvhome;

import android.content.pm.ApplicationInfo;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class GameCatalogTest {
    @Test public void includesAndroidGameCategory() {
        assertTrue(GameCatalog.includesCategory(ApplicationInfo.CATEGORY_GAME));
    }

    @Test public void excludesUncategorizedAndNonGameApps() {
        assertFalse(GameCatalog.includesCategory(ApplicationInfo.CATEGORY_UNDEFINED));
        assertFalse(GameCatalog.includesCategory(ApplicationInfo.CATEGORY_AUDIO));
    }
}
