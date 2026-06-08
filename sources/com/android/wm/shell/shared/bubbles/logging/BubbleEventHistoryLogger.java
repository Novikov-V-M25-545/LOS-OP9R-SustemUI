package com.android.wm.shell.shared.bubbles.logging;

import android.icu.text.SimpleDateFormat;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubbleEventHistoryLogger implements DebugLogger {
    static {
        new SimpleDateFormat("MM-dd HH:mm:ss.SSS", Locale.US);
    }

    public static /* synthetic */ void logEvent$default(BubbleEventHistoryLogger bubbleEventHistoryLogger, String str) {
        bubbleEventHistoryLogger.logEvent(str, null, System.currentTimeMillis());
    }

    @Override // com.android.wm.shell.shared.bubbles.logging.DebugLogger
    public final void d(String str, Object[] objArr) {
        logEvent$default(this, "d: " + TextUtils.formatSimple(str, Arrays.copyOf(objArr, objArr.length)));
    }

    public final synchronized void logEvent(String str, String str2, long j) {
    }

    @Override // com.android.wm.shell.shared.bubbles.logging.DebugLogger
    public final void v(String str, Object[] objArr) {
        logEvent$default(this, "v: " + TextUtils.formatSimple(str, Arrays.copyOf(objArr, objArr.length)));
    }

    @Override // com.android.wm.shell.shared.bubbles.logging.DebugLogger
    public final void w(String str, Object[] objArr) {
        logEvent$default(this, "w: " + TextUtils.formatSimple(str, Arrays.copyOf(objArr, objArr.length)));
    }

    public static /* synthetic */ void getRecentEvents$annotations() {
    }
}
