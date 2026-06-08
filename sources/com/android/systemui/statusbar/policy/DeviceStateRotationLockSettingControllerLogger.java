package com.android.systemui.statusbar.policy;

import com.android.systemui.log.LogBuffer;
import kotlin.collections.ArraysKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceStateRotationLockSettingControllerLogger {
    public int[] foldedStates;
    public int[] halfFoldedStates;
    public LogBuffer logBuffer;
    public int[] rearDisplayStates;
    public int[] unfoldedStates;

    public final String toDevicePostureString(int i) {
        return ArraysKt.contains(i, this.foldedStates) ? "Folded" : ArraysKt.contains(i, this.unfoldedStates) ? "Unfolded" : ArraysKt.contains(i, this.halfFoldedStates) ? "Half-Folded" : ArraysKt.contains(i, this.rearDisplayStates) ? "Rear display" : i == -1 ? "Uninitialized" : "Unknown";
    }
}
