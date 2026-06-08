package com.android.systemui.bluetooth.qsdialog;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel$special$$inlined$map$1;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface AudioSharingInteractor {
    Object audioSharingAvailable(SuspendLambda suspendLambda);

    Flow getAudioSourceStateUpdate();

    Object handleAudioSourceWhenReady(Continuation continuation);

    Flow isAudioSharingOn();

    Object isAvailableAudioSharingMediaBluetoothDevice(CachedBluetoothDevice cachedBluetoothDevice, AudioSharingDialogViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1 anonymousClass1);

    Object qsDialogImprovementAvailable(SuspendLambda suspendLambda);

    Object startAudioSharing(SuspendLambda suspendLambda);

    Object stopAudioSharing(Continuation continuation);

    Object switchActive(CachedBluetoothDevice cachedBluetoothDevice, Continuation continuation);
}
