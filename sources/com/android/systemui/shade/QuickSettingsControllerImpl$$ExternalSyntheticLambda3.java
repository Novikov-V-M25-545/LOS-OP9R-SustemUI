package com.android.systemui.shade;

import com.android.systemui.plugins.qs.QS;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QuickSettingsControllerImpl$$ExternalSyntheticLambda3 implements QS.ScrollListener {
    public /* synthetic */ QuickSettingsControllerImpl f$0;

    @Override // com.android.systemui.plugins.qs.QS.ScrollListener
    public final void onQsPanelScrollChanged(int i) {
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.f$0;
        ShadeHeaderController shadeHeaderController = quickSettingsControllerImpl.mShadeHeaderController;
        if (shadeHeaderController.qsScrollY != i) {
            shadeHeaderController.qsScrollY = i;
            if (!shadeHeaderController.largeScreenActive) {
                shadeHeaderController.header.setScrollY(i);
            }
        }
        if (i <= 0 || quickSettingsControllerImpl.mFullyExpanded) {
            return;
        }
        ((NotificationPanelViewController) quickSettingsControllerImpl.mPanelViewControllerLazy.get()).expandToQs();
    }
}
