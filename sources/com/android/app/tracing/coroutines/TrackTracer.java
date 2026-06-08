package com.android.app.tracing.coroutines;

import android.os.Trace;
import com.android.app.tracing.TrackGroupUtils;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TrackTracer {
    public final String trackName;

    public TrackTracer(String str, int i) {
        String str2 = (i & 4) != 0 ? null : "shade";
        this.trackName = str2 != null ? TrackGroupUtils.trackGroup(str2, str) : str;
    }

    public static final void instantForGroup(int i, String str, String str2) {
        Trace.traceCounter(4096L, TrackGroupUtils.trackGroup(str, str2), i);
    }
}
