package com.android.systemui.navigationbar;

import com.android.systemui.navigationbar.NavBarHelper;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NavBarHelper$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ NavBarHelper f$0;
    public /* synthetic */ NavBarHelper.NavbarTaskbarStateUpdater f$1;
    public /* synthetic */ Boolean f$2;

    @Override // java.lang.Runnable
    public final void run() {
        NavBarHelper navBarHelper = this.f$0;
        this.f$1.updateRotationWatcherState(navBarHelper.mRotationWatcherRotation, this.f$2);
    }
}
