package com.android.settingslib.volume.data.repository;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import kotlin.Unit;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AudioRepositoryImpl$communicationDevice$1$listener$1 implements AudioManager.OnCommunicationDeviceChangedListener {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    @Override // android.media.AudioManager.OnCommunicationDeviceChangedListener
    public final void onCommunicationDeviceChanged(AudioDeviceInfo audioDeviceInfo) {
        ((ProducerCoroutine) this.$$this$callbackFlow).mo2676trySendJP2dKIU(Unit.INSTANCE);
    }
}
