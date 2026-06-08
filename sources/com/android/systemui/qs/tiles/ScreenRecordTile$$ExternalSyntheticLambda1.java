package com.android.systemui.qs.tiles;

import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScreenRecordTile$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ ScreenRecordTile f$0;

    @Override // java.lang.Runnable
    public final void run() {
        ScreenRecordTile screenRecordTile = this.f$0;
        screenRecordTile.mDialogTransitionAnimator.disableAllCurrentDialogsExitAnimations();
        ((PanelInteractorImpl) screenRecordTile.mPanelInteractor).collapsePanels();
    }
}
