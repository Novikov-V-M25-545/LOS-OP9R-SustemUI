package com.android.wm.shell.desktopmode.data;

import android.util.ArraySet;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class Desk {
    public final ArraySet activeTasks;
    public Map boundsByTaskId;
    public final ArraySet closingTasks;
    public final int deskId;
    public int displayId;
    public final ArrayList freeformTasksInZOrder;
    public Integer fullImmersiveTaskId;
    public Integer leftTiledTaskId;
    public final ArraySet minimizedTasks;
    public Integer rightTiledTaskId;
    public TopTransparentFullscreenTaskData topTransparentFullscreenTaskData;
    public final boolean transientDesk;
    public String uniqueDisplayId;
    public final ArraySet visibleTasks;

    public Desk(int i, int i2, ArraySet arraySet, ArraySet arraySet2, ArraySet arraySet3, ArraySet arraySet4, ArrayList arrayList, Integer num, TopTransparentFullscreenTaskData topTransparentFullscreenTaskData, Integer num2, Integer num3, String str, boolean z, int i3) {
        arraySet = (i3 & 4) != 0 ? new ArraySet() : arraySet;
        ArraySet arraySet5 = (i3 & 8) != 0 ? new ArraySet() : arraySet2;
        ArraySet arraySet6 = (i3 & 16) != 0 ? new ArraySet() : arraySet3;
        ArraySet arraySet7 = (i3 & 32) != 0 ? new ArraySet() : arraySet4;
        ArrayList arrayList2 = (i3 & 64) != 0 ? new ArrayList() : arrayList;
        Integer num4 = (i3 & 128) != 0 ? null : num;
        TopTransparentFullscreenTaskData topTransparentFullscreenTaskData2 = (i3 & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 ? null : topTransparentFullscreenTaskData;
        Integer num5 = (i3 & 512) != 0 ? null : num2;
        Integer num6 = (i3 & LineageHardwareManager.FEATURE_VIBRATOR) != 0 ? null : num3;
        String str2 = (i3 & LineageHardwareManager.FEATURE_TOUCH_HOVERING) == 0 ? str : null;
        boolean z2 = (i3 & LineageHardwareManager.FEATURE_AUTO_CONTRAST) != 0 ? false : z;
        this.deskId = i;
        this.displayId = i2;
        this.activeTasks = arraySet;
        this.visibleTasks = arraySet5;
        this.minimizedTasks = arraySet6;
        this.closingTasks = arraySet7;
        this.freeformTasksInZOrder = arrayList2;
        this.fullImmersiveTaskId = num4;
        this.topTransparentFullscreenTaskData = topTransparentFullscreenTaskData2;
        this.leftTiledTaskId = num5;
        this.rightTiledTaskId = num6;
        this.uniqueDisplayId = str2;
        this.transientDesk = z2;
        this.boundsByTaskId = new LinkedHashMap();
    }

    public final Desk deepCopy() {
        Desk desk = new Desk(this.deskId, this.displayId, new ArraySet(this.activeTasks), new ArraySet(this.visibleTasks), new ArraySet(this.minimizedTasks), new ArraySet(this.closingTasks), new ArrayList(this.freeformTasksInZOrder), this.fullImmersiveTaskId, this.topTransparentFullscreenTaskData, this.leftTiledTaskId, this.rightTiledTaskId, null, false, 6144);
        desk.uniqueDisplayId = this.uniqueDisplayId;
        desk.boundsByTaskId = new LinkedHashMap(this.boundsByTaskId);
        return desk;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Desk)) {
            return false;
        }
        Desk desk = (Desk) obj;
        return this.deskId == desk.deskId && this.displayId == desk.displayId && Intrinsics.areEqual(this.activeTasks, desk.activeTasks) && Intrinsics.areEqual(this.visibleTasks, desk.visibleTasks) && Intrinsics.areEqual(this.minimizedTasks, desk.minimizedTasks) && Intrinsics.areEqual(this.closingTasks, desk.closingTasks) && Intrinsics.areEqual(this.freeformTasksInZOrder, desk.freeformTasksInZOrder) && Intrinsics.areEqual(this.fullImmersiveTaskId, desk.fullImmersiveTaskId) && Intrinsics.areEqual(this.topTransparentFullscreenTaskData, desk.topTransparentFullscreenTaskData) && Intrinsics.areEqual(this.leftTiledTaskId, desk.leftTiledTaskId) && Intrinsics.areEqual(this.rightTiledTaskId, desk.rightTiledTaskId) && Intrinsics.areEqual(this.uniqueDisplayId, desk.uniqueDisplayId) && this.transientDesk == desk.transientDesk;
    }

    public final int hashCode() {
        int iHashCode = (this.freeformTasksInZOrder.hashCode() + ((this.closingTasks.hashCode() + ((this.minimizedTasks.hashCode() + ((this.visibleTasks.hashCode() + ((this.activeTasks.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.displayId, Integer.hashCode(this.deskId) * 31, 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        Integer num = this.fullImmersiveTaskId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        TopTransparentFullscreenTaskData topTransparentFullscreenTaskData = this.topTransparentFullscreenTaskData;
        int iHashCode3 = (iHashCode2 + (topTransparentFullscreenTaskData == null ? 0 : topTransparentFullscreenTaskData.hashCode())) * 31;
        Integer num2 = this.leftTiledTaskId;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.rightTiledTaskId;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str = this.uniqueDisplayId;
        return Boolean.hashCode(this.transientDesk) + ((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        int i = this.displayId;
        ArraySet arraySet = this.activeTasks;
        ArraySet arraySet2 = this.visibleTasks;
        ArraySet arraySet3 = this.minimizedTasks;
        ArraySet arraySet4 = this.closingTasks;
        ArrayList arrayList = this.freeformTasksInZOrder;
        Integer num = this.fullImmersiveTaskId;
        TopTransparentFullscreenTaskData topTransparentFullscreenTaskData = this.topTransparentFullscreenTaskData;
        Integer num2 = this.leftTiledTaskId;
        Integer num3 = this.rightTiledTaskId;
        String str = this.uniqueDisplayId;
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(this.deskId, i, "Desk(deskId=", ", displayId=", ", activeTasks=");
        sbM.append(arraySet);
        sbM.append(", visibleTasks=");
        sbM.append(arraySet2);
        sbM.append(", minimizedTasks=");
        sbM.append(arraySet3);
        sbM.append(", closingTasks=");
        sbM.append(arraySet4);
        sbM.append(", freeformTasksInZOrder=");
        sbM.append(arrayList);
        sbM.append(", fullImmersiveTaskId=");
        sbM.append(num);
        sbM.append(", topTransparentFullscreenTaskData=");
        sbM.append(topTransparentFullscreenTaskData);
        sbM.append(", leftTiledTaskId=");
        sbM.append(num2);
        sbM.append(", rightTiledTaskId=");
        sbM.append(num3);
        sbM.append(", uniqueDisplayId=");
        sbM.append(str);
        sbM.append(", transientDesk=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, this.transientDesk, ")");
    }
}
