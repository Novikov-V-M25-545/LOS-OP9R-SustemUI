package com.android.settingslib.media.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.settingslib.media.data.repository.SpatializerRepositoryImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SpatializerInteractor {
    public SpatializerRepositoryImpl repository;

    /* JADX INFO: renamed from: com.android.settingslib.media.domain.interactor.SpatializerInteractor$isSpatialAudioEnabled$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return SpatializerInteractor.this.isSpatialAudioEnabled(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object isSpatialAudioEnabled(android.media.AudioDeviceAttributes r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.settingslib.media.domain.interactor.SpatializerInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.settingslib.media.domain.interactor.SpatializerInteractor$isSpatialAudioEnabled$1 r0 = (com.android.settingslib.media.domain.interactor.SpatializerInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.settingslib.media.domain.interactor.SpatializerInteractor$isSpatialAudioEnabled$1 r0 = new com.android.settingslib.media.domain.interactor.SpatializerInteractor$isSpatialAudioEnabled$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            java.lang.Object r4 = r0.L$0
            r5 = r4
            android.media.AudioDeviceAttributes r5 = (android.media.AudioDeviceAttributes) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L44
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.settingslib.media.data.repository.SpatializerRepositoryImpl r4 = r4.repository
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.getSpatialAudioCompatibleDevices(r0)
            if (r6 != r1) goto L44
            return r1
        L44:
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r4 = r6.contains(r5)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.media.domain.interactor.SpatializerInteractor.isSpatialAudioEnabled(android.media.AudioDeviceAttributes, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
