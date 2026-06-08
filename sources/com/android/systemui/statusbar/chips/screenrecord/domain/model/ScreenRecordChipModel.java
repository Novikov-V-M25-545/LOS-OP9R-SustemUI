package com.android.systemui.statusbar.chips.screenrecord.domain.model;

import android.app.ActivityManager;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface ScreenRecordChipModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DoingNothing implements ScreenRecordChipModel {
        public static final DoingNothing INSTANCE = new DoingNothing();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DoingNothing);
        }

        public final int hashCode() {
            return 1662958005;
        }

        public final String toString() {
            return "DoingNothing";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Recording implements ScreenRecordChipModel {
        public final String hostPackage;
        public final ActivityManager.RunningTaskInfo recordedTask;

        public Recording(String str, ActivityManager.RunningTaskInfo runningTaskInfo) {
            this.hostPackage = str;
            this.recordedTask = runningTaskInfo;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Recording)) {
                return false;
            }
            Recording recording = (Recording) obj;
            return Intrinsics.areEqual(this.hostPackage, recording.hostPackage) && Intrinsics.areEqual(this.recordedTask, recording.recordedTask);
        }

        public final int hashCode() {
            String str = this.hostPackage;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            ActivityManager.RunningTaskInfo runningTaskInfo = this.recordedTask;
            return iHashCode + (runningTaskInfo != null ? runningTaskInfo.hashCode() : 0);
        }

        public final String toString() {
            return "Recording(hostPackage=" + this.hostPackage + ", recordedTask=" + this.recordedTask + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Starting implements ScreenRecordChipModel {
        public long millisUntilStarted;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Starting) && this.millisUntilStarted == ((Starting) obj).millisUntilStarted;
        }

        public final int hashCode() {
            return Long.hashCode(this.millisUntilStarted);
        }

        public final String toString() {
            return PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m("Starting(millisUntilStarted=", ")", this.millisUntilStarted);
        }
    }
}
