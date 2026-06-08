package com.android.systemui.keyguard.data.quickaffordance;

import com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0;
import com.android.systemui.qrcodescanner.controller.QRCodeScannerController;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class QrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$callback$1 implements QRCodeScannerController.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ QrCodeScannerKeyguardQuickAffordanceConfig this$0;

    @Override // com.android.systemui.qrcodescanner.controller.QRCodeScannerController.Callback
    public final void onQRCodeScannerActivityChanged() {
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(QrCodeScannerKeyguardQuickAffordanceConfig.access$state(this.this$0));
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0.m("Failed to send ", "updated state", " - downstream canceled or failed.", "QrCodeScannerKeyguardQuickAffordanceConfig", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }

    @Override // com.android.systemui.qrcodescanner.controller.QRCodeScannerController.Callback
    public final void onQRCodeScannerPreferenceChanged() {
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(QrCodeScannerKeyguardQuickAffordanceConfig.access$state(this.this$0));
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0.m("Failed to send ", "updated state", " - downstream canceled or failed.", "QrCodeScannerKeyguardQuickAffordanceConfig", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }
}
