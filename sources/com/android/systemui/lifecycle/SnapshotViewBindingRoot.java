package com.android.systemui.lifecycle;

import android.os.Handler;
import android.view.Choreographer;
import androidx.collection.MutableScatterSet;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SnapshotViewBindingRoot {
    public Choreographer choreographer;
    public SnapshotViewBindingRoot$frameCallback$1 frameCallback;
    public Handler handler;
    public MutableScatterSet invalidatedBindings;
    public boolean isFrameScheduled;
    public SnapshotStateObserver observer;
    public SnapshotViewBindingRoot$$ExternalSyntheticLambda0 onBindingChanged;

    /* JADX WARN: Removed duplicated region for block: B:31:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void access$bindInvalidatedBindings(com.android.systemui.lifecycle.SnapshotViewBindingRoot r18) {
        /*
            r0 = r18
            androidx.compose.runtime.snapshots.Snapshot r1 = androidx.compose.runtime.snapshots.SnapshotKt.currentSnapshot()
            boolean r2 = r1 instanceof androidx.compose.runtime.snapshots.MutableSnapshot
            r3 = 0
            if (r2 == 0) goto Le
            androidx.compose.runtime.snapshots.MutableSnapshot r1 = (androidx.compose.runtime.snapshots.MutableSnapshot) r1
            goto Lf
        Le:
            r1 = r3
        Lf:
            if (r1 == 0) goto L97
            androidx.compose.runtime.snapshots.MutableSnapshot r1 = r1.takeNestedMutableSnapshot(r3, r3)
            if (r1 == 0) goto L97
            androidx.compose.runtime.snapshots.Snapshot r2 = r1.makeCurrent()     // Catch: java.lang.Throwable -> L8b
            androidx.collection.MutableScatterSet r3 = r0.invalidatedBindings     // Catch: java.lang.Throwable -> L62
            java.lang.Object[] r4 = r3.elements     // Catch: java.lang.Throwable -> L62
            long[] r5 = r3.metadata     // Catch: java.lang.Throwable -> L62
            int r6 = r5.length     // Catch: java.lang.Throwable -> L62
            int r6 = r6 + (-2)
            if (r6 < 0) goto L7d
            r8 = 0
        L27:
            r9 = r5[r8]     // Catch: java.lang.Throwable -> L62
            long r11 = ~r9     // Catch: java.lang.Throwable -> L62
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L76
            int r11 = r8 - r6
            int r11 = ~r11     // Catch: java.lang.Throwable -> L62
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = 0
        L41:
            if (r13 >= r11) goto L73
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L68
            int r14 = r8 << 3
            int r14 = r14 + r13
            r15 = r4[r14]     // Catch: java.lang.Throwable -> L62
            com.android.systemui.lifecycle.SnapshotViewBinding r15 = (com.android.systemui.lifecycle.SnapshotViewBinding) r15     // Catch: java.lang.Throwable -> L62
            androidx.compose.runtime.snapshots.SnapshotStateObserver r7 = r0.observer     // Catch: java.lang.Throwable -> L64
            r17 = r12
            com.android.systemui.lifecycle.SnapshotViewBindingRoot$$ExternalSyntheticLambda0 r12 = r0.onBindingChanged     // Catch: java.lang.Throwable -> L64
            kotlin.jvm.functions.Function0 r0 = r15.performBind     // Catch: java.lang.Throwable -> L64
            r7.observeReads(r15, r12, r0)     // Catch: java.lang.Throwable -> L64
            r3.removeElementAt(r14)     // Catch: java.lang.Throwable -> L62
            goto L6a
        L62:
            r0 = move-exception
            goto L8d
        L64:
            r0 = move-exception
            com.android.systemui.lifecycle.SnapshotViewBindingKt$$ExternalSyntheticLambda0 r3 = r15.onError     // Catch: java.lang.Throwable -> L62
            throw r0     // Catch: java.lang.Throwable -> L62
        L68:
            r17 = r12
        L6a:
            long r9 = r9 >> r17
            int r13 = r13 + 1
            r0 = r18
            r12 = r17
            goto L41
        L73:
            r0 = r12
            if (r11 != r0) goto L7d
        L76:
            if (r8 == r6) goto L7d
            int r8 = r8 + 1
            r0 = r18
            goto L27
        L7d:
            androidx.compose.runtime.snapshots.Snapshot.restoreCurrent(r2)     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.SnapshotApplyResult r0 = r1.apply()
            r0.check()
            r1.dispose()
            return
        L8b:
            r0 = move-exception
            goto L91
        L8d:
            androidx.compose.runtime.snapshots.Snapshot.restoreCurrent(r2)     // Catch: java.lang.Throwable -> L8b
            throw r0     // Catch: java.lang.Throwable -> L8b
        L91:
            throw r0     // Catch: java.lang.Throwable -> L92
        L92:
            r0 = move-exception
            r1.dispose()
            throw r0
        L97:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Cannot create a mutable snapshot of an read-only snapshot"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.lifecycle.SnapshotViewBindingRoot.access$bindInvalidatedBindings(com.android.systemui.lifecycle.SnapshotViewBindingRoot):void");
    }
}
