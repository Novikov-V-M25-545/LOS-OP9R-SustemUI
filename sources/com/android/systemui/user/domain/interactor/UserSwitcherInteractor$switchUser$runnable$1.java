package com.android.systemui.user.domain.interactor;

import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserSwitcherInteractor$switchUser$runnable$1 implements Runnable {
    public /* synthetic */ int $userId;
    public /* synthetic */ UserSwitcherInteractor this$0;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.this$0.activityManager.switchUser(this.$userId);
        } catch (RemoteException e) {
            Log.e("UserSwitcherInteractor", "Couldn't switch user.", e);
        }
    }
}
