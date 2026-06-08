package com.android.wm.shell.desktopmode;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopModeEventLogger$Companion$TaskUpdate {
    public final DesktopModeEventLogger$Companion$FocusReason focusReason;
    public final int instanceId;
    public final DesktopModeEventLogger$Companion$MinimizeReason minimizeReason;
    public final int taskHeight;
    public final int taskWidth;
    public final int taskX;
    public final int taskY;
    public final int uid;
    public final DesktopModeEventLogger$Companion$UnminimizeReason unminimizeReason;
    public final int visibleTaskCount;

    public DesktopModeEventLogger$Companion$TaskUpdate(int i, int i2, int i3, int i4, int i5, int i6, DesktopModeEventLogger$Companion$MinimizeReason desktopModeEventLogger$Companion$MinimizeReason, DesktopModeEventLogger$Companion$UnminimizeReason desktopModeEventLogger$Companion$UnminimizeReason, int i7, DesktopModeEventLogger$Companion$FocusReason desktopModeEventLogger$Companion$FocusReason) {
        this.instanceId = i;
        this.uid = i2;
        this.taskHeight = i3;
        this.taskWidth = i4;
        this.taskX = i5;
        this.taskY = i6;
        this.minimizeReason = desktopModeEventLogger$Companion$MinimizeReason;
        this.unminimizeReason = desktopModeEventLogger$Companion$UnminimizeReason;
        this.visibleTaskCount = i7;
        this.focusReason = desktopModeEventLogger$Companion$FocusReason;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DesktopModeEventLogger$Companion$TaskUpdate)) {
            return false;
        }
        DesktopModeEventLogger$Companion$TaskUpdate desktopModeEventLogger$Companion$TaskUpdate = (DesktopModeEventLogger$Companion$TaskUpdate) obj;
        return this.instanceId == desktopModeEventLogger$Companion$TaskUpdate.instanceId && this.uid == desktopModeEventLogger$Companion$TaskUpdate.uid && this.taskHeight == desktopModeEventLogger$Companion$TaskUpdate.taskHeight && this.taskWidth == desktopModeEventLogger$Companion$TaskUpdate.taskWidth && this.taskX == desktopModeEventLogger$Companion$TaskUpdate.taskX && this.taskY == desktopModeEventLogger$Companion$TaskUpdate.taskY && this.minimizeReason == desktopModeEventLogger$Companion$TaskUpdate.minimizeReason && this.unminimizeReason == desktopModeEventLogger$Companion$TaskUpdate.unminimizeReason && this.visibleTaskCount == desktopModeEventLogger$Companion$TaskUpdate.visibleTaskCount && this.focusReason == desktopModeEventLogger$Companion$TaskUpdate.focusReason;
    }

    public final int hashCode() {
        int iM = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.taskY, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.taskX, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.taskWidth, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.taskHeight, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.uid, Integer.hashCode(this.instanceId) * 31, 31), 31), 31), 31), 31);
        DesktopModeEventLogger$Companion$MinimizeReason desktopModeEventLogger$Companion$MinimizeReason = this.minimizeReason;
        int iHashCode = (iM + (desktopModeEventLogger$Companion$MinimizeReason == null ? 0 : desktopModeEventLogger$Companion$MinimizeReason.hashCode())) * 31;
        DesktopModeEventLogger$Companion$UnminimizeReason desktopModeEventLogger$Companion$UnminimizeReason = this.unminimizeReason;
        int iM2 = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.visibleTaskCount, (iHashCode + (desktopModeEventLogger$Companion$UnminimizeReason == null ? 0 : desktopModeEventLogger$Companion$UnminimizeReason.hashCode())) * 31, 31);
        DesktopModeEventLogger$Companion$FocusReason desktopModeEventLogger$Companion$FocusReason = this.focusReason;
        return iM2 + (desktopModeEventLogger$Companion$FocusReason != null ? desktopModeEventLogger$Companion$FocusReason.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(this.instanceId, this.uid, "TaskUpdate(instanceId=", ", uid=", ", taskHeight=");
        ViewPager$$ExternalSyntheticOutline0.m(sbM, this.taskHeight, ", taskWidth=", this.taskWidth, ", taskX=");
        ViewPager$$ExternalSyntheticOutline0.m(sbM, this.taskX, ", taskY=", this.taskY, ", minimizeReason=");
        sbM.append(this.minimizeReason);
        sbM.append(", unminimizeReason=");
        sbM.append(this.unminimizeReason);
        sbM.append(", visibleTaskCount=");
        sbM.append(this.visibleTaskCount);
        sbM.append(", focusReason=");
        sbM.append(this.focusReason);
        sbM.append(")");
        return sbM.toString();
    }
}
