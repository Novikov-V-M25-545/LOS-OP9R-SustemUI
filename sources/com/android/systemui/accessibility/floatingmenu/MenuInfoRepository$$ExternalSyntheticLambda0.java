package com.android.systemui.accessibility.floatingmenu;

import android.view.accessibility.AccessibilityManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MenuInfoRepository$$ExternalSyntheticLambda0 implements AccessibilityManager.AccessibilityServicesStateChangeListener {
    public /* synthetic */ MenuInfoRepository f$0;

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityServicesStateChangeListener
    public final void onAccessibilityServicesStateChanged(AccessibilityManager accessibilityManager) {
        this.f$0.onTargetFeaturesChanged();
    }
}
