package com.android.systemui.mediaprojection.taskswitcher.ui.model;

import android.app.ActivityManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface TaskSwitcherNotificationUiState {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NotShowing implements TaskSwitcherNotificationUiState {
        public static final NotShowing INSTANCE = new NotShowing();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Showing implements TaskSwitcherNotificationUiState {
        public ActivityManager.RunningTaskInfo foregroundTask;
        public ActivityManager.RunningTaskInfo projectedTask;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Showing)) {
                return false;
            }
            Showing showing = (Showing) obj;
            return Intrinsics.areEqual(this.projectedTask, showing.projectedTask) && Intrinsics.areEqual(this.foregroundTask, showing.foregroundTask);
        }

        public final int hashCode() {
            return this.foregroundTask.hashCode() + (this.projectedTask.hashCode() * 31);
        }

        public final String toString() {
            return "Showing(projectedTask=" + this.projectedTask + ", foregroundTask=" + this.foregroundTask + ")";
        }
    }
}
