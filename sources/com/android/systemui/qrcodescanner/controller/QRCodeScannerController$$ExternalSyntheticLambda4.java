package com.android.systemui.qrcodescanner.controller;

import android.database.ContentObserver;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QRCodeScannerController$$ExternalSyntheticLambda4 implements BiConsumer {
    public /* synthetic */ QRCodeScannerController f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        this.f$0.mSecureSettings.unregisterContentObserverSync((ContentObserver) obj2);
    }
}
