package com.android.settingslib.volume.data.repository;

import android.media.AudioManager;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AudioRepositoryImpl$mode$1$listener$1 implements AudioManager.OnModeChangedListener {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    @Override // android.media.AudioManager.OnModeChangedListener
    public final void onModeChanged(int i) {
        ((ProducerCoroutine) this.$$this$callbackFlow).mo2676trySendJP2dKIU(Integer.valueOf(i));
    }
}
