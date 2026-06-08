package com.android.systemui.qs.tiles.impl.qr.domain.interactor;

import android.content.Intent;
import com.android.systemui.qrcodescanner.controller.QRCodeScannerController;
import com.android.systemui.qs.tiles.impl.qr.domain.model.QRCodeScannerTileModel;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QRCodeScannerTileDataInteractor$tileData$1$callback$1 implements QRCodeScannerController.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ QRCodeScannerTileDataInteractor this$0;

    @Override // com.android.systemui.qrcodescanner.controller.QRCodeScannerController.Callback
    public final void onQRCodeScannerActivityChanged() {
        Object obj;
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        QRCodeScannerController qRCodeScannerController = this.this$0.qrController;
        Intent intent = qRCodeScannerController.mIntent;
        if (!qRCodeScannerController.isAbleToLaunchScannerActivity() || intent == null) {
            obj = QRCodeScannerTileModel.TemporarilyUnavailable.INSTANCE;
        } else {
            QRCodeScannerTileModel.Available available = new QRCodeScannerTileModel.Available();
            available.intent = intent;
            VarHandle.storeStoreFence();
            obj = available;
        }
        ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(obj);
    }
}
