package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class KeyguardStatusBarViewController$$ExternalSyntheticLambda11 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardStatusBarViewController f$0;

    public /* synthetic */ KeyguardStatusBarViewController$$ExternalSyntheticLambda11(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        KeyguardStatusBarViewController keyguardStatusBarViewController = this.f$0;
        switch (i) {
            case 0:
                TintedIconManager tintedIconManager = keyguardStatusBarViewController.mTintedIconManager;
                if (tintedIconManager != null) {
                    tintedIconManager.setBlockList(keyguardStatusBarViewController.getBlockedIcons());
                }
                break;
            default:
                boolean zIsUserSwitcherEnabled = keyguardStatusBarViewController.mUserManager.isUserSwitcherEnabled(keyguardStatusBarViewController.mView.getResources().getBoolean(R.bool.qs_show_user_switcher_for_single_user));
                Executor executor = keyguardStatusBarViewController.mMainExecutor;
                KeyguardStatusBarViewController$$ExternalSyntheticLambda15 keyguardStatusBarViewController$$ExternalSyntheticLambda15 = new KeyguardStatusBarViewController$$ExternalSyntheticLambda15();
                keyguardStatusBarViewController$$ExternalSyntheticLambda15.f$0 = keyguardStatusBarViewController;
                keyguardStatusBarViewController$$ExternalSyntheticLambda15.f$1 = zIsUserSwitcherEnabled;
                VarHandle.storeStoreFence();
                executor.execute(keyguardStatusBarViewController$$ExternalSyntheticLambda15);
                break;
        }
    }
}
