package com.android.systemui.volume.dialog.settings.ui.viewmodel;

import android.media.session.PlaybackState;
import com.android.systemui.volume.dialog.settings.ui.viewmodel.VolumeDialogSettingsButtonViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class VolumeDialogSettingsButtonViewModel$icon$2 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        VolumeDialogSettingsButtonViewModel$icon$2 volumeDialogSettingsButtonViewModel$icon$2 = new VolumeDialogSettingsButtonViewModel$icon$2(3, (Continuation) obj3);
        volumeDialogSettingsButtonViewModel$icon$2.L$0 = (VolumeDialogSettingsButtonViewModel.PlaybackStates) obj;
        volumeDialogSettingsButtonViewModel$icon$2.L$1 = (PlaybackState) obj2;
        return volumeDialogSettingsButtonViewModel$icon$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        VolumeDialogSettingsButtonViewModel.PlaybackStates playbackStates = (VolumeDialogSettingsButtonViewModel.PlaybackStates) this.L$0;
        PlaybackState playbackState = (PlaybackState) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        boolean zIsActive = playbackState != null ? playbackState.isActive() : false;
        return (playbackStates == null || playbackState == null || zIsActive != playbackState.isActive()) ? playbackStates != null ? new VolumeDialogSettingsButtonViewModel.PlaybackStates(Boolean.valueOf(playbackStates.isCurrentActive), zIsActive) : new VolumeDialogSettingsButtonViewModel.PlaybackStates(null, zIsActive) : playbackStates;
    }
}
