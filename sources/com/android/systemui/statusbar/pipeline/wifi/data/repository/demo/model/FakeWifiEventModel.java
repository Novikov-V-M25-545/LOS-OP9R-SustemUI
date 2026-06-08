package com.android.systemui.statusbar.pipeline.wifi.data.repository.demo.model;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface FakeWifiEventModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CarrierMerged implements FakeWifiEventModel {
        public int activity;
        public boolean inflateSignalStrength;
        public int level;
        public int numberOfLevels;
        public int subscriptionId;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CarrierMerged)) {
                return false;
            }
            CarrierMerged carrierMerged = (CarrierMerged) obj;
            return this.subscriptionId == carrierMerged.subscriptionId && this.level == carrierMerged.level && this.numberOfLevels == carrierMerged.numberOfLevels && this.inflateSignalStrength == carrierMerged.inflateSignalStrength && this.activity == carrierMerged.activity;
        }

        public final int hashCode() {
            return Integer.hashCode(this.activity) + TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.numberOfLevels, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.level, Integer.hashCode(this.subscriptionId) * 31, 31), 31), 31, this.inflateSignalStrength);
        }

        public final String toString() {
            int i = this.subscriptionId;
            int i2 = this.level;
            int i3 = this.numberOfLevels;
            boolean z = this.inflateSignalStrength;
            int i4 = this.activity;
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "CarrierMerged(subscriptionId=", ", level=", ", numberOfLevels=");
            sbM.append(i3);
            sbM.append(", inflateSignalStrength=");
            sbM.append(z);
            sbM.append(", activity=");
            return FixedIntInsets$$ExternalSyntheticOutline0.m(sbM, i4, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Wifi implements FakeWifiEventModel {
        public int activity;
        public WifiNetworkModel.HotspotDeviceType hotspotDeviceType;
        public Integer level;
        public String ssid;
        public Boolean validated;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Wifi)) {
                return false;
            }
            Wifi wifi = (Wifi) obj;
            return Intrinsics.areEqual(this.level, wifi.level) && this.activity == wifi.activity && Intrinsics.areEqual(this.ssid, wifi.ssid) && Intrinsics.areEqual(this.validated, wifi.validated) && this.hotspotDeviceType == wifi.hotspotDeviceType;
        }

        public final int hashCode() {
            Integer num = this.level;
            int iM = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.activity, (num == null ? 0 : num.hashCode()) * 31, 31);
            String str = this.ssid;
            int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
            Boolean bool = this.validated;
            return this.hotspotDeviceType.hashCode() + ((iHashCode + (bool != null ? bool.hashCode() : 0)) * 31);
        }

        public final String toString() {
            return "Wifi(level=" + this.level + ", activity=" + this.activity + ", ssid=" + this.ssid + ", validated=" + this.validated + ", hotspotDeviceType=" + this.hotspotDeviceType + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class WifiDisabled implements FakeWifiEventModel {
        public static final WifiDisabled INSTANCE = new WifiDisabled();
    }
}
