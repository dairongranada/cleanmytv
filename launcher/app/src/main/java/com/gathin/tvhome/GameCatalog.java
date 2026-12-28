package com.gathin.tvhome;

import android.content.pm.ApplicationInfo;

/** Android's declared app category used to keep the Games catalogue separate from the full app library. */
final class GameCatalog {
    private GameCatalog() { }

    static boolean includes(ApplicationInfo app) {
        return app != null && includesCategory(app.category);
    }

    static boolean includesCategory(int category) {
        return category == ApplicationInfo.CATEGORY_GAME;
    }
}
