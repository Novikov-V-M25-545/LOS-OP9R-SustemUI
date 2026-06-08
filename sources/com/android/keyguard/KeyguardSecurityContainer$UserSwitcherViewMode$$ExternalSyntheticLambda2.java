package com.android.keyguard;

import com.android.keyguard.KeyguardSecurityContainer;
import com.android.systemui.statusbar.policy.UserSwitcherController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda2 implements UserSwitcherController.UserSwitchCallback {
    public /* synthetic */ KeyguardSecurityContainer.UserSwitcherViewMode f$0;

    @Override // com.android.systemui.statusbar.policy.UserSwitcherController.UserSwitchCallback
    public final void onUserSwitched() {
        this.f$0.setupUserSwitcher();
    }
}
