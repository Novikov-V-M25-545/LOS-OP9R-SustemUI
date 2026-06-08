package com.android.systemui.controls.management;

import android.content.Context;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsFavoritingActivity$userTrackerCallback$1 implements UserTracker.Callback {
    public int startingUser;
    public /* synthetic */ ControlsFavoritingActivity this$0;

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onUserChanged(int i, Context context) {
        ControlsFavoritingActivity controlsFavoritingActivity = this.this$0;
        if (i != this.startingUser) {
            ((UserTrackerImpl) controlsFavoritingActivity.userTracker).removeCallback(this);
            controlsFavoritingActivity.finish();
        }
    }
}
