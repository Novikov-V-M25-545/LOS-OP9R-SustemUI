package com.android.systemui.screencapture.common.data.repository;

import com.android.systemui.shared.system.ActivityManagerWrapper;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCaptureThumbnailRepositoryImpl {
    public final ActivityManagerWrapper activityManager;
    public final CoroutineContext bgContext;

    public ScreenCaptureThumbnailRepositoryImpl(CoroutineContext coroutineContext, ActivityManagerWrapper activityManagerWrapper) {
        this.bgContext = coroutineContext;
        this.activityManager = activityManagerWrapper;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX INFO: renamed from: loadThumbnail-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m2539loadThumbnailgIAlus(int r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.screencapture.common.data.repository.ScreenCaptureThumbnailRepositoryImpl$loadThumbnail$1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.screencapture.common.data.repository.ScreenCaptureThumbnailRepositoryImpl$loadThumbnail$1 r0 = (com.android.systemui.screencapture.common.data.repository.ScreenCaptureThumbnailRepositoryImpl$loadThumbnail$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.common.data.repository.ScreenCaptureThumbnailRepositoryImpl$loadThumbnail$1 r0 = new com.android.systemui.screencapture.common.data.repository.ScreenCaptureThumbnailRepositoryImpl$loadThumbnail$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r6)
            goto L45
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.screencapture.common.data.repository.ScreenCaptureThumbnailRepositoryImpl$loadThumbnail$2 r6 = new com.android.systemui.screencapture.common.data.repository.ScreenCaptureThumbnailRepositoryImpl$loadThumbnail$2
            r2 = 0
            r6.<init>(r4, r5, r2)
            r0.I$0 = r5
            r0.label = r3
            kotlin.coroutines.CoroutineContext r4 = r4.bgContext
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r4, r6, r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            kotlin.Result r6 = (kotlin.Result) r6
            java.lang.Object r4 = r6.m2650unboximpl()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.common.data.repository.ScreenCaptureThumbnailRepositoryImpl.m2539loadThumbnailgIAlus(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
