package com.android.systemui.media.controls.ui.controller;

import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaPlayerData {
    public static final MediaPlayerData INSTANCE = new MediaPlayerData();
    public static final MediaPlayerData$special$$inlined$thenByDescending$1 comparator = null;
    public static boolean isSwipedAway;
    public static final Map mediaData;
    public static final TreeMap mediaPlayers;
    public static final LinkedHashMap visibleMediaPlayers;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MediaSortKey {
        public MediaData data;
        public String key;
        public long updateTime;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MediaSortKey)) {
                return false;
            }
            MediaSortKey mediaSortKey = (MediaSortKey) obj;
            return Intrinsics.areEqual(this.data, mediaSortKey.data) && Intrinsics.areEqual(this.key, mediaSortKey.key) && this.updateTime == mediaSortKey.updateTime;
        }

        public final int hashCode() {
            return Long.hashCode(this.updateTime) + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.data.hashCode() * 31, this.key, 31);
        }

        public final String toString() {
            MediaData mediaData = this.data;
            String str = this.key;
            long j = this.updateTime;
            StringBuilder sb = new StringBuilder("MediaSortKey(data=");
            sb.append(mediaData);
            sb.append(", key=");
            sb.append(str);
            sb.append(", updateTime=");
            return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(j, ")", sb);
        }
    }

    static {
        MediaPlayerData$special$$inlined$compareByDescending$1 mediaPlayerData$special$$inlined$compareByDescending$1 = new MediaPlayerData$special$$inlined$compareByDescending$1();
        MediaPlayerData$special$$inlined$thenByDescending$1 mediaPlayerData$special$$inlined$thenByDescending$1 = new MediaPlayerData$special$$inlined$thenByDescending$1(0);
        mediaPlayerData$special$$inlined$thenByDescending$1.$this_thenByDescending = mediaPlayerData$special$$inlined$compareByDescending$1;
        VarHandle.storeStoreFence();
        MediaPlayerData$special$$inlined$thenByDescending$1 mediaPlayerData$special$$inlined$thenByDescending$12 = new MediaPlayerData$special$$inlined$thenByDescending$1(1);
        mediaPlayerData$special$$inlined$thenByDescending$12.$this_thenByDescending = mediaPlayerData$special$$inlined$thenByDescending$1;
        VarHandle.storeStoreFence();
        MediaPlayerData$special$$inlined$thenByDescending$1 mediaPlayerData$special$$inlined$thenByDescending$13 = new MediaPlayerData$special$$inlined$thenByDescending$1(2);
        mediaPlayerData$special$$inlined$thenByDescending$13.$this_thenByDescending = mediaPlayerData$special$$inlined$thenByDescending$12;
        VarHandle.storeStoreFence();
        MediaPlayerData$special$$inlined$thenByDescending$1 mediaPlayerData$special$$inlined$thenByDescending$14 = new MediaPlayerData$special$$inlined$thenByDescending$1(3);
        mediaPlayerData$special$$inlined$thenByDescending$14.$this_thenByDescending = mediaPlayerData$special$$inlined$thenByDescending$13;
        VarHandle.storeStoreFence();
        MediaPlayerData$special$$inlined$thenByDescending$1 mediaPlayerData$special$$inlined$thenByDescending$15 = new MediaPlayerData$special$$inlined$thenByDescending$1(4);
        mediaPlayerData$special$$inlined$thenByDescending$15.$this_thenByDescending = mediaPlayerData$special$$inlined$thenByDescending$14;
        VarHandle.storeStoreFence();
        MediaPlayerData$special$$inlined$thenByDescending$1 mediaPlayerData$special$$inlined$thenByDescending$16 = new MediaPlayerData$special$$inlined$thenByDescending$1(5);
        mediaPlayerData$special$$inlined$thenByDescending$16.$this_thenByDescending = mediaPlayerData$special$$inlined$thenByDescending$15;
        VarHandle.storeStoreFence();
        MediaPlayerData$special$$inlined$thenByDescending$1 mediaPlayerData$special$$inlined$thenByDescending$17 = new MediaPlayerData$special$$inlined$thenByDescending$1(6);
        mediaPlayerData$special$$inlined$thenByDescending$17.$this_thenByDescending = mediaPlayerData$special$$inlined$thenByDescending$16;
        VarHandle.storeStoreFence();
        mediaPlayers = new TreeMap(mediaPlayerData$special$$inlined$thenByDescending$17);
        mediaData = new LinkedHashMap();
        visibleMediaPlayers = new LinkedHashMap();
    }

    private MediaPlayerData() {
    }

    public static MediaData getFirstActiveMediaData() {
        for (Map.Entry entry : mediaPlayers.entrySet()) {
            if (((MediaSortKey) entry.getKey()).data.active) {
                return ((MediaSortKey) entry.getKey()).data;
            }
        }
        return null;
    }

    public static void moveIfExists$default(MediaPlayerData mediaPlayerData, String str, String str2) {
        mediaPlayerData.getClass();
        if (str == null || str.equals(str2)) {
            return;
        }
        LinkedHashMap linkedHashMap = visibleMediaPlayers;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str3 = (String) entry.getKey();
            if (Intrinsics.areEqual(str3, str)) {
                str3 = str2;
            }
            linkedHashMap2.put(str3, entry.getValue());
        }
        LinkedHashMap linkedHashMap3 = visibleMediaPlayers;
        linkedHashMap3.clear();
        linkedHashMap3.putAll(linkedHashMap2);
        Map map = mediaData;
        MediaSortKey mediaSortKey = (MediaSortKey) map.remove(str);
        if (mediaSortKey != null) {
            INSTANCE.getClass();
            MediaSortKey mediaSortKey2 = (MediaSortKey) map.remove(str2);
            MediaControlPanel mediaControlPanel = mediaSortKey2 != null ? (MediaControlPanel) mediaPlayers.remove(mediaSortKey2) : null;
            if (mediaControlPanel != null) {
                mediaControlPanel.onDestroy();
            }
        }
    }

    public final void addMediaPlayer(String str, MediaData mediaData2, MediaControlPanel mediaControlPanel, SystemClock systemClock, MediaCarouselControllerLogger mediaCarouselControllerLogger) {
        Map map = mediaData;
        MediaSortKey mediaSortKey = (MediaSortKey) map.remove(str);
        MediaControlPanel mediaControlPanel2 = mediaSortKey != null ? (MediaControlPanel) mediaPlayers.remove(mediaSortKey) : null;
        if (mediaControlPanel2 != null && !mediaControlPanel2.equals(mediaControlPanel)) {
            if (mediaCarouselControllerLogger != null) {
                LogBuffer logBuffer = mediaCarouselControllerLogger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("MediaCarouselCtlrLog", LogLevel.DEBUG, new MediaCarouselControllerLogger$$ExternalSyntheticLambda0(6), null);
                ((LogMessageImpl) logMessageObtain).str1 = str;
                logBuffer.commit(logMessageObtain);
            }
            mediaControlPanel2.onDestroy();
        }
        ((SystemClockImpl) systemClock).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        MediaSortKey mediaSortKey2 = new MediaSortKey();
        mediaSortKey2.data = mediaData2;
        mediaSortKey2.key = str;
        mediaSortKey2.updateTime = jCurrentTimeMillis;
        VarHandle.storeStoreFence();
        map.put(str, mediaSortKey2);
        mediaPlayers.put(mediaSortKey2, mediaControlPanel);
        visibleMediaPlayers.put(str, mediaSortKey2);
    }

    public final void clear() {
        mediaData.clear();
        mediaPlayers.clear();
        visibleMediaPlayers.clear();
    }
}
