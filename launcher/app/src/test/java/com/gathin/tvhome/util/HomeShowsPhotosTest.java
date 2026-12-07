package com.gathin.tvhome.util;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/** A photo download rebuilds Home only when Home's own wallpapers can include the photos. */
public class HomeShowsPhotosTest {

    @Test
    public void rotatingThemeShowsPhotos() {
        assertTrue(Config.homeShowsPhotos(60, true, false));
    }

    @Test
    public void fixedWallpaperDoesNot() {
        assertFalse(Config.homeShowsPhotos(0, true, false));
    }

    @Test
    public void onTvPickDoesNot() {
        assertFalse(Config.homeShowsPhotos(60, true, true));
    }

    @Test
    public void noWallpaperDoesNot() {
        assertFalse(Config.homeShowsPhotos(60, false, false));
    }
}
