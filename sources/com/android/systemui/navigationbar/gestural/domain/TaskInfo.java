package com.android.systemui.navigationbar.gestural.domain;

import android.content.ComponentName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TaskInfo {
    public ComponentName topActivity;
    public int topActivityType;

    public final boolean equals(Object obj) {
        if (!(obj instanceof TaskInfo)) {
            return false;
        }
        TaskInfo taskInfo = (TaskInfo) obj;
        return taskInfo.topActivityType == this.topActivityType && Intrinsics.areEqual(taskInfo.topActivity, this.topActivity);
    }

    public final int hashCode() {
        ComponentName componentName = this.topActivity;
        return Integer.hashCode(this.topActivityType) + ((componentName == null ? 0 : componentName.hashCode()) * 31);
    }

    public final String toString() {
        return "TaskInfo(topActivity=" + this.topActivity + ", topActivityType=" + this.topActivityType + ")";
    }
}
