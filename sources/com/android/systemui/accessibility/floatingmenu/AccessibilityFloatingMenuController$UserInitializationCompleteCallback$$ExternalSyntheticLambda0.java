package com.android.systemui.accessibility.floatingmenu;

import com.android.systemui.accessibility.floatingmenu.AccessibilityFloatingMenuController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AccessibilityFloatingMenuController$UserInitializationCompleteCallback$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ AccessibilityFloatingMenuController.UserInitializationCompleteCallback f$0;

    @Override // java.lang.Runnable
    public final void run() {
        AccessibilityFloatingMenuController.UserInitializationCompleteCallback userInitializationCompleteCallback = this.f$0;
        AccessibilityFloatingMenuController.this.destroyFloatingMenu();
        AccessibilityFloatingMenuController accessibilityFloatingMenuController = AccessibilityFloatingMenuController.this;
        accessibilityFloatingMenuController.handleFloatingMenuVisibility(accessibilityFloatingMenuController.mBtnMode, accessibilityFloatingMenuController.mBtnTargets, accessibilityFloatingMenuController.mIsKeyguardVisible);
    }
}
