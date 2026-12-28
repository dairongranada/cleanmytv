package com.gathin.tvhome;

import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class DockAppResolverTest {
    @Test public void resolvesSideloadedXuperByVisibleLabel() {
        List<String> configured = Arrays.asList("youtube", "spotify", DockAppResolver.XUPER_STORE_PACKAGE);
        Map<String, String> installed = new HashMap<>();
        installed.put("a.youtube", "YouTube");
        installed.put("z.xuper", "Xuper TV");
        installed.put("b.spotify", "Spotify");

        assertEquals(Arrays.asList("youtube", "spotify", "z.xuper"), DockAppResolver.resolve(configured, installed));
    }

    @Test public void prefersConfiguredPackageWhenItIsInstalled() {
        List<String> configured = Collections.singletonList(DockAppResolver.XUPER_STORE_PACKAGE);
        Map<String, String> installed = new HashMap<>();
        installed.put(DockAppResolver.XUPER_STORE_PACKAGE, "Xuper TV");
        installed.put("other.xuper", "Xuper TV");

        assertEquals(configured, DockAppResolver.resolve(configured, installed));
    }

    @Test public void matchesOnlyXuperAppLabels() {
        assertTrue(DockAppResolver.isXuperLabel("Xuper TV"));
        assertTrue(DockAppResolver.isXuperLabel("XuperTV"));
        assertFalse(DockAppResolver.isXuperLabel("Downloader"));
    }
}
