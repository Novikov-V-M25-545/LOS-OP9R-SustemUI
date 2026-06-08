package com.android.systemui.screenshot.policy;

import android.content.ComponentName;
import android.graphics.Rect;
import android.os.UserHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TaskReference {
    public final Rect bounds;
    public final ComponentName component;
    public final UserHandle owner;
    public final int taskId;

    public TaskReference(int i, ComponentName componentName, UserHandle userHandle, Rect rect) {
        this.taskId = i;
        this.component = componentName;
        this.owner = userHandle;
        this.bounds = rect;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TaskReference)) {
            return false;
        }
        TaskReference taskReference = (TaskReference) obj;
        return this.taskId == taskReference.taskId && Intrinsics.areEqual(this.component, taskReference.component) && Intrinsics.areEqual(this.owner, taskReference.owner) && Intrinsics.areEqual(this.bounds, taskReference.bounds);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.taskId) * 31;
        ComponentName componentName = this.component;
        return this.bounds.hashCode() + ((this.owner.hashCode() + ((iHashCode + (componentName == null ? 0 : componentName.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "TaskReference(taskId=" + this.taskId + ", component=" + this.component + ", owner=" + this.owner + ", bounds=" + this.bounds + ")";
    }
}
