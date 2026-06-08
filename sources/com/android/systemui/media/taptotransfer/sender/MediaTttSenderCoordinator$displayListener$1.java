package com.android.systemui.media.taptotransfer.sender;

import com.android.systemui.temporarydisplay.TemporaryViewDisplayController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaTttSenderCoordinator$displayListener$1 implements TemporaryViewDisplayController.Listener {
    public /* synthetic */ MediaTttSenderCoordinator this$0;

    @Override // com.android.systemui.temporarydisplay.TemporaryViewDisplayController.Listener
    public final void onInfoPermanentlyRemoved(String str, String str2) {
        this.this$0.removeIdFromStore(str, str2);
    }
}
