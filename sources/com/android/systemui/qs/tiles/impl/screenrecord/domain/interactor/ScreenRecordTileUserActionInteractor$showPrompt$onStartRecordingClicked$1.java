package com.android.systemui.qs.tiles.impl.screenrecord.domain.interactor;

import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenRecordTileUserActionInteractor$showPrompt$onStartRecordingClicked$1 implements Runnable {
    public /* synthetic */ ScreenRecordTileUserActionInteractor this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.dialogTransitionAnimator.disableAllCurrentDialogsExitAnimations();
        ((PanelInteractorImpl) this.this$0.panelInteractor).collapsePanels();
    }
}
