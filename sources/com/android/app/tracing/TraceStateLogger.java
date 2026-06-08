package com.android.app.tracing;

import android.os.Trace;
import androidx.fragment.app.FragmentManagerViewModel$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TraceStateLogger {
    public final boolean logcat;
    public String previousValue;
    public final String trackName;

    public TraceStateLogger(int i, String str, boolean z) {
        z = (i & 8) != 0 ? false : z;
        this.trackName = str;
        this.logcat = z;
    }

    public final void log(String str) {
        String str2 = this.trackName;
        Trace.instantForTrack(4096L, str2, str);
        if (Intrinsics.areEqual(this.previousValue, str)) {
            return;
        }
        if (this.previousValue != null) {
            Trace.asyncTraceForTrackEnd(4096L, str2, 0);
        }
        Trace.asyncTraceForTrackBegin(4096L, str2, str, 0);
        if (this.logcat) {
            FragmentManagerViewModel$$ExternalSyntheticOutline0.m("newValue: ", str, str2);
        }
        this.previousValue = str;
    }
}
