package com.android.systemui.screencapture.common.domain.model;

import android.content.ComponentName;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import com.android.wm.shell.shared.split.SplitBounds;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCaptureRecentTask {
    public Integer backgroundColor;
    public ComponentName component;
    public int displayId;
    public SplitBounds splitBounds;
    public int taskId;
    public int userId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenCaptureRecentTask)) {
            return false;
        }
        ScreenCaptureRecentTask screenCaptureRecentTask = (ScreenCaptureRecentTask) obj;
        return this.taskId == screenCaptureRecentTask.taskId && this.displayId == screenCaptureRecentTask.displayId && this.userId == screenCaptureRecentTask.userId && Intrinsics.areEqual(this.component, screenCaptureRecentTask.component) && Intrinsics.areEqual(this.backgroundColor, screenCaptureRecentTask.backgroundColor) && Intrinsics.areEqual(this.splitBounds, screenCaptureRecentTask.splitBounds);
    }

    public final int hashCode() {
        int iM = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.userId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.displayId, Integer.hashCode(this.taskId) * 31, 31), 31);
        ComponentName componentName = this.component;
        int iHashCode = (iM + (componentName == null ? 0 : componentName.hashCode())) * 31;
        Integer num = this.backgroundColor;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        SplitBounds splitBounds = this.splitBounds;
        return iHashCode2 + (splitBounds != null ? splitBounds.hashCode() : 0);
    }

    public final String toString() {
        int i = this.taskId;
        int i2 = this.displayId;
        int i3 = this.userId;
        ComponentName componentName = this.component;
        Integer num = this.backgroundColor;
        SplitBounds splitBounds = this.splitBounds;
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "ScreenCaptureRecentTask(taskId=", ", displayId=", ", userId=");
        sbM.append(i3);
        sbM.append(", component=");
        sbM.append(componentName);
        sbM.append(", backgroundColor=");
        sbM.append(num);
        sbM.append(", splitBounds=");
        sbM.append(splitBounds);
        sbM.append(")");
        return sbM.toString();
    }
}
