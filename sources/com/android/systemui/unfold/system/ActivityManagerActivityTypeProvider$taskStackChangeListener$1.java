package com.android.systemui.unfold.system;

import android.app.ActivityManager;
import com.android.systemui.shared.system.TaskStackChangeListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ActivityManagerActivityTypeProvider$taskStackChangeListener$1 implements TaskStackChangeListener {
    public /* synthetic */ ActivityManagerActivityTypeProvider this$0;

    @Override // com.android.systemui.shared.system.TaskStackChangeListener
    public final void onTaskMovedToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.this$0._isHomeActivity = Boolean.valueOf(runningTaskInfo.topActivityType == 2);
    }
}
