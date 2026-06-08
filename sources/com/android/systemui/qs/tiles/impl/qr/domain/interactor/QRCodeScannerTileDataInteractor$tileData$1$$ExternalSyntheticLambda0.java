package com.android.systemui.qs.tiles.impl.qr.domain.interactor;

import com.android.systemui.qrcodescanner.controller.QRCodeScannerController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QRCodeScannerTileDataInteractor$tileData$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ QRCodeScannerTileDataInteractor f$0;
    public /* synthetic */ QRCodeScannerTileDataInteractor$tileData$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        QRCodeScannerTileDataInteractor qRCodeScannerTileDataInteractor = this.f$0;
        qRCodeScannerTileDataInteractor.qrController.removeCallback((QRCodeScannerController.Callback) this.f$1);
        qRCodeScannerTileDataInteractor.qrController.unregisterQRCodeScannerChangeObservers(0);
        return Unit.INSTANCE;
    }
}
