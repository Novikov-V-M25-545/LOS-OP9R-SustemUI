package com.android.systemui.keyguard.data.repository;

import android.util.Log;
import com.android.systemui.biometrics.AuthController;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1$callback$1 implements AuthController.Callback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public /* synthetic */ AuthController $authController;
    public /* synthetic */ int $selectedUserId;

    @Override // com.android.systemui.biometrics.AuthController.Callback
    public final void onEnrollmentsChanged(BiometricType biometricType, int i, boolean z) {
        if (biometricType == BiometricType.FACE) {
            ProducerScope producerScope = this.$$this$callbackFlow;
            AuthController authController = this.$authController;
            Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(Boolean.valueOf(authController.mFaceProps == null ? false : authController.mFaceEnrolledForUser.get(this.$selectedUserId)));
            if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                Log.e("BiometricsRepositoryImpl", "Failed to send Face enrollment changed - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
            }
        }
    }
}
