package com.android.systemui.navigationbar.views;

import android.os.RemoteException;
import android.util.Log;
import android.view.WindowManagerGlobal;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NavigationBarView$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ NavigationBarView f$0;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            WindowManagerGlobal.getWindowManagerService().setNavBarVirtualKeyHapticFeedbackEnabled(!this.f$0.mShowSwipeUpUi);
        } catch (RemoteException e) {
            Log.w("NavBarView", "Failed to enable or disable navigation bar button haptics: ", e);
        }
    }
}
