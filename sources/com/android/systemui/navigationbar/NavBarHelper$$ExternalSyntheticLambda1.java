package com.android.systemui.navigationbar;

import com.android.systemui.navigationbar.NavBarHelper;
import com.android.systemui.shared.rotation.RotationPolicyUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NavBarHelper$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ NavBarHelper f$0;
    public /* synthetic */ NavBarHelper.NavbarTaskbarStateUpdater f$1;

    @Override // java.lang.Runnable
    public final void run() {
        NavBarHelper navBarHelper = this.f$0;
        NavBarHelper.NavbarTaskbarStateUpdater navbarTaskbarStateUpdater = this.f$1;
        Boolean boolIsRotationLocked = RotationPolicyUtil.isRotationLocked(navBarHelper.mContext);
        Executor executor = navBarHelper.mMainExecutor;
        NavBarHelper$$ExternalSyntheticLambda2 navBarHelper$$ExternalSyntheticLambda2 = new NavBarHelper$$ExternalSyntheticLambda2();
        navBarHelper$$ExternalSyntheticLambda2.f$0 = navBarHelper;
        navBarHelper$$ExternalSyntheticLambda2.f$1 = navbarTaskbarStateUpdater;
        navBarHelper$$ExternalSyntheticLambda2.f$2 = boolIsRotationLocked;
        VarHandle.storeStoreFence();
        executor.execute(navBarHelper$$ExternalSyntheticLambda2);
    }
}
