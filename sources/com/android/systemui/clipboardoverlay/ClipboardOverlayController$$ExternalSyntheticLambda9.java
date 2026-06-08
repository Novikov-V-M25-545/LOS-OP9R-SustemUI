package com.android.systemui.clipboardoverlay;

import android.app.RemoteAction;
import android.content.Intent;
import com.android.systemui.clipboardoverlay.ClipboardOverlayController;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ClipboardOverlayController$$ExternalSyntheticLambda9 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ClipboardOverlayController f$0;

    public /* synthetic */ ClipboardOverlayController$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        ClipboardOverlayController clipboardOverlayController = this.f$0;
        switch (i) {
            case 0:
                clipboardOverlayController.getClass();
                clipboardOverlayController.finishWithSharedTransition(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_EDIT_TAPPED, (Intent) obj);
                break;
            default:
                ClipboardOverlayController.ClipboardLogger clipboardLogger = clipboardOverlayController.mClipboardLogger;
                clipboardLogger.mUiEventLogger.log(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_ACTION_SHOWN, 0, clipboardLogger.mClipSource);
                ClipboardOverlayView clipboardOverlayView = clipboardOverlayController.mView;
                ClipboardOverlayController$$ExternalSyntheticLambda12 clipboardOverlayController$$ExternalSyntheticLambda12 = new ClipboardOverlayController$$ExternalSyntheticLambda12(1);
                clipboardOverlayController$$ExternalSyntheticLambda12.f$0 = clipboardOverlayController;
                clipboardOverlayController$$ExternalSyntheticLambda12.f$1 = (RemoteAction) obj;
                VarHandle.storeStoreFence();
                clipboardOverlayView.post(clipboardOverlayController$$ExternalSyntheticLambda12);
                break;
        }
    }
}
