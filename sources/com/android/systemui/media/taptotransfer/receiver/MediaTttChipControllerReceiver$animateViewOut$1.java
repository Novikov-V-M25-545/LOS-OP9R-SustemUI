package com.android.systemui.media.taptotransfer.receiver;

import android.view.ViewGroup;
import com.android.systemui.temporarydisplay.TemporaryViewDisplayController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaTttChipControllerReceiver$animateViewOut$1 implements Runnable {
    public /* synthetic */ TemporaryViewDisplayController.AnonymousClass1 $onAnimationEnd;
    public /* synthetic */ ViewGroup $view;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.$view.isAttachedToWindow()) {
            this.$onAnimationEnd.run();
        }
    }
}
