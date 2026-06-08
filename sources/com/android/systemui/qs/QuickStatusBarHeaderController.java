package com.android.systemui.qs;

import com.android.systemui.util.ViewController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QuickStatusBarHeaderController extends ViewController {
    public boolean mListening;
    public QuickQSPanelController mQuickQSPanelController;

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        ((QuickStatusBarHeader) this.mView).getClass();
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        QuickQSPanelController quickQSPanelController = this.mQuickQSPanelController;
        if (this.mListening) {
            this.mListening = false;
            quickQSPanelController.setListening(false);
            if (quickQSPanelController.switchTileLayout(false)) {
                ((QuickStatusBarHeader) this.mView).updateResources();
            }
        }
    }
}
