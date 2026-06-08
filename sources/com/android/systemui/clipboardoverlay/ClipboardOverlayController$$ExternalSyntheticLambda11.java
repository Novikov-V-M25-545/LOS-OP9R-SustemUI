package com.android.systemui.clipboardoverlay;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ClipboardOverlayController$$ExternalSyntheticLambda11 implements Runnable {
    public /* synthetic */ ClipboardOverlayController f$0;
    public /* synthetic */ Bitmap f$1;
    public /* synthetic */ Runnable f$2;

    @Override // java.lang.Runnable
    public final void run() {
        ClipboardOverlayController clipboardOverlayController = this.f$0;
        Bitmap bitmap = this.f$1;
        Runnable runnable = this.f$2;
        ClipboardOverlayView clipboardOverlayView = clipboardOverlayController.mView;
        if (bitmap == null) {
            clipboardOverlayView.showDefaultTextPreview();
        } else {
            clipboardOverlayView.showImagePreview(bitmap);
        }
        runnable.run();
    }
}
