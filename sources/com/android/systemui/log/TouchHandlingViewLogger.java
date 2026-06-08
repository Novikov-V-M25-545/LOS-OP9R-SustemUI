package com.android.systemui.log;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TouchHandlingViewLogger {
    public final LogBuffer logBuffer;
    public final String tag;

    public TouchHandlingViewLogger(LogBuffer logBuffer, String str) {
        this.logBuffer = logBuffer;
        this.tag = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TouchHandlingViewLogger)) {
            return false;
        }
        TouchHandlingViewLogger touchHandlingViewLogger = (TouchHandlingViewLogger) obj;
        return Intrinsics.areEqual(this.logBuffer, touchHandlingViewLogger.logBuffer) && Intrinsics.areEqual(this.tag, touchHandlingViewLogger.tag);
    }

    public final int hashCode() {
        return this.tag.hashCode() + (this.logBuffer.hashCode() * 31);
    }

    public final String toString() {
        return "TouchHandlingViewLogger(logBuffer=" + this.logBuffer + ", tag=" + this.tag + ")";
    }
}
