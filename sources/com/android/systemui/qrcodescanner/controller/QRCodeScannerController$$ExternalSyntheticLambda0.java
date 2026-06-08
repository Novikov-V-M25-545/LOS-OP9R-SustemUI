package com.android.systemui.qrcodescanner.controller;

import com.android.systemui.qrcodescanner.controller.QRCodeScannerController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QRCodeScannerController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((QRCodeScannerController) obj).updateQRCodeScannerActivityDetails();
                break;
            case 1:
                ((QRCodeScannerController) obj).updateQRCodeScannerPreferenceDetails(true);
                break;
            case 2:
                ((QRCodeScannerController) obj).updateQRCodeScannerActivityDetails();
                break;
            default:
                ((QRCodeScannerController.AnonymousClass1) obj).this$0.updateQRCodeScannerPreferenceDetails(false);
                break;
        }
    }
}
