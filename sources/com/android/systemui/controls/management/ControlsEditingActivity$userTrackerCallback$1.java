package com.android.systemui.controls.management;

import android.content.Context;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsEditingActivity$userTrackerCallback$1 implements UserTracker.Callback {
    public int startingUser;
    public /* synthetic */ ControlsEditingActivity this$0;

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onUserChanged(int i, Context context) {
        ControlsEditingActivity controlsEditingActivity = this.this$0;
        if (i != this.startingUser) {
            ((UserTrackerImpl) controlsEditingActivity.userTracker).removeCallback(this);
            controlsEditingActivity.finish();
        }
    }
}
