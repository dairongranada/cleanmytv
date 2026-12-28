"""The local DaironTV Gaming Edition defaults and game-catalogue wiring."""

from pathlib import Path
import unittest
import xml.etree.ElementTree as ET


ROOT = Path(__file__).resolve().parents[1]
CONFIG = ROOT / "launcher/app/src/main/res/values/config.xml"
MAIN = ROOT / "launcher/app/src/main/java/com/gathin/tvhome/MainActivity.java"
LIBRARY = ROOT / "launcher/app/src/main/java/com/gathin/tvhome/AppLibraryDialog.java"
GAME_CATALOG = ROOT / "launcher/app/src/main/java/com/gathin/tvhome/GameCatalog.java"
DOCK_RESOLVER = ROOT / "launcher/app/src/main/java/com/gathin/tvhome/DockAppResolver.java"


def values(tag, name):
    root = ET.parse(CONFIG).getroot()
    item = root.find(f"{tag}[@name='{name}']")
    if item is None:
        raise AssertionError(f"missing {tag} {name}")
    return item.text.strip() if item.text else ""


def array(name):
    root = ET.parse(CONFIG).getroot()
    item = root.find(f"string-array[@name='{name}']")
    if item is None:
        raise AssertionError(f"missing string-array {name}")
    return [entry.text.strip() for entry in item.findall("item")]


class DaironTvGamingEditionTest(unittest.TestCase):
    def test_requested_dock_order(self):
        self.assertEqual([
            "com.google.android.youtube.tv",
            "com.spotify.tv.android",
            "com.xuper.tvapp",
        ], array("dock_apps"))

    def test_excluded_apps_are_hidden_without_system_changes(self):
        hidden = set(array("hidden_apps"))
        self.assertTrue({
            "com.netflix.ninja", "com.amazon.amazonvideo.livingroom", "com.kick.mobile",
            "com.mitv.gallery", "com.android.gallery3d", "com.miui.gallery",
        } <= hidden)
        self.assertEqual("true", values("bool", "app_library"))
        self.assertNotIn("pm disable", MAIN.read_text(encoding="utf-8"))
        self.assertNotIn("pm uninstall", MAIN.read_text(encoding="utf-8"))

    def test_games_library_is_dpad_accessible_and_uses_game_banners(self):
        main = MAIN.read_text(encoding="utf-8")
        library = LIBRARY.read_text(encoding="utf-8")
        catalog = GAME_CATALOG.read_text(encoding="utf-8")
        self.assertEqual("true", values("bool", "games_library"))
        self.assertIn("openLibraryDialog(gamesLibrary, true)", main)
        self.assertIn("KeyEvent.KEYCODE_DPAD_LEFT", library)
        self.assertIn("KeyEvent.KEYCODE_DPAD_RIGHT", library)
        self.assertIn("GameCatalog.includes", library)
        self.assertIn("ApplicationInfo.CATEGORY_GAME", catalog)
        self.assertIn("app.activityInfo.banner", library)
        self.assertIn("app.loadIcon(pm)", library)

    def test_light_720p_defaults(self):
        self.assertEqual("5", values("integer", "columns"))
        self.assertEqual("1", values("integer", "rows_below_dock"))
        self.assertEqual("true", values("bool", "reduced_motion"))
        self.assertEqual("true", values("bool", "cinematic_home"))

    def test_xuper_sideload_fallback_uses_the_visible_app_name(self):
        resolver = DOCK_RESOLVER.read_text(encoding="utf-8")
        adapter = (ROOT / "launcher/app/src/main/java/com/gathin/tvhome/AppAdapter.java").read_text(encoding="utf-8")
        self.assertIn("DockAppResolver.resolve(configuredFavourites, installedLabels)", adapter)
        self.assertIn('"xupertv".equals(value)', resolver)


if __name__ == "__main__":
    unittest.main()
