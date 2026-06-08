package com.android.systemui.keyguard.data.repository;

import android.app.ActivityManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShowWhenLockedActivityInfo {
    public final boolean isOnTop;
    public final ActivityManager.RunningTaskInfo taskInfo;

    public ShowWhenLockedActivityInfo(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        this.isOnTop = z;
        this.taskInfo = runningTaskInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShowWhenLockedActivityInfo)) {
            return false;
        }
        ShowWhenLockedActivityInfo showWhenLockedActivityInfo = (ShowWhenLockedActivityInfo) obj;
        return this.isOnTop == showWhenLockedActivityInfo.isOnTop && Intrinsics.areEqual(this.taskInfo, showWhenLockedActivityInfo.taskInfo);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.isOnTop) * 31;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
        return iHashCode + (runningTaskInfo == null ? 0 : runningTaskInfo.hashCode());
    }

    public final String toString() {
        return "ShowWhenLockedActivityInfo(isOnTop=" + this.isOnTop + ", taskInfo=" + this.taskInfo + ")";
    }
}
