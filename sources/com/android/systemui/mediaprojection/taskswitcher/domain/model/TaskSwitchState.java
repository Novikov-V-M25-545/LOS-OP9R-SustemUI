package com.android.systemui.mediaprojection.taskswitcher.domain.model;

import android.app.ActivityManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface TaskSwitchState {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NotProjectingTask implements TaskSwitchState {
        public static final NotProjectingTask INSTANCE = new NotProjectingTask();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TaskSwitched implements TaskSwitchState {
        public ActivityManager.RunningTaskInfo foregroundTask;
        public ActivityManager.RunningTaskInfo projectedTask;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TaskSwitched)) {
                return false;
            }
            TaskSwitched taskSwitched = (TaskSwitched) obj;
            return Intrinsics.areEqual(this.projectedTask, taskSwitched.projectedTask) && Intrinsics.areEqual(this.foregroundTask, taskSwitched.foregroundTask);
        }

        public final int hashCode() {
            return this.foregroundTask.hashCode() + (this.projectedTask.hashCode() * 31);
        }

        public final String toString() {
            return "TaskSwitched(projectedTask=" + this.projectedTask + ", foregroundTask=" + this.foregroundTask + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TaskUnchanged implements TaskSwitchState {
        public static final TaskUnchanged INSTANCE = new TaskUnchanged();
    }
}
