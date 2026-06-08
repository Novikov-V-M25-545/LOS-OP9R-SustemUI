package com.android.systemui.statusbar.policy;

import com.android.systemui.statusbar.policy.UserSwitcherController;
import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserSwitcherController$addUserSwitchCallback$interactorCallback$1 implements UserSwitcherInteractor.UserCallback {
    public /* synthetic */ UserSwitcherController.UserSwitchCallback $callback;

    @Override // com.android.systemui.user.domain.interactor.UserSwitcherInteractor.UserCallback
    public final void onUserStateChanged() {
        this.$callback.onUserSwitched();
    }
}
