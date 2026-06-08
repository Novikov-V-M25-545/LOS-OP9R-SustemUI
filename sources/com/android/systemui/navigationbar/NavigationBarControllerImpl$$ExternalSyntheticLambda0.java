package com.android.systemui.navigationbar;

import com.android.systemui.navigationbar.views.NavigationBar;
import com.android.systemui.navigationbar.views.NavigationBarView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NavigationBarControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ NavigationBarControllerImpl f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        NavigationBarControllerImpl navigationBarControllerImpl = this.f$0;
        if (this.f$1 != navigationBarControllerImpl.mNavMode && !navigationBarControllerImpl.initializeTaskbarIfNecessary() && navigationBarControllerImpl.mNavigationBars.get(navigationBarControllerImpl.mContext.getDisplayId()) == null) {
            navigationBarControllerImpl.createNavigationBar(navigationBarControllerImpl.mContext.getDisplay(), null, null);
        }
        for (int i = 0; i < navigationBarControllerImpl.mNavigationBars.size(); i++) {
            NavigationBar navigationBar = (NavigationBar) navigationBarControllerImpl.mNavigationBars.valueAt(i);
            if (navigationBar != null) {
                ((NavigationBarView) navigationBar.mView).updateStates();
            }
        }
    }
}
