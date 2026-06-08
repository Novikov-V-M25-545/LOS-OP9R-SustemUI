package com.android.systemui.clipboardoverlay;

import com.android.systemui.clipboardoverlay.ClipboardOverlayController;
import com.android.systemui.screenshot.TimeoutHandler;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ClipboardOverlayController$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((TimeoutHandler) obj).resetTimeout();
                break;
            default:
                ((ClipboardOverlayController.AnonymousClass4) obj).this$0.animateIn();
                break;
        }
    }
}
