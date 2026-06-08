package com.android.systemui.user;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserDialogReceiver extends BroadcastReceiver {
    public final UserSwitcherInteractor userSwitcherInteractor;

    public UserDialogReceiver(UserSwitcherInteractor userSwitcherInteractor) {
        this.userSwitcherInteractor = userSwitcherInteractor;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        try {
            String action = intent.getAction();
            if (action != null && action.hashCode() == 764512549 && action.equals("com.android.systemui.action.LAUNCH_USER_SWITCHER_DIALOG")) {
                this.userSwitcherInteractor.showUserSwitcher(context, null);
                return;
            }
            Log.e("UserDialogReceiver", "Unknown action " + intent.getAction());
        } catch (Exception e) {
            Log.e("UserDialogReceiver", "Exception: ", e);
        }
    }
}
