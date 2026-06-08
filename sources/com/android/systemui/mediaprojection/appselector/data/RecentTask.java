package com.android.systemui.mediaprojection.appselector.data;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Intent;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import com.android.wm.shell.shared.split.SplitBounds;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RecentTask {
    public final ComponentName baseIntentComponent;
    public final Integer colorBackground;
    public final int displayId;
    public final boolean isForegroundTask;
    public final SplitBounds splitBounds;
    public final int taskId;
    public final ComponentName topActivityComponent;
    public final int userId;
    public final UserType userType;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UserType {
        public static final /* synthetic */ UserType[] $VALUES;
        public static final UserType CLONED;
        public static final UserType PRIVATE;
        public static final UserType STANDARD;
        public static final UserType WORK;

        static {
            UserType userType = new UserType("STANDARD", 0);
            STANDARD = userType;
            UserType userType2 = new UserType("WORK", 1);
            WORK = userType2;
            UserType userType3 = new UserType("PRIVATE", 2);
            PRIVATE = userType3;
            UserType userType4 = new UserType("CLONED", 3);
            CLONED = userType4;
            UserType[] userTypeArr = {userType, userType2, userType3, userType4};
            $VALUES = userTypeArr;
            EnumEntriesKt.enumEntries(userTypeArr);
        }

        public static UserType valueOf(String str) {
            return (UserType) Enum.valueOf(UserType.class, str);
        }

        public static UserType[] values() {
            return (UserType[]) $VALUES.clone();
        }
    }

    public RecentTask(TaskInfo taskInfo, boolean z, UserType userType, SplitBounds splitBounds) {
        int i = taskInfo.taskId;
        int i2 = taskInfo.displayId;
        int i3 = taskInfo.userId;
        ComponentName componentName = taskInfo.topActivity;
        Intent intent = taskInfo.baseIntent;
        ComponentName component = intent != null ? intent.getComponent() : null;
        ActivityManager.TaskDescription taskDescription = taskInfo.taskDescription;
        Integer numValueOf = taskDescription != null ? Integer.valueOf(taskDescription.getBackgroundColor()) : null;
        this.taskId = i;
        this.displayId = i2;
        this.userId = i3;
        this.topActivityComponent = componentName;
        this.baseIntentComponent = component;
        this.colorBackground = numValueOf;
        this.isForegroundTask = z;
        this.userType = userType;
        this.splitBounds = splitBounds;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecentTask)) {
            return false;
        }
        RecentTask recentTask = (RecentTask) obj;
        return this.taskId == recentTask.taskId && this.displayId == recentTask.displayId && this.userId == recentTask.userId && Intrinsics.areEqual(this.topActivityComponent, recentTask.topActivityComponent) && Intrinsics.areEqual(this.baseIntentComponent, recentTask.baseIntentComponent) && Intrinsics.areEqual(this.colorBackground, recentTask.colorBackground) && this.isForegroundTask == recentTask.isForegroundTask && this.userType == recentTask.userType && Intrinsics.areEqual(this.splitBounds, recentTask.splitBounds);
    }

    public final int hashCode() {
        int iM = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.userId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.displayId, Integer.hashCode(this.taskId) * 31, 31), 31);
        ComponentName componentName = this.topActivityComponent;
        int iHashCode = (iM + (componentName == null ? 0 : componentName.hashCode())) * 31;
        ComponentName componentName2 = this.baseIntentComponent;
        int iHashCode2 = (iHashCode + (componentName2 == null ? 0 : componentName2.hashCode())) * 31;
        Integer num = this.colorBackground;
        int iHashCode3 = (this.userType.hashCode() + TransitionData$$ExternalSyntheticOutline0.m((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31, 31, this.isForegroundTask)) * 31;
        SplitBounds splitBounds = this.splitBounds;
        return iHashCode3 + (splitBounds != null ? splitBounds.hashCode() : 0);
    }

    public final String toString() {
        ComponentName componentName = this.topActivityComponent;
        ComponentName componentName2 = this.baseIntentComponent;
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(this.taskId, this.displayId, "RecentTask(taskId=", ", displayId=", ", userId=");
        sbM.append(this.userId);
        sbM.append(", topActivityComponent=");
        sbM.append(componentName);
        sbM.append(", baseIntentComponent=");
        sbM.append(componentName2);
        sbM.append(", colorBackground=");
        sbM.append(this.colorBackground);
        sbM.append(", isForegroundTask=");
        sbM.append(this.isForegroundTask);
        sbM.append(", userType=");
        sbM.append(this.userType);
        sbM.append(", splitBounds=");
        sbM.append(this.splitBounds);
        sbM.append(")");
        return sbM.toString();
    }
}
