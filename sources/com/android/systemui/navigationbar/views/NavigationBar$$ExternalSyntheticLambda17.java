package com.android.systemui.navigationbar.views;

import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NavigationBar$$ExternalSyntheticLambda17 implements ViewTreeObserver.OnComputeInternalInsetsListener {
    public /* synthetic */ NavigationBar f$0;

    public final void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        NavigationBar navigationBar = this.f$0;
        if (!navigationBar.mEdgeBackGestureHandler.isHandlingGestures()) {
            if (!navigationBar.mImeVisible) {
                internalInsetsInfo.setTouchableInsets(0);
                return;
            }
            NavigationBarView navigationBarView = (NavigationBarView) navigationBar.mView;
            if (!navigationBarView.mImeDrawsImeNavBar || (navigationBarView.mNavbarFlags & 2) == 0) {
                internalInsetsInfo.setTouchableInsets(0);
                return;
            }
        }
        internalInsetsInfo.setTouchableInsets(3);
        internalInsetsInfo.touchableRegion.set(navigationBar.getButtonLocations(false, false));
    }
}
