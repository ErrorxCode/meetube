package com.newtube.mobile.player;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import android.app.Application;
import android.net.Uri;

import com.liskovsoft.smartyoutubetv2.common.utils.Utils;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;
import org.robolectric.annotation.ConscryptMode;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 28, manifest = Config.NONE, application = Application.class)
@ConscryptMode(ConscryptMode.Mode.OFF)
public class YouTubeShortsHandoffTest {
    @Test
    public void createsWatchUrlAtRequestedTimestamp() {
        Uri uri = Utils.createYouTubeWatchUri("dQw4w9WgXcQ", 93_750L);

        assertEquals("https", uri.getScheme());
        assertEquals("www.youtube.com", uri.getAuthority());
        assertEquals("/watch", uri.getPath());
        assertEquals("dQw4w9WgXcQ", uri.getQueryParameter("v"));
        assertEquals("93s", uri.getQueryParameter("t"));
    }

    @Test
    public void omitsTimestampAtStartOrForNegativePosition() {
        Uri fromStart = Utils.createYouTubeWatchUri("dQw4w9WgXcQ", 0);
        Uri negative = Utils.createYouTubeWatchUri("dQw4w9WgXcQ", -1);

        assertNull(fromStart.getQueryParameter("t"));
        assertNull(negative.getQueryParameter("t"));
    }

    @Test
    public void invalidVideoIdHasNoLaunchUri() {
        assertNull(Utils.createYouTubeWatchUri(null, 12_000));
        assertNull(Utils.createYouTubeWatchUri("  ", 12_000));
    }
}
