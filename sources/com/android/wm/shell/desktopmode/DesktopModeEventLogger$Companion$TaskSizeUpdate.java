package com.android.wm.shell.desktopmode;

import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopModeEventLogger$Companion$TaskSizeUpdate {
    public Integer displayArea;
    public DesktopModeEventLogger$Companion$InputMethod inputMethod;
    public int instanceId;
    public DesktopModeEventLogger$Companion$ResizeTrigger resizeTrigger;
    public int taskHeight;
    public int taskWidth;
    public int uid;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DesktopModeEventLogger$Companion$TaskSizeUpdate)) {
            return false;
        }
        DesktopModeEventLogger$Companion$TaskSizeUpdate desktopModeEventLogger$Companion$TaskSizeUpdate = (DesktopModeEventLogger$Companion$TaskSizeUpdate) obj;
        return this.resizeTrigger == desktopModeEventLogger$Companion$TaskSizeUpdate.resizeTrigger && this.inputMethod == desktopModeEventLogger$Companion$TaskSizeUpdate.inputMethod && this.instanceId == desktopModeEventLogger$Companion$TaskSizeUpdate.instanceId && this.uid == desktopModeEventLogger$Companion$TaskSizeUpdate.uid && this.taskHeight == desktopModeEventLogger$Companion$TaskSizeUpdate.taskHeight && this.taskWidth == desktopModeEventLogger$Companion$TaskSizeUpdate.taskWidth && Intrinsics.areEqual(this.displayArea, desktopModeEventLogger$Companion$TaskSizeUpdate.displayArea);
    }

    public final int hashCode() {
        DesktopModeEventLogger$Companion$ResizeTrigger desktopModeEventLogger$Companion$ResizeTrigger = this.resizeTrigger;
        int iHashCode = (desktopModeEventLogger$Companion$ResizeTrigger == null ? 0 : desktopModeEventLogger$Companion$ResizeTrigger.hashCode()) * 31;
        DesktopModeEventLogger$Companion$InputMethod desktopModeEventLogger$Companion$InputMethod = this.inputMethod;
        int iM = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.taskWidth, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.taskHeight, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.uid, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.instanceId, (iHashCode + (desktopModeEventLogger$Companion$InputMethod == null ? 0 : desktopModeEventLogger$Companion$InputMethod.hashCode())) * 31, 31), 31), 31), 31);
        Integer num = this.displayArea;
        return iM + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        DesktopModeEventLogger$Companion$ResizeTrigger desktopModeEventLogger$Companion$ResizeTrigger = this.resizeTrigger;
        DesktopModeEventLogger$Companion$InputMethod desktopModeEventLogger$Companion$InputMethod = this.inputMethod;
        int i = this.instanceId;
        int i2 = this.uid;
        int i3 = this.taskHeight;
        int i4 = this.taskWidth;
        Integer num = this.displayArea;
        StringBuilder sb = new StringBuilder("TaskSizeUpdate(resizeTrigger=");
        sb.append(desktopModeEventLogger$Companion$ResizeTrigger);
        sb.append(", inputMethod=");
        sb.append(desktopModeEventLogger$Companion$InputMethod);
        sb.append(", instanceId=");
        ViewPager$$ExternalSyntheticOutline0.m(sb, i, ", uid=", i2, ", taskHeight=");
        ViewPager$$ExternalSyntheticOutline0.m(sb, i3, ", taskWidth=", i4, ", displayArea=");
        sb.append(num);
        sb.append(")");
        return sb.toString();
    }
}
