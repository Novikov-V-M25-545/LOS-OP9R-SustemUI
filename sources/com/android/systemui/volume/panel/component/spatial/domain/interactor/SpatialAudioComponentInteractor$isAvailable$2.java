package com.android.systemui.volume.panel.component.spatial.domain.interactor;

import android.media.AudioDeviceAttributes;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SpatialAudioComponentInteractor$isAvailable$2 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SpatialAudioComponentInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpatialAudioComponentInteractor$isAvailable$2(SpatialAudioComponentInteractor spatialAudioComponentInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = spatialAudioComponentInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SpatialAudioComponentInteractor$isAvailable$2 spatialAudioComponentInteractor$isAvailable$2 = new SpatialAudioComponentInteractor$isAvailable$2(this.this$0, (Continuation) obj3);
        spatialAudioComponentInteractor$isAvailable$2.L$0 = (AudioDeviceAttributes) obj;
        return spatialAudioComponentInteractor$isAvailable$2.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        if (r6 == r1) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.L$0
            android.media.AudioDeviceAttributes r0 = (android.media.AudioDeviceAttributes) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r5.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L20
            if (r2 == r4) goto L1c
            if (r2 != r3) goto L14
            kotlin.ResultKt.throwOnFailure(r6)
            goto L51
        L14:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1c:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L37
        L20:
            kotlin.ResultKt.throwOnFailure(r6)
            if (r0 != 0) goto L26
            goto L5f
        L26:
            com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor r6 = r5.this$0
            com.android.settingslib.media.domain.interactor.SpatializerInteractor r6 = r6.spatializerInteractor
            r5.L$0 = r0
            r5.label = r4
            com.android.settingslib.media.data.repository.SpatializerRepositoryImpl r6 = r6.repository
            java.lang.Object r6 = r6.isSpatialAudioAvailableForDevice(r0, r5)
            if (r6 != r1) goto L37
            goto L50
        L37:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L5f
            com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor r6 = r5.this$0
            com.android.settingslib.media.domain.interactor.SpatializerInteractor r6 = r6.spatializerInteractor
            r2 = 0
            r5.L$0 = r2
            r5.label = r3
            com.android.settingslib.media.data.repository.SpatializerRepositoryImpl r6 = r6.repository
            java.lang.Object r6 = r6.isHeadTrackingAvailableForDevice(r0, r5)
            if (r6 != r1) goto L51
        L50:
            return r1
        L51:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            if (r5 == 0) goto L5c
            com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioAvailabilityModel$HeadTracking r5 = com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioAvailabilityModel.HeadTracking.INSTANCE
            return r5
        L5c:
            com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioAvailabilityModel$SpatialAudio$Companion r5 = com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioAvailabilityModel.SpatialAudio.Companion.$$INSTANCE
            return r5
        L5f:
            com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioAvailabilityModel$Unavailable r5 = com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioAvailabilityModel.Unavailable.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$isAvailable$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
