package com.android.systemui.screenshot.appclips;

import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class InternalTaskInfo {
    public PackageManager packageManager;
    public int taskId;
    public Lazy topActivityAppIcon$delegate;
    public Lazy topActivityAppName$delegate;
    public ActivityInfo topActivityInfo;
    public String topActivityNameForDebugLogging;
    public String topActivityPackageName;
    public int userId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InternalTaskInfo)) {
            return false;
        }
        InternalTaskInfo internalTaskInfo = (InternalTaskInfo) obj;
        return Intrinsics.areEqual(this.topActivityInfo, internalTaskInfo.topActivityInfo) && this.taskId == internalTaskInfo.taskId && this.userId == internalTaskInfo.userId && Intrinsics.areEqual(this.packageManager, internalTaskInfo.packageManager);
    }

    public final int hashCode() {
        return this.packageManager.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.userId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.taskId, this.topActivityInfo.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "InternalTaskInfo(topActivityInfo=" + this.topActivityInfo + ", taskId=" + this.taskId + ", userId=" + this.userId + ", packageManager=" + this.packageManager + ")";
    }
}
