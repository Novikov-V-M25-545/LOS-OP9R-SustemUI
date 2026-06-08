package com.android.systemui.navigationbar;

import com.android.systemui.navigationbar.NavBarHelper;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NavBarHelper$3$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ NavBarHelper.AnonymousClass3 f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Boolean f$2;

    @Override // java.lang.Runnable
    public final void run() {
        NavBarHelper.AnonymousClass3 anonymousClass3 = this.f$0;
        int i = this.f$1;
        Boolean bool = this.f$2;
        NavBarHelper navBarHelper = NavBarHelper.this;
        navBarHelper.mRotationWatcherRotation = i;
        Iterator it = navBarHelper.mStateListeners.iterator();
        while (it.hasNext()) {
            ((NavBarHelper.NavbarTaskbarStateUpdater) it.next()).updateRotationWatcherState(i, bool);
        }
    }
}
