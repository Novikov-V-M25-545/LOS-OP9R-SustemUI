package com.android.systemui.qrcodescanner.controller;

import android.provider.DeviceConfig;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QRCodeScannerController$$ExternalSyntheticLambda3 implements DeviceConfig.OnPropertiesChangedListener {
    public /* synthetic */ QRCodeScannerController f$0;

    public final void onPropertiesChanged(DeviceConfig.Properties properties) {
        QRCodeScannerController qRCodeScannerController = this.f$0;
        qRCodeScannerController.getClass();
        if ("systemui".equals(properties.getNamespace()) && properties.getKeyset().contains("default_qr_code_scanner")) {
            qRCodeScannerController.updateQRCodeScannerActivityDetails();
            qRCodeScannerController.updateQRCodeScannerPreferenceDetails(true);
        }
    }
}
