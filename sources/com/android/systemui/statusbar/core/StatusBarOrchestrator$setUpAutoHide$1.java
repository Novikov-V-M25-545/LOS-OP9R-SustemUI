package com.android.systemui.statusbar.core;

import com.android.systemui.statusbar.AutoHideUiElement;
import com.android.systemui.statusbar.core.StatusBarInitializer;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepositoryImpl;
import com.android.systemui.statusbar.phone.PhoneStatusBarTransitions;
import com.android.systemui.statusbar.phone.PhoneStatusBarViewController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarOrchestrator$setUpAutoHide$1 implements StatusBarInitializer.OnStatusBarViewUpdatedListener, AutoHideUiElement {
    public /* synthetic */ StatusBarOrchestrator this$0;

    @Override // com.android.systemui.statusbar.AutoHideUiElement
    public boolean isVisible() {
        return ((Boolean) ((StatusBarModePerDisplayRepositoryImpl) this.this$0.statusBarModeRepository).isTransientShown.$$delegate_0.getValue()).booleanValue();
    }

    @Override // com.android.systemui.statusbar.core.StatusBarInitializer.OnStatusBarViewUpdatedListener
    public void onStatusBarViewUpdated(PhoneStatusBarViewController phoneStatusBarViewController, PhoneStatusBarTransitions phoneStatusBarTransitions) {
        StatusBarOrchestrator statusBarOrchestrator = this.this$0;
        statusBarOrchestrator.phoneStatusBarViewController.setValue(phoneStatusBarViewController);
        statusBarOrchestrator.phoneStatusBarTransitions.setValue(phoneStatusBarTransitions);
        if (statusBarOrchestrator.displayId != 0) {
            return;
        }
        statusBarOrchestrator.shadeSurface.updateExpansionAndVisibility();
    }

    @Override // com.android.systemui.statusbar.AutoHideUiElement
    public boolean shouldHideOnTouch() {
        return !this.this$0.remoteInputManager.isRemoteInputActive();
    }

    @Override // com.android.systemui.statusbar.AutoHideUiElement
    public void synchronizeState() {
    }
}
