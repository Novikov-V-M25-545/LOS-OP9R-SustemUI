package com.android.systemui.statusbar.domain.interactor;

import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.statusbar.phone.ui.IconManager;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarIconRefreshInteractorImpl$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ StatusBarIconRefreshInteractorImpl this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() {
        StatusBarIconRefreshInteractorImpl statusBarIconRefreshInteractorImpl = this.this$0;
        StatusBarIconController statusBarIconController = statusBarIconRefreshInteractorImpl.statusBarIconController;
        int i = statusBarIconRefreshInteractorImpl.displayId;
        StatusBarIconControllerImpl statusBarIconControllerImpl = (StatusBarIconControllerImpl) statusBarIconController;
        statusBarIconControllerImpl.getClass();
        if (StatusBarConnectedDisplays.FLAG.isTrue()) {
            for (int size = statusBarIconControllerImpl.mIconGroups.size() - 1; size >= 0; size--) {
                IconManager iconManager = (IconManager) statusBarIconControllerImpl.mIconGroups.get(size);
                if (iconManager.mGroup.getContext().getDisplayId() == i) {
                    iconManager.destroy();
                    statusBarIconControllerImpl.mIconGroups.remove(iconManager);
                    statusBarIconControllerImpl.addIconGroup(iconManager);
                }
            }
        }
    }
}
