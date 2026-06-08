package com.android.systemui.camera.data.repository;

import android.hardware.SensorPrivacyManager;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CameraSensorPrivacyRepositoryKt$isEnabled$1$privacyCallback$1 implements SensorPrivacyManager.OnSensorPrivacyChangedListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    public final void onSensorPrivacyChanged(int i, boolean z) {
        if (i == 2) {
            ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(Boolean.valueOf(z));
        }
    }
}
