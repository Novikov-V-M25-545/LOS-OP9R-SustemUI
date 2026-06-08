package com.android.systemui.volume.panel.component.mediaoutput.ui.viewmodel;

import com.android.systemui.common.shared.model.Color;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ConnectedDeviceViewModel {
    public CharSequence deviceName;
    public Color.Resource deviceNameColor;
    public CharSequence label;
    public Color.Resource labelColor;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConnectedDeviceViewModel)) {
            return false;
        }
        ConnectedDeviceViewModel connectedDeviceViewModel = (ConnectedDeviceViewModel) obj;
        return this.label.equals(connectedDeviceViewModel.label) && this.labelColor.equals(connectedDeviceViewModel.labelColor) && Intrinsics.areEqual(this.deviceName, connectedDeviceViewModel.deviceName) && this.deviceNameColor.equals(connectedDeviceViewModel.deviceNameColor);
    }

    public final int hashCode() {
        int iHashCode = (this.labelColor.hashCode() + (this.label.hashCode() * 31)) * 31;
        CharSequence charSequence = this.deviceName;
        return this.deviceNameColor.hashCode() + ((iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31);
    }

    public final String toString() {
        CharSequence charSequence = this.label;
        Color.Resource resource = this.labelColor;
        CharSequence charSequence2 = this.deviceName;
        return "ConnectedDeviceViewModel(label=" + ((Object) charSequence) + ", labelColor=" + resource + ", deviceName=" + ((Object) charSequence2) + ", deviceNameColor=" + this.deviceNameColor + ")";
    }
}
