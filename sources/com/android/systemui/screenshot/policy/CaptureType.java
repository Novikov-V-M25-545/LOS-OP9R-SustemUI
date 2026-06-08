package com.android.systemui.screenshot.policy;

import android.graphics.Rect;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface CaptureType {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FullScreen implements CaptureType {
        public final int displayId;

        public FullScreen(int i) {
            this.displayId = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof FullScreen) && this.displayId == ((FullScreen) obj).displayId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.displayId);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.displayId, "FullScreen(displayId=", ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class IsolatedTask implements CaptureType {
        public final Rect taskBounds;
        public final int taskId;

        public IsolatedTask(int i, Rect rect) {
            this.taskId = i;
            this.taskBounds = rect;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IsolatedTask)) {
                return false;
            }
            IsolatedTask isolatedTask = (IsolatedTask) obj;
            return this.taskId == isolatedTask.taskId && Intrinsics.areEqual(this.taskBounds, isolatedTask.taskBounds);
        }

        public final int hashCode() {
            int iHashCode = Integer.hashCode(this.taskId) * 31;
            Rect rect = this.taskBounds;
            return iHashCode + (rect == null ? 0 : rect.hashCode());
        }

        public final String toString() {
            return "IsolatedTask(taskId=" + this.taskId + ", taskBounds=" + this.taskBounds + ")";
        }
    }
}
