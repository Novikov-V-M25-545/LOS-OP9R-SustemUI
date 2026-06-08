package com.android.systemui.screencapture.common.domain.interactor;

import com.android.systemui.screencapture.common.data.repository.ScreenCaptureLabelRepositoryImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCaptureLabelInteractor {
    public final ScreenCaptureLabelRepositoryImpl repository;

    public ScreenCaptureLabelInteractor(ScreenCaptureLabelRepositoryImpl screenCaptureLabelRepositoryImpl) {
        this.repository = screenCaptureLabelRepositoryImpl;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX INFO: renamed from: loadLabel-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m2541loadLabelgIAlus(com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureLabelInteractor$loadLabel$1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureLabelInteractor$loadLabel$1 r0 = (com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureLabelInteractor$loadLabel$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureLabelInteractor$loadLabel$1 r0 = new com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureLabelInteractor$loadLabel$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r4 = r0.L$0
            com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask r4 = (com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask) r4
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.Result r6 = (kotlin.Result) r6
            java.lang.Object r4 = r6.m2650unboximpl()
            return r4
        L31:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L39:
            kotlin.ResultKt.throwOnFailure(r6)
            android.content.ComponentName r6 = r5.component
            if (r6 != 0) goto L4c
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Component cannot be null"
            r4.<init>(r5)
            kotlin.Result$Failure r4 = kotlin.ResultKt.createFailure(r4)
            return r4
        L4c:
            int r5 = r5.userId
            r2 = 0
            r0.L$0 = r2
            r0.label = r3
            com.android.systemui.screencapture.common.data.repository.ScreenCaptureLabelRepositoryImpl r4 = r4.repository
            java.lang.Object r4 = r4.m2538loadLabelBWLJW6A(r6, r5, r3, r0)
            if (r4 != r1) goto L5c
            return r1
        L5c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureLabelInteractor.m2541loadLabelgIAlus(com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
