package com.android.systemui.bluetooth.qsdialog;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel$special$$inlined$map$1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.flow.EmptyFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AudioSharingInteractorEmptyImpl implements AudioSharingInteractor {
    public final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 isAudioSharingOn = FlowKt.flowOf(Boolean.FALSE);
    public final EmptyFlow audioSourceStateUpdate = EmptyFlow.INSTANCE;

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public final Object audioSharingAvailable(SuspendLambda suspendLambda) {
        return Boolean.FALSE;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public final Flow getAudioSourceStateUpdate() {
        return this.audioSourceStateUpdate;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public final Object handleAudioSourceWhenReady(Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public final Flow isAudioSharingOn() {
        return this.isAudioSharingOn;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public final Object isAvailableAudioSharingMediaBluetoothDevice(CachedBluetoothDevice cachedBluetoothDevice, AudioSharingDialogViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1 anonymousClass1) {
        return Boolean.FALSE;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public final Object qsDialogImprovementAvailable(SuspendLambda suspendLambda) {
        return Boolean.FALSE;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public final Object startAudioSharing(SuspendLambda suspendLambda) {
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public final Object stopAudioSharing(Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public final Object switchActive(CachedBluetoothDevice cachedBluetoothDevice, Continuation continuation) {
        return Unit.INSTANCE;
    }
}
