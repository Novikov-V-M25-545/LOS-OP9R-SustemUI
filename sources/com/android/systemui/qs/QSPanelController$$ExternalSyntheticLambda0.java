package com.android.systemui.qs;

import android.view.View;
import com.android.systemui.qs.customize.QSCustomizerController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSPanelController$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ QSPanelController f$0;
    public /* synthetic */ View f$1;

    @Override // java.lang.Runnable
    public final void run() {
        QSPanelController qSPanelController = this.f$0;
        View view = this.f$1;
        QSCustomizerController qSCustomizerController = qSPanelController.mQsCustomizerController;
        if (qSCustomizerController.isCustomizing()) {
            return;
        }
        int[] locationOnScreen = view.getLocationOnScreen();
        qSCustomizerController.show((view.getWidth() / 2) + locationOnScreen[0], (view.getHeight() / 2) + locationOnScreen[1], false);
    }
}
