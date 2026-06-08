package com.android.systemui.accessibility.floatingmenu;

import android.graphics.Rect;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowMetrics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MenuViewLayer$$ExternalSyntheticLambda1 implements View.OnApplyWindowInsetsListener {
    public /* synthetic */ MenuViewLayer f$0;

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        MenuViewLayer menuViewLayer = this.f$0;
        WindowMetrics currentWindowMetrics = menuViewLayer.mWindowManager.getCurrentWindowMetrics();
        WindowInsets windowInsets2 = currentWindowMetrics.getWindowInsets();
        Rect rect = windowInsets2.getInsets(WindowInsets.Type.ime()).toRect();
        if (!rect.equals(menuViewLayer.mImeInsetsRect)) {
            float fHeight = (new Rect(currentWindowMetrics.getBounds()).height() - windowInsets2.getInsetsIgnoringVisibility(647).toRect().top) - rect.bottom;
            MenuViewAppearance menuViewAppearance = menuViewLayer.mMenuViewAppearance;
            menuViewAppearance.mIsImeShowing = windowInsets2.isVisible(WindowInsets.Type.ime());
            menuViewAppearance.mImeTop = fHeight;
            menuViewLayer.mMenuView.onEdgeChanged();
            menuViewLayer.mMenuView.onPositionChanged(true);
            menuViewLayer.mImeInsetsRect.set(rect);
        }
        return windowInsets;
    }
}
