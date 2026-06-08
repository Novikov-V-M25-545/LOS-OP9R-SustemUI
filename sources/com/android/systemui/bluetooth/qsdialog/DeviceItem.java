package com.android.systemui.bluetooth.qsdialog;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.room.TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceItem {
    public String actionAccessibilityLabel;
    public int actionIconAccessibilityLabelRes;
    public int actionIconRes;
    public Integer background;
    public CachedBluetoothDevice cachedBluetoothDevice;
    public String connectionSummary;
    public String deviceName;
    public Pair iconWithDescription;
    public boolean isActive;
    public boolean isEnabled;
    public DeviceItemType type;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceItem)) {
            return false;
        }
        DeviceItem deviceItem = (DeviceItem) obj;
        return this.type == deviceItem.type && Intrinsics.areEqual(this.cachedBluetoothDevice, deviceItem.cachedBluetoothDevice) && Intrinsics.areEqual(this.deviceName, deviceItem.deviceName) && Intrinsics.areEqual(this.connectionSummary, deviceItem.connectionSummary) && Intrinsics.areEqual(this.iconWithDescription, deviceItem.iconWithDescription) && Intrinsics.areEqual(this.background, deviceItem.background) && this.isEnabled == deviceItem.isEnabled && Intrinsics.areEqual(this.actionAccessibilityLabel, deviceItem.actionAccessibilityLabel) && this.isActive == deviceItem.isActive && this.actionIconRes == deviceItem.actionIconRes && this.actionIconAccessibilityLabelRes == deviceItem.actionIconAccessibilityLabelRes;
    }

    public final int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.cachedBluetoothDevice.hashCode() + (this.type.hashCode() * 31)) * 31, this.deviceName, 31), this.connectionSummary, 31);
        Pair pair = this.iconWithDescription;
        int iHashCode = (iM + (pair == null ? 0 : pair.hashCode())) * 31;
        Integer num = this.background;
        return Integer.hashCode(this.actionIconAccessibilityLabelRes) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.actionIconRes, TransitionData$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m((iHashCode + (num != null ? num.hashCode() : 0)) * 31, 31, this.isEnabled), this.actionAccessibilityLabel, 31), 31, this.isActive), 31);
    }

    public final String toString() {
        DeviceItemType deviceItemType = this.type;
        CachedBluetoothDevice cachedBluetoothDevice = this.cachedBluetoothDevice;
        String str = this.deviceName;
        String str2 = this.connectionSummary;
        Pair pair = this.iconWithDescription;
        Integer num = this.background;
        boolean z = this.isEnabled;
        String str3 = this.actionAccessibilityLabel;
        boolean z2 = this.isActive;
        int i = this.actionIconRes;
        int i2 = this.actionIconAccessibilityLabelRes;
        StringBuilder sb = new StringBuilder("DeviceItem(type=");
        sb.append(deviceItemType);
        sb.append(", cachedBluetoothDevice=");
        sb.append(cachedBluetoothDevice);
        sb.append(", deviceName=");
        TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sb, str, ", connectionSummary=", str2, ", iconWithDescription=");
        sb.append(pair);
        sb.append(", background=");
        sb.append(num);
        sb.append(", isEnabled=");
        sb.append(z);
        sb.append(", actionAccessibilityLabel=");
        sb.append(str3);
        sb.append(", isActive=");
        sb.append(z2);
        sb.append(", actionIconRes=");
        sb.append(i);
        sb.append(", actionIconAccessibilityLabelRes=");
        return FixedIntInsets$$ExternalSyntheticOutline0.m(sb, i2, ")");
    }
}
