package com.android.app.tracing.coroutines;

import android.os.PerfettoTrace;
import android.os.Trace;
import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import com.android.systemui.coroutines.TracingKt$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.ThreadContextElement;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TraceContextElement extends CoroutineTraceName implements ThreadContextElement {
    public final AtomicInteger childCoroutineCount;
    public final int childDepth;
    public final TraceData contextTraceData;
    public int continuationCount;
    public int continuationId;
    public final String copyForChildTraceMessage;
    public final String coroutineTraceName;
    public final int currentId;
    public final boolean isRoot;
    public final String mergeForChildTraceMessage;
    public final TracingKt$$ExternalSyntheticLambda0 shouldIgnoreClassName;
    public final boolean usePerfettoSdk;
    public final boolean walkStackForDefaultNames;

    /* JADX WARN: Incorrect type for immutable var: ssa=java.lang.Integer, code=java.lang.String, for r12v0, types: [java.lang.Integer] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public TraceContextElement(java.lang.String r7, boolean r8, boolean r9, boolean r10, com.android.systemui.coroutines.TracingKt$$ExternalSyntheticLambda0 r11, java.lang.String r12, java.lang.String r13, int r14) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.app.tracing.coroutines.TraceContextElement.<init>(java.lang.String, boolean, boolean, boolean, com.android.systemui.coroutines.TracingKt$$ExternalSyntheticLambda0, java.lang.Integer, java.lang.String, int):void");
    }

    public final TraceContextElement copyForChild() {
        try {
            Trace.traceBegin(4096L, this.copyForChildTraceMessage);
            TraceContextElement traceContextElementCreateChildContext = createChildContext(this.isRoot ? this.name : null);
            Trace.traceEnd(4096L);
            return traceContextElementCreateChildContext;
        } catch (Throwable th) {
            Trace.traceEnd(4096L);
            throw th;
        }
    }

    public final TraceContextElement createChildContext(String str) {
        String str2;
        TracingKt$$ExternalSyntheticLambda0 tracingKt$$ExternalSyntheticLambda0 = this.shouldIgnoreClassName;
        if (str == null && this.walkStackForDefaultNames) {
            TraceDataThreadLocal traceDataThreadLocal = TraceContextElementKt.traceThreadLocal;
            Trace.traceBegin(4096L, "walkStackForClassName");
            try {
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                ref$ObjectRef.element = "";
                StackWalker stackWalker = StackWalker.getInstance();
                TraceContextElementKt$walkStackForClassName$1 traceContextElementKt$walkStackForClassName$1 = new TraceContextElementKt$walkStackForClassName$1();
                traceContextElementKt$walkStackForClassName$1.$additionalDropPredicate = tracingKt$$ExternalSyntheticLambda0;
                traceContextElementKt$walkStackForClassName$1.$frame = ref$ObjectRef;
                VarHandle.storeStoreFence();
                stackWalker.walk(traceContextElementKt$walkStackForClassName$1);
                str = (String) ref$ObjectRef.element;
            } catch (Exception unused) {
                str = "";
            } finally {
                Trace.traceEnd(4096L);
            }
        } else if (str == null) {
            str = "";
        }
        boolean z = this.continuationCount >= 0;
        Integer numValueOf = Integer.valueOf(this.currentId);
        AtomicInteger atomicInteger = this.childCoroutineCount;
        if (atomicInteger != null) {
            int iIncrementAndGet = atomicInteger.incrementAndGet();
            str2 = (this.isRoot ? "" : TextUndoManager$$ExternalSyntheticOutline0.m(this.coroutineTraceName, ":")) + iIncrementAndGet + "^";
        } else {
            str2 = null;
        }
        return new TraceContextElement(str, false, z, this.walkStackForDefaultNames, tracingKt$$ExternalSyntheticLambda0, numValueOf, str2, this.childDepth);
    }

    @Override // kotlinx.coroutines.ThreadContextElement
    public final void restoreThreadContext(Object obj) {
        TraceData traceData = (TraceData) obj;
        TraceStorage traceStorage = (TraceStorage) TraceContextElementKt.traceThreadLocal.get();
        if (traceStorage == null || traceStorage.data == traceData) {
            return;
        }
        traceStorage.data = traceData;
        int i = traceStorage.contIndex;
        traceStorage.contIndex = i - 1;
        int iIntValue = 0;
        if (i >= 0 && traceStorage.openSliceCount.length > i) {
            if (Trace.isTagEnabled(4096L)) {
                byte b = traceStorage.openSliceCount[i];
                for (int i2 = 0; i2 < b; i2++) {
                    Trace.traceEnd(4096L);
                }
            }
            int[] iArr = traceStorage.continuationIds;
            if (iArr != null) {
                Integer numValueOf = i < iArr.length ? Integer.valueOf(iArr[i]) : null;
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                }
            }
        }
        if (this.usePerfettoSdk) {
            PerfettoTrace.end(PerfettoTraceConfig.COROUTINE_CATEGORY).setFlow(iIntValue).emit();
        } else {
            Trace.traceEnd(4096L);
        }
    }

    @Override // kotlinx.coroutines.ThreadContextElement
    public final Object updateThreadContext(CoroutineContext coroutineContext) {
        int[] iArr;
        TraceStorage traceStorage = (TraceStorage) TraceContextElementKt.traceThreadLocal.get();
        int[] iArr2 = null;
        if (traceStorage == null) {
            return null;
        }
        TraceData traceData = traceStorage.data;
        TraceData traceData2 = this.contextTraceData;
        if (traceData != traceData2) {
            boolean z = this.usePerfettoSdk;
            String str = this.coroutineTraceName;
            if (z) {
                PerfettoTrace.Category category = PerfettoTraceConfig.COROUTINE_CATEGORY;
                int i = this.continuationCount;
                PerfettoTrace.begin(category, str + (i < 0 ? "" : Integer.valueOf(i))).setTerminatingFlow(this.continuationId).emit();
                this.continuationId = ThreadLocalRandom.current().nextInt(1, Integer.MAX_VALUE);
            } else {
                Trace.traceBegin(4096L, str);
            }
            int i2 = this.continuationCount;
            if (i2 >= 0) {
                this.continuationCount = i2 + 1;
            }
            int i3 = this.continuationId;
            traceStorage.data = traceData2;
            int i4 = traceStorage.contIndex + 1;
            traceStorage.contIndex = i4;
            if (i4 >= 0 && 512 > i4) {
                int length = traceStorage.openSliceCount.length;
                byte b = 0;
                if (i4 >= length) {
                    int iMax = Math.max(length * 2, 512);
                    byte[] bArr = new byte[iMax];
                    ArraysKt.copyInto$default(traceStorage.openSliceCount, bArr, 0, 0, 14);
                    traceStorage.openSliceCount = bArr;
                    int[] iArr3 = traceStorage.continuationIds;
                    if (iArr3 != null) {
                        iArr2 = new int[iMax];
                        ArraysKt.copyInto$default(0, 0, 14, iArr3, iArr2);
                    }
                    traceStorage.continuationIds = iArr2;
                }
                byte[] bArr2 = traceStorage.openSliceCount;
                TraceData traceData3 = traceStorage.data;
                if (traceData3 != null && Trace.isTagEnabled(4096L)) {
                    traceData3.strictModeCheck();
                    ArrayDeque arrayDeque = traceData3.slices;
                    if (arrayDeque != null) {
                        Iterator itDescendingIterator = arrayDeque.descendingIterator();
                        while (itDescendingIterator.hasNext()) {
                            String str2 = (String) itDescendingIterator.next();
                            str2.getClass();
                            Trace.traceBegin(4096L, str2);
                            b = (byte) (b + 1);
                        }
                    }
                }
                bArr2[i4] = b;
                if (i3 > 0 && (iArr = traceStorage.continuationIds) != null) {
                    iArr[i4] = i3;
                }
            }
        }
        return traceData;
    }
}
