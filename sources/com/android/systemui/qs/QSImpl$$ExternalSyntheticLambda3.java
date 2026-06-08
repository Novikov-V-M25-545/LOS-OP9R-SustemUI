package com.android.systemui.qs;

import com.android.systemui.util.animation.UniqueObjectHostView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSImpl$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ QSImpl f$0;

    @Override // java.lang.Runnable
    public final void run() {
        QSImpl qSImpl = this.f$0;
        UniqueObjectHostView uniqueObjectHostView = qSImpl.mQSPanelController.mMediaHost.hostView;
        if (uniqueObjectHostView == null) {
            uniqueObjectHostView = null;
        }
        uniqueObjectHostView.setAlpha(1.0f);
        qSImpl.mQSAnimator.mNeedsAnimatorUpdate = true;
    }
}
