package com.gathin.tvhome.util;

import com.gathin.tvhome.calendar.Season;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;

/** clock_all_wallpapers: the season's photos, its drawn set and the main collection, once each by name. */
public class ClockWallpapersTest {

    @Rule
    public TemporaryFolder tmp = new TemporaryFolder();

    private File image(String path) throws IOException {
        File f = new File(tmp.getRoot(), path);
        //noinspection ResultOfMethodCallIgnored
        f.getParentFile().mkdirs();
        Files.write(f.toPath(), new byte[]{1});
        return f;
    }

    private static List<String> names(List<File> files) {
        List<String> out = new ArrayList<>();
        for (File f : files) out.add(f.getParentFile().getName() + "/" + f.getName());
        return out;
    }

    @Test
    public void seasonPhotosDrawnSetAndMainCollection() throws IOException {
        image("photos/autumn/20261108-a.jpg");
        image("wallpapers/autumn/leaves.jpg");
        image("wallpapers/uw-01.jpg");
        image("wallpapers/uw-02.jpg");
        image("photos/normal/20261101-b.jpg");
        assertEquals(Arrays.asList("autumn/20261108-a.jpg", "autumn/leaves.jpg", "wallpapers/uw-01.jpg",
                "wallpapers/uw-02.jpg"), names(Config.allWallpapers(tmp.getRoot(), Season.AUTUMN)));
    }

    @Test
    public void noSeasonKeepsMainCollectionBesideNormalPhotos() throws IOException {
        image("photos/normal/20261101-b.jpg");
        image("wallpapers/uw-01.jpg");
        assertEquals(Arrays.asList("normal/20261101-b.jpg", "wallpapers/uw-01.jpg"),
                names(Config.allWallpapers(tmp.getRoot(), null)));
    }

    @Test
    public void aCopyInTheSeasonFolderShowsOnce() throws IOException {
        image("wallpapers/christmas/uw-01.jpg");
        image("wallpapers/uw-01.jpg");
        assertEquals(Arrays.asList("christmas/uw-01.jpg"), names(Config.allWallpapers(tmp.getRoot(), Season.CHRISTMAS)));
    }

    @Test
    public void eidBorrowsRamadansDrawnSet() throws IOException {
        image("wallpapers/ramadan/lantern.jpg");
        assertEquals(Arrays.asList("ramadan/lantern.jpg"), names(Config.allWallpapers(tmp.getRoot(), Season.EID)));
    }
}
