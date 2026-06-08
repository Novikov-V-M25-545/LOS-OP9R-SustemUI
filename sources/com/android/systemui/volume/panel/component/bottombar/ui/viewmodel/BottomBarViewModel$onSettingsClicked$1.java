package com.android.systemui.volume.panel.component.bottombar.ui.viewmodel;

import com.android.systemui.plugins.ActivityStarter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BottomBarViewModel$onSettingsClicked$1 implements ActivityStarter.Callback {
    public /* synthetic */ BottomBarViewModel this$0;

    @Override // com.android.systemui.plugins.ActivityStarter.Callback
    public final void onActivityStarted(int i) {
        this.this$0.volumePanelViewModel.volumePanelGlobalStateInteractor.setVisible(false);
    }
}
