package com.gathin.tvhome;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Resolves the Xuper TV dock slot across store and sideloaded builds with different package IDs. */
final class DockAppResolver {
    static final String XUPER_STORE_PACKAGE = "com.xuper.tvapp";

    private DockAppResolver() { }

    static List<String> resolve(List<String> configured, Map<String, String> installedLabels) {
        List<String> resolved = new ArrayList<>(configured);
        if (!resolved.contains(XUPER_STORE_PACKAGE) || installedLabels.containsKey(XUPER_STORE_PACKAGE)) {
            return resolved;
        }
        List<String> candidates = new ArrayList<>();
        for (Map.Entry<String, String> app : installedLabels.entrySet()) {
            if (isXuperLabel(app.getValue())) candidates.add(app.getKey());
        }
        if (!candidates.isEmpty()) {
            Collections.sort(candidates);
            resolved.set(resolved.indexOf(XUPER_STORE_PACKAGE), candidates.get(0));
        }
        return resolved;
    }

    static boolean isXuperLabel(String label) {
        if (label == null) return false;
        StringBuilder normalized = new StringBuilder();
        for (int i = 0; i < label.length(); i++) {
            char c = Character.toLowerCase(label.charAt(i));
            if (Character.isLetterOrDigit(c)) normalized.append(c);
        }
        String value = normalized.toString().toLowerCase(Locale.ROOT);
        return "xuper".equals(value) || "xupertv".equals(value);
    }
}
