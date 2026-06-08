package com.android.systemui.mediaprojection.data.model;

import android.app.ActivityManager;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface MediaProjectionState {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NotProjecting implements MediaProjectionState {
        public static final NotProjecting INSTANCE = new NotProjecting();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NotProjecting);
        }

        public final int hashCode() {
            return -570342309;
        }

        public final String toString() {
            return "NotProjecting";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Projecting implements MediaProjectionState {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class EntireScreen extends Projecting {
            public final String hostDeviceName;
            public final String hostPackage;

            public EntireScreen(String str, String str2) {
                this.hostPackage = str;
                this.hostDeviceName = str2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof EntireScreen)) {
                    return false;
                }
                EntireScreen entireScreen = (EntireScreen) obj;
                return Intrinsics.areEqual(this.hostPackage, entireScreen.hostPackage) && Intrinsics.areEqual(this.hostDeviceName, entireScreen.hostDeviceName);
            }

            @Override // com.android.systemui.mediaprojection.data.model.MediaProjectionState.Projecting
            public final String getHostDeviceName() {
                return this.hostDeviceName;
            }

            @Override // com.android.systemui.mediaprojection.data.model.MediaProjectionState.Projecting
            public final String getHostPackage() {
                return this.hostPackage;
            }

            public final int hashCode() {
                int iHashCode = this.hostPackage.hashCode() * 31;
                String str = this.hostDeviceName;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public final String toString() {
                return MotionLayout$$ExternalSyntheticOutline0.m("EntireScreen(hostPackage=", this.hostPackage, ", hostDeviceName=", this.hostDeviceName, ")");
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class NoScreen extends Projecting {
            public String hostPackage;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof NoScreen) && Intrinsics.areEqual(this.hostPackage, ((NoScreen) obj).hostPackage);
            }

            @Override // com.android.systemui.mediaprojection.data.model.MediaProjectionState.Projecting
            public final String getHostDeviceName() {
                return null;
            }

            @Override // com.android.systemui.mediaprojection.data.model.MediaProjectionState.Projecting
            public final String getHostPackage() {
                return this.hostPackage;
            }

            public final int hashCode() {
                return this.hostPackage.hashCode() * 31;
            }

            public final String toString() {
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("NoScreen(hostPackage=", this.hostPackage, ", hostDeviceName=null)");
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class SingleTask extends Projecting {
            public String hostDeviceName;
            public String hostPackage;
            public ActivityManager.RunningTaskInfo task;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SingleTask)) {
                    return false;
                }
                SingleTask singleTask = (SingleTask) obj;
                return Intrinsics.areEqual(this.hostPackage, singleTask.hostPackage) && Intrinsics.areEqual(this.hostDeviceName, singleTask.hostDeviceName) && Intrinsics.areEqual(this.task, singleTask.task);
            }

            @Override // com.android.systemui.mediaprojection.data.model.MediaProjectionState.Projecting
            public final String getHostDeviceName() {
                return this.hostDeviceName;
            }

            @Override // com.android.systemui.mediaprojection.data.model.MediaProjectionState.Projecting
            public final String getHostPackage() {
                return this.hostPackage;
            }

            public final int hashCode() {
                int iHashCode = this.hostPackage.hashCode() * 31;
                String str = this.hostDeviceName;
                return this.task.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
            }

            public final String toString() {
                String str = this.hostPackage;
                String str2 = this.hostDeviceName;
                ActivityManager.RunningTaskInfo runningTaskInfo = this.task;
                StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("SingleTask(hostPackage=", str, ", hostDeviceName=", str2, ", task=");
                sbM.append(runningTaskInfo);
                sbM.append(")");
                return sbM.toString();
            }
        }

        public abstract String getHostDeviceName();

        public abstract String getHostPackage();
    }
}
