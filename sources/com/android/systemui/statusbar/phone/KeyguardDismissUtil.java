package com.android.systemui.statusbar.phone;

import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class KeyguardDismissUtil {
    public final ActivityStarter mActivityStarter;
    public final KeyguardStateController mKeyguardStateController;
    public final StatusBarStateControllerImpl mStatusBarStateController;

    public KeyguardDismissUtil(KeyguardStateController keyguardStateController, StatusBarStateControllerImpl statusBarStateControllerImpl, ActivityStarter activityStarter) {
        this.mKeyguardStateController = keyguardStateController;
        this.mStatusBarStateController = statusBarStateControllerImpl;
        this.mActivityStarter = activityStarter;
    }

    public final void executeWhenUnlocked(ActivityStarter.OnDismissAction onDismissAction, boolean z, boolean z2) {
        if (((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing && z) {
            this.mStatusBarStateController.mLeaveOpenOnKeyguardHide = true;
        }
        this.mActivityStarter.dismissKeyguardThenExecute(onDismissAction, null, z2);
    }
}
