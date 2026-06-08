package com.android.systemui.volume.panel.component.spatial.domain.interactor;

import android.media.AudioDeviceAttributes;
import com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioAvailabilityModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SpatialAudioComponentInteractor$isEnabled$2 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ SpatialAudioComponentInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpatialAudioComponentInteractor$isEnabled$2(SpatialAudioComponentInteractor spatialAudioComponentInteractor, Continuation continuation) {
        super(4, continuation);
        this.this$0 = spatialAudioComponentInteractor;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        SpatialAudioComponentInteractor$isEnabled$2 spatialAudioComponentInteractor$isEnabled$2 = new SpatialAudioComponentInteractor$isEnabled$2(this.this$0, (Continuation) obj4);
        spatialAudioComponentInteractor$isEnabled$2.L$0 = (AudioDeviceAttributes) obj2;
        spatialAudioComponentInteractor$isEnabled$2.L$1 = (SpatialAudioAvailabilityModel) obj3;
        return spatialAudioComponentInteractor$isEnabled$2.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0059, code lost:
    
        if (r8 == r2) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            r7 = this;
            java.lang.Object r0 = r7.L$0
            android.media.AudioDeviceAttributes r0 = (android.media.AudioDeviceAttributes) r0
            java.lang.Object r1 = r7.L$1
            com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioAvailabilityModel r1 = (com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioAvailabilityModel) r1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r7.label
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L25
            if (r3 == r5) goto L21
            if (r3 != r4) goto L19
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5c
        L19:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L21:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L41
        L25:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r8 = r1 instanceof com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioAvailabilityModel.Unavailable
            if (r8 == 0) goto L2d
            goto L6a
        L2d:
            if (r0 != 0) goto L30
            goto L6a
        L30:
            com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor r8 = r7.this$0
            com.android.settingslib.media.domain.interactor.SpatializerInteractor r8 = r8.spatializerInteractor
            r7.L$0 = r0
            r7.L$1 = r6
            r7.label = r5
            java.lang.Object r8 = r8.isSpatialAudioEnabled(r0, r7)
            if (r8 != r2) goto L41
            goto L5b
        L41:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L6a
            com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor r8 = r7.this$0
            com.android.settingslib.media.domain.interactor.SpatializerInteractor r8 = r8.spatializerInteractor
            r7.L$0 = r6
            r7.L$1 = r6
            r7.label = r4
            com.android.settingslib.media.data.repository.SpatializerRepositoryImpl r8 = r8.repository
            java.lang.Object r8 = r8.isHeadTrackingEnabled(r0, r7)
            if (r8 != r2) goto L5c
        L5b:
            return r2
        L5c:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r7 = r8.booleanValue()
            if (r7 == 0) goto L67
            com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel$HeadTrackingEnabled r7 = com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel.HeadTrackingEnabled.INSTANCE
            return r7
        L67:
            com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel$SpatialAudioEnabled$Companion r7 = com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel.SpatialAudioEnabled.Companion.$$INSTANCE
            return r7
        L6a:
            com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel$Disabled r7 = com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel.Disabled.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$isEnabled$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
