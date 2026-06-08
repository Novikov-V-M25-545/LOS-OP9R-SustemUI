package com.android.systemui.clipboardoverlay;

import android.graphics.Bitmap;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ClipboardOverlayController$$ExternalSyntheticLambda10 implements Consumer {
    public /* synthetic */ ClipboardOverlayController f$0;
    public /* synthetic */ Runnable f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ClipboardOverlayController clipboardOverlayController = this.f$0;
        Runnable runnable = this.f$1;
        ClipboardOverlayView clipboardOverlayView = clipboardOverlayController.mView;
        ClipboardOverlayController$$ExternalSyntheticLambda11 clipboardOverlayController$$ExternalSyntheticLambda11 = new ClipboardOverlayController$$ExternalSyntheticLambda11();
        clipboardOverlayController$$ExternalSyntheticLambda11.f$0 = clipboardOverlayController;
        clipboardOverlayController$$ExternalSyntheticLambda11.f$1 = (Bitmap) obj;
        clipboardOverlayController$$ExternalSyntheticLambda11.f$2 = runnable;
        VarHandle.storeStoreFence();
        clipboardOverlayView.post(clipboardOverlayController$$ExternalSyntheticLambda11);
    }
}
