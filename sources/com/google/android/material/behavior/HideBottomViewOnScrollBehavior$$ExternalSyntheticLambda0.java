package com.google.android.material.behavior;

import android.view.View;
import android.view.accessibility.AccessibilityManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HideBottomViewOnScrollBehavior$$ExternalSyntheticLambda0 implements AccessibilityManager.TouchExplorationStateChangeListener {
    public /* synthetic */ HideBottomViewOnScrollBehavior f$0;
    public /* synthetic */ View f$1;

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        HideBottomViewOnScrollBehavior hideBottomViewOnScrollBehavior = this.f$0;
        View view = this.f$1;
        if (z && hideBottomViewOnScrollBehavior.currentState == 1) {
            hideBottomViewOnScrollBehavior.slideUp(view);
        }
    }
}
