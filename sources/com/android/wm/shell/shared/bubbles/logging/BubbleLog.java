package com.android.wm.shell.shared.bubbles.logging;

import android.util.Log;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BubbleLog {
    public static final List loggers;

    static {
        BubbleEventHistoryLogger bubbleEventHistoryLogger = new BubbleEventHistoryLogger();
        new ArrayList();
        VarHandle.storeStoreFence();
        loggers = CollectionsKt__CollectionsKt.mutableListOf(bubbleEventHistoryLogger);
    }

    public static void d$default(int i, String str, Object[] objArr) {
        if ((i & 2) != 0) {
            objArr = new Object[0];
        }
        for (DebugLogger debugLogger : loggers) {
            try {
                debugLogger.d(str, Arrays.copyOf(objArr, objArr.length));
            } catch (Exception e) {
                Log.e("BubbleLog", "Exception while logging for " + debugLogger, e);
            }
        }
    }

    public static void v$default(int i, String str, Object[] objArr) {
        if ((i & 2) != 0) {
            objArr = new Object[0];
        }
        for (DebugLogger debugLogger : loggers) {
            try {
                debugLogger.v(str, Arrays.copyOf(objArr, objArr.length));
            } catch (Exception e) {
                Log.e("BubbleLog", "Exception while logging for " + debugLogger, e);
            }
        }
    }

    public static void w$default(int i, String str, Object[] objArr) {
        if ((i & 2) != 0) {
            objArr = new Object[0];
        }
        for (DebugLogger debugLogger : loggers) {
            try {
                debugLogger.w(str, Arrays.copyOf(objArr, objArr.length));
            } catch (Exception e) {
                Log.e("BubbleLog", "Exception while logging for " + debugLogger, e);
            }
        }
    }

    public static /* synthetic */ void getLoggers$annotations() {
    }
}
