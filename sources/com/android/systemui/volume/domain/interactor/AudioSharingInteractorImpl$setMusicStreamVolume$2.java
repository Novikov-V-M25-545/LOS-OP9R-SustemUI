package com.android.systemui.volume.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class AudioSharingInteractorImpl$setMusicStreamVolume$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $volume;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ AudioSharingInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSharingInteractorImpl$setMusicStreamVolume$2(AudioSharingInteractorImpl audioSharingInteractorImpl, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = audioSharingInteractorImpl;
        this.$volume = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AudioSharingInteractorImpl$setMusicStreamVolume$2(this.this$0, this.$volume, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AudioSharingInteractorImpl$setMusicStreamVolume$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x005e, code lost:
    
        if (r1.m917setVolumeZdW0WiI(3, r6, r5) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L15
            java.lang.Object r5 = r5.L$0
            com.android.settingslib.volume.shared.model.AudioStreamModel r5 = (com.android.settingslib.volume.shared.model.AudioStreamModel) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L61
        L15:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1d:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L38
        L21:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.volume.domain.interactor.AudioSharingInteractorImpl r6 = r5.this$0
            com.android.settingslib.volume.domain.interactor.AudioVolumeInteractor r6 = r6.audioVolumeInteractor
            com.android.settingslib.volume.shared.model.AudioStream.m920constructorimpl(r2)
            kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 r6 = r6.m915getAudioStreamtLTdkI8(r2)
            r5.label = r4
            java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.first(r5, r6)
            if (r6 != r0) goto L38
            goto L60
        L38:
            com.android.settingslib.volume.shared.model.AudioStreamModel r6 = (com.android.settingslib.volume.shared.model.AudioStreamModel) r6
            int r1 = r5.$volume
            float r1 = (float) r1
            int r4 = r6.maxVolume
            int r6 = r6.minVolume
            int r4 = r4 - r6
            float r6 = (float) r4
            float r1 = r1 * r6
            r6 = 255(0xff, float:3.57E-43)
            float r6 = (float) r6
            float r1 = r1 / r6
            int r6 = java.lang.Math.round(r1)
            com.android.systemui.volume.domain.interactor.AudioSharingInteractorImpl r1 = r5.this$0
            com.android.settingslib.volume.domain.interactor.AudioVolumeInteractor r1 = r1.audioVolumeInteractor
            com.android.settingslib.volume.shared.model.AudioStream.m920constructorimpl(r2)
            r4 = 0
            r5.L$0 = r4
            r5.I$0 = r6
            r5.label = r3
            java.lang.Object r5 = r1.m917setVolumeZdW0WiI(r2, r6, r5)
            if (r5 != r0) goto L61
        L60:
            return r0
        L61:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.domain.interactor.AudioSharingInteractorImpl$setMusicStreamVolume$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
