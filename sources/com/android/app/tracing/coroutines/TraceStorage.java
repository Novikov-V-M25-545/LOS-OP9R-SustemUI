package com.android.app.tracing.coroutines;

import android.os.Trace;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TraceStorage {
    public int contIndex;
    public int[] continuationIds;
    public TraceData data;
    public byte[] openSliceCount;

    public final void beginCoroutineTrace(String str) {
        TraceData traceData = this.data;
        if (traceData == null) {
            return;
        }
        traceData.strictModeCheck();
        if (traceData.slices == null) {
            traceData.slices = new ArrayDeque(4);
        }
        ArrayDeque arrayDeque = traceData.slices;
        if (arrayDeque == null) {
            arrayDeque = null;
        }
        arrayDeque.push(str);
        Trace.traceBegin(4096L, str);
        int i = this.contIndex;
        if (i >= 0) {
            byte[] bArr = this.openSliceCount;
            if (i < bArr.length) {
                bArr[i] = (byte) (bArr[i] + 1);
            }
        }
    }

    public final void endCoroutineTrace() {
        TraceData traceData = this.data;
        if (traceData != null) {
            traceData.strictModeCheck();
            ArrayDeque arrayDeque = traceData.slices;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                if (traceData.strictMode) {
                    throw new IllegalStateException("TraceData#endSpan called when there were no active trace sections in its scope.");
                }
                return;
            }
            ArrayDeque arrayDeque2 = traceData.slices;
            if (arrayDeque2 == null) {
                arrayDeque2 = null;
            }
            arrayDeque2.pop();
            Trace.traceEnd(4096L);
            int i = this.contIndex;
            if (i >= 0) {
                byte[] bArr = this.openSliceCount;
                if (i < bArr.length) {
                    bArr[i] = (byte) (bArr[i] - 1);
                }
            }
        }
    }
}
