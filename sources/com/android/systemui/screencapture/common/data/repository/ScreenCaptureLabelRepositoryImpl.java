package com.android.systemui.screencapture.common.data.repository;

import android.content.pm.PackageManager;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCaptureLabelRepositoryImpl {
    public final CoroutineContext bgContext;
    public final PackageManager packageManager;

    public ScreenCaptureLabelRepositoryImpl(CoroutineContext coroutineContext, PackageManager packageManager) {
        this.bgContext = coroutineContext;
        this.packageManager = packageManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX INFO: renamed from: loadLabel-BWLJW6A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m2538loadLabelBWLJW6A(android.content.ComponentName r11, int r12, boolean r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = r14 instanceof com.android.systemui.screencapture.common.data.repository.ScreenCaptureLabelRepositoryImpl$loadLabel$1
            if (r0 == 0) goto L13
            r0 = r14
            com.android.systemui.screencapture.common.data.repository.ScreenCaptureLabelRepositoryImpl$loadLabel$1 r0 = (com.android.systemui.screencapture.common.data.repository.ScreenCaptureLabelRepositoryImpl$loadLabel$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.common.data.repository.ScreenCaptureLabelRepositoryImpl$loadLabel$1 r0 = new com.android.systemui.screencapture.common.data.repository.ScreenCaptureLabelRepositoryImpl$loadLabel$1
            r0.<init>(r10, r14)
        L18:
            java.lang.Object r14 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r10 = r0.L$0
            android.content.ComponentName r10 = (android.content.ComponentName) r10
            kotlin.ResultKt.throwOnFailure(r14)
            goto L52
        L2b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L33:
            kotlin.ResultKt.throwOnFailure(r14)
            com.android.systemui.screencapture.common.data.repository.ScreenCaptureLabelRepositoryImpl$loadLabel$2 r4 = new com.android.systemui.screencapture.common.data.repository.ScreenCaptureLabelRepositoryImpl$loadLabel$2
            r9 = 0
            r5 = r10
            r6 = r11
            r7 = r12
            r8 = r13
            r4.<init>(r5, r6, r7, r8, r9)
            r10 = 0
            r0.L$0 = r10
            r0.I$0 = r7
            r0.Z$0 = r8
            r0.label = r3
            kotlin.coroutines.CoroutineContext r10 = r5.bgContext
            java.lang.Object r14 = kotlinx.coroutines.BuildersKt.withContext(r10, r4, r0)
            if (r14 != r1) goto L52
            return r1
        L52:
            kotlin.Result r14 = (kotlin.Result) r14
            java.lang.Object r10 = r14.m2650unboximpl()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.common.data.repository.ScreenCaptureLabelRepositoryImpl.m2538loadLabelBWLJW6A(android.content.ComponentName, int, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
