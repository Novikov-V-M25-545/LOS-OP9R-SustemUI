package com.android.systemui.qs.tiles.impl.hearingdevices.domain.model;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HearingDevicesTileModel {
    public boolean isAnyActiveHearingDevice;
    public boolean isAnyPairedHearingDevice;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HearingDevicesTileModel)) {
            return false;
        }
        HearingDevicesTileModel hearingDevicesTileModel = (HearingDevicesTileModel) obj;
        return this.isAnyActiveHearingDevice == hearingDevicesTileModel.isAnyActiveHearingDevice && this.isAnyPairedHearingDevice == hearingDevicesTileModel.isAnyPairedHearingDevice;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isAnyPairedHearingDevice) + (Boolean.hashCode(this.isAnyActiveHearingDevice) * 31);
    }

    public final String toString() {
        return "HearingDevicesTileModel(isAnyActiveHearingDevice=" + this.isAnyActiveHearingDevice + ", isAnyPairedHearingDevice=" + this.isAnyPairedHearingDevice + ")";
    }
}
