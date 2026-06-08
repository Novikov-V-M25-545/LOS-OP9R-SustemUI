package com.android.systemui.keyguard.data.quickaffordance;

import com.android.systemui.qrcodescanner.controller.QRCodeScannerController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class QrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ QrCodeScannerKeyguardQuickAffordanceConfig f$0;
    public /* synthetic */ QrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        QrCodeScannerKeyguardQuickAffordanceConfig qrCodeScannerKeyguardQuickAffordanceConfig = this.f$0;
        QrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$callback$1 qrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$callback$1 = this.f$1;
        qrCodeScannerKeyguardQuickAffordanceConfig.controller.unregisterQRCodeScannerChangeObservers(0, 1);
        qrCodeScannerKeyguardQuickAffordanceConfig.controller.removeCallback((QRCodeScannerController.Callback) qrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$callback$1);
        return Unit.INSTANCE;
    }
}
