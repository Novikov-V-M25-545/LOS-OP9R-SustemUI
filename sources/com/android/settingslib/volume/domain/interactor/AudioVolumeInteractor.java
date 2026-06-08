package com.android.settingslib.volume.domain.interactor;

import com.android.settingslib.notification.domain.interactor.NotificationsSoundPolicyInteractor;
import com.android.settingslib.volume.data.repository.AudioRepository;
import com.android.settingslib.volume.data.repository.AudioRepositoryImpl;
import com.android.settingslib.volume.shared.model.AudioStream;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AudioVolumeInteractor {
    public AudioRepository audioRepository;
    public NotificationsSoundPolicyInteractor notificationsSoundPolicyInteractor;

    /* JADX INFO: renamed from: canChangeVolume-tLTdkI8, reason: not valid java name */
    public final Flow m914canChangeVolumetLTdkI8(int i) {
        NotificationsSoundPolicyInteractor notificationsSoundPolicyInteractor = this.notificationsSoundPolicyInteractor;
        if (i != 5) {
            FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1M905isZenMutedtLTdkI8 = notificationsSoundPolicyInteractor.m905isZenMutedtLTdkI8(i);
            AudioVolumeInteractor$canChangeVolumetLTdkI8$$inlined$map$1 audioVolumeInteractor$canChangeVolumetLTdkI8$$inlined$map$1 = new AudioVolumeInteractor$canChangeVolumetLTdkI8$$inlined$map$1(1);
            audioVolumeInteractor$canChangeVolumetLTdkI8$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1M905isZenMutedtLTdkI8;
            VarHandle.storeStoreFence();
            return audioVolumeInteractor$canChangeVolumetLTdkI8$$inlined$map$1;
        }
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1M905isZenMutedtLTdkI82 = notificationsSoundPolicyInteractor.m905isZenMutedtLTdkI8(i);
        AudioStream.m920constructorimpl(2);
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1M915getAudioStreamtLTdkI8 = m915getAudioStreamtLTdkI8(2);
        AudioVolumeInteractor$canChangeVolumetLTdkI8$$inlined$map$1 audioVolumeInteractor$canChangeVolumetLTdkI8$$inlined$map$12 = new AudioVolumeInteractor$canChangeVolumetLTdkI8$$inlined$map$1(0);
        audioVolumeInteractor$canChangeVolumetLTdkI8$$inlined$map$12.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1M915getAudioStreamtLTdkI8;
        VarHandle.storeStoreFence();
        return FlowKt.flowCombine(flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1M905isZenMutedtLTdkI82, audioVolumeInteractor$canChangeVolumetLTdkI8$$inlined$map$12, new AudioVolumeInteractor$canChangeVolume$2(3, null));
    }

    /* JADX INFO: renamed from: getAudioStream-tLTdkI8, reason: not valid java name */
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 m915getAudioStreamtLTdkI8(int i) {
        AudioRepositoryImpl audioRepositoryImpl = (AudioRepositoryImpl) this.audioRepository;
        return FlowKt.combine(audioRepositoryImpl.m909getAudioStreamtLTdkI8(i), audioRepositoryImpl.ringerMode, this.notificationsSoundPolicyInteractor.m905isZenMutedtLTdkI8(i), new AudioVolumeInteractor$getAudioStream$1(this, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ec A[PHI: r0 r13 r14 r15
  0x00ec: PHI (r0v4 int) = (r0v3 int), (r0v8 int) binds: [B:46:0x00e9, B:19:0x0048] A[DONT_GENERATE, DONT_INLINE]
  0x00ec: PHI (r13v7 boolean) = (r13v6 boolean), (r13v12 boolean) binds: [B:46:0x00e9, B:19:0x0048] A[DONT_GENERATE, DONT_INLINE]
  0x00ec: PHI (r14v16 java.lang.Object) = (r14v15 java.lang.Object), (r14v1 java.lang.Object) binds: [B:46:0x00e9, B:19:0x0048] A[DONT_GENERATE, DONT_INLINE]
  0x00ec: PHI (r15v7 boolean) = (r15v6 boolean), (r15v12 boolean) binds: [B:46:0x00e9, B:19:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX INFO: renamed from: setMuted-ZdW0WiI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m916setMutedZdW0WiI(int r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14, boolean r15) {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.volume.domain.interactor.AudioVolumeInteractor.m916setMutedZdW0WiI(int, kotlin.coroutines.jvm.internal.ContinuationImpl, boolean):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX INFO: renamed from: setVolume-ZdW0WiI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m917setVolumeZdW0WiI(int r10, int r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof com.android.settingslib.volume.domain.interactor.AudioVolumeInteractor$setVolume$1
            if (r0 == 0) goto L13
            r0 = r12
            com.android.settingslib.volume.domain.interactor.AudioVolumeInteractor$setVolume$1 r0 = (com.android.settingslib.volume.domain.interactor.AudioVolumeInteractor$setVolume$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.settingslib.volume.domain.interactor.AudioVolumeInteractor$setVolume$1 r0 = new com.android.settingslib.volume.domain.interactor.AudioVolumeInteractor$setVolume$1
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 4
            r4 = 3
            r5 = 2
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            r7 = 1
            if (r2 == 0) goto L54
            if (r2 == r7) goto L4c
            if (r2 == r5) goto L3e
            if (r2 == r4) goto L2e
            if (r2 != r3) goto L36
        L2e:
            java.lang.Object r9 = r0.L$0
            com.android.settingslib.volume.shared.model.AudioStreamModel r9 = (com.android.settingslib.volume.shared.model.AudioStreamModel) r9
            kotlin.ResultKt.throwOnFailure(r12)
            return r6
        L36:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3e:
            int r10 = r0.I$2
            int r11 = r0.I$1
            int r2 = r0.I$0
            java.lang.Object r5 = r0.L$0
            com.android.settingslib.volume.shared.model.AudioStreamModel r5 = (com.android.settingslib.volume.shared.model.AudioStreamModel) r5
            kotlin.ResultKt.throwOnFailure(r12)
            goto L87
        L4c:
            int r11 = r0.I$1
            int r10 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r12)
            goto L68
        L54:
            kotlin.ResultKt.throwOnFailure(r12)
            kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 r12 = r9.m915getAudioStreamtLTdkI8(r10)
            r0.I$0 = r10
            r0.I$1 = r11
            r0.label = r7
            java.lang.Object r12 = kotlinx.coroutines.flow.FlowKt.first(r0, r12)
            if (r12 != r1) goto L68
            goto Lb2
        L68:
            com.android.settingslib.volume.shared.model.AudioStreamModel r12 = (com.android.settingslib.volume.shared.model.AudioStreamModel) r12
            int r2 = r12.volume
            if (r11 == r2) goto Lb3
            com.android.settingslib.volume.data.repository.AudioRepository r8 = r9.audioRepository
            r0.L$0 = r12
            r0.I$0 = r10
            r0.I$1 = r11
            r0.I$2 = r2
            r0.label = r5
            com.android.settingslib.volume.data.repository.AudioRepositoryImpl r8 = (com.android.settingslib.volume.data.repository.AudioRepositoryImpl) r8
            java.lang.Object r5 = r8.m913setVolumeZdW0WiI(r10, r11, r0)
            if (r5 != r1) goto L83
            goto Lb2
        L83:
            r5 = r2
            r2 = r10
            r10 = r5
            r5 = r12
        L87:
            int r12 = r5.minVolume
            r5 = 0
            if (r11 != r12) goto L9d
            r0.L$0 = r5
            r0.I$0 = r2
            r0.I$1 = r11
            r0.I$2 = r10
            r0.label = r4
            java.lang.Object r9 = r9.m916setMutedZdW0WiI(r2, r0, r7)
            if (r9 != r1) goto Lb3
            goto Lb2
        L9d:
            if (r10 != r12) goto Lb3
            if (r11 <= r12) goto Lb3
            r0.L$0 = r5
            r0.I$0 = r2
            r0.I$1 = r11
            r0.I$2 = r10
            r0.label = r3
            r10 = 0
            java.lang.Object r9 = r9.m916setMutedZdW0WiI(r2, r0, r10)
            if (r9 != r1) goto Lb3
        Lb2:
            return r1
        Lb3:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.volume.domain.interactor.AudioVolumeInteractor.m917setVolumeZdW0WiI(int, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
