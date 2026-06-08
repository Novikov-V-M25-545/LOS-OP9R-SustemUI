package com.android.systemui.clipboardoverlay;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ClipboardOverlayView$$ExternalSyntheticLambda4 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ClipboardOverlayController f$0;

    public /* synthetic */ ClipboardOverlayView$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        ClipboardOverlayController clipboardOverlayController = this.f$0;
        switch (i) {
            case 0:
                int i2 = ClipboardOverlayView.$r8$clinit;
                IntentCreator intentCreator = clipboardOverlayController.mIntentCreator;
                int iOrdinal = clipboardOverlayController.mClipboardModel.type.ordinal();
                if (iOrdinal == 0) {
                    clipboardOverlayController.finish(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_EDIT_TAPPED, intentCreator.getTextEditorIntent(clipboardOverlayController.mContext));
                } else if (iOrdinal == 1) {
                    Uri uri = clipboardOverlayController.mClipboardModel.uri;
                    Context context = clipboardOverlayController.mContext;
                    ClipboardOverlayController$$ExternalSyntheticLambda9 clipboardOverlayController$$ExternalSyntheticLambda9 = new ClipboardOverlayController$$ExternalSyntheticLambda9(0);
                    clipboardOverlayController$$ExternalSyntheticLambda9.f$0 = clipboardOverlayController;
                    VarHandle.storeStoreFence();
                    intentCreator.getImageEditIntentAsync(uri, context, clipboardOverlayController$$ExternalSyntheticLambda9);
                } else {
                    Log.w("ClipboardOverlayCtrlr", "Got preview tapped callback for non-editable type " + clipboardOverlayController.mClipboardModel.type);
                }
                break;
            default:
                int i3 = ClipboardOverlayView.$r8$clinit;
                clipboardOverlayController.animateFromMinimized();
                break;
        }
    }
}
