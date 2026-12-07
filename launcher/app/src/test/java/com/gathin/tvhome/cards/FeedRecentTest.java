package com.gathin.tvhome.cards;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/** A feed waits out its window after a download or a try, but never for a time saved while the clock ran ahead. */
public class FeedRecentTest {

    private static final long HOUR = 60L * 60 * 1000;

    @Test
    public void withinWindowIsRecent() {
        assertTrue(Feed.recent(10 * HOUR, 9 * HOUR, 2 * HOUR));
    }

    @Test
    public void pastWindowIsNot() {
        assertFalse(Feed.recent(10 * HOUR, 7 * HOUR, 2 * HOUR));
    }

    @Test
    public void neverIsNot() {
        assertFalse(Feed.recent(10 * HOUR, 0, 2 * HOUR));
    }

    @Test
    public void futureTimeIsNot() {
        assertFalse(Feed.recent(10 * HOUR, 10 * HOUR + 24 * 365 * HOUR, 2 * HOUR));
    }
}
