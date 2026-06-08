package com.android.settingslib.volume.domain.interactor;

import com.android.settingslib.volume.shared.model.AudioStreamModel;
import com.android.settingslib.volume.shared.model.RingerMode;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class AudioVolumeInteractor$getAudioStream$1 extends SuspendLambda implements Function4 {
    /* synthetic */ int I$0;
    int I$1;
    /* synthetic */ Object L$0;
    Object L$1;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ AudioVolumeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioVolumeInteractor$getAudioStream$1(AudioVolumeInteractor audioVolumeInteractor, Continuation continuation) {
        super(4, continuation);
        this.this$0 = audioVolumeInteractor;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i = ((RingerMode) obj2).value;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        AudioVolumeInteractor$getAudioStream$1 audioVolumeInteractor$getAudioStream$1 = new AudioVolumeInteractor$getAudioStream$1(this.this$0, (Continuation) obj4);
        audioVolumeInteractor$getAudioStream$1.L$0 = (AudioStreamModel) obj;
        audioVolumeInteractor$getAudioStream$1.I$0 = i;
        audioVolumeInteractor$getAudioStream$1.Z$0 = zBooleanValue;
        return audioVolumeInteractor$getAudioStream$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0071 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.L$0
            com.android.settingslib.volume.shared.model.AudioStreamModel r0 = (com.android.settingslib.volume.shared.model.AudioStreamModel) r0
            int r1 = r9.I$0
            boolean r2 = r9.Z$0
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r9.label
            r5 = 1
            if (r4 == 0) goto L22
            if (r4 != r5) goto L1a
            java.lang.Object r9 = r9.L$1
            r0 = r9
            com.android.settingslib.volume.shared.model.AudioStreamModel r0 = (com.android.settingslib.volume.shared.model.AudioStreamModel) r0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L72
        L1a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L22:
            kotlin.ResultKt.throwOnFailure(r10)
            com.android.settingslib.volume.domain.interactor.AudioVolumeInteractor r10 = r9.this$0
            r4 = 0
            r9.L$0 = r4
            r9.L$1 = r0
            r9.I$0 = r1
            r9.Z$0 = r2
            r4 = 0
            r9.I$1 = r4
            r9.label = r5
            if (r2 == 0) goto L43
            com.android.settingslib.volume.data.repository.AudioRepository r10 = r10.audioRepository
            int r1 = r0.audioStream
            com.android.settingslib.volume.data.repository.AudioRepositoryImpl r10 = (com.android.settingslib.volume.data.repository.AudioRepositoryImpl) r10
            java.lang.Object r9 = r10.m910getLastAudibleVolumeVrMivd8(r1, r9)
        L41:
            r10 = r9
            goto L6f
        L43:
            r10.getClass()
            int r9 = r0.audioStream
            int r10 = r0.minVolume
            boolean r2 = r0.isMuted
            r4 = 5
            r6 = 2
            if (r9 == r6) goto L52
            if (r9 != r4) goto L60
        L52:
            if (r1 != r5) goto L60
            if (r9 == r6) goto L5a
            if (r9 != r4) goto L68
            if (r2 == 0) goto L68
        L5a:
            java.lang.Integer r9 = new java.lang.Integer
            r9.<init>(r10)
            goto L41
        L60:
            if (r2 == 0) goto L68
            java.lang.Integer r9 = new java.lang.Integer
            r9.<init>(r10)
            goto L41
        L68:
            int r9 = r0.volume
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r9)
        L6f:
            if (r10 != r3) goto L72
            return r3
        L72:
            java.lang.Number r10 = (java.lang.Number) r10
            int r3 = r10.intValue()
            int r2 = r0.audioStream
            int r4 = r0.minVolume
            int r5 = r0.maxVolume
            boolean r6 = r0.isAffectedByMute
            boolean r7 = r0.isAffectedByRingerMode
            boolean r8 = r0.isMuted
            com.android.settingslib.volume.shared.model.AudioStreamModel r1 = new com.android.settingslib.volume.shared.model.AudioStreamModel
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.volume.domain.interactor.AudioVolumeInteractor$getAudioStream$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
