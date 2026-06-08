package com.android.systemui.statusbar.pipeline.wifi.shared.model;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;
import java.lang.invoke.VarHandle;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WifiNetworkModel implements Diffable {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CarrierMerged extends WifiNetworkModel {
        public int level;
        public int numberOfLevels;
        public int subscriptionId;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public abstract class Companion {
            public static WifiNetworkModel of(int i, int i2, int i3) {
                if (i == -1) {
                    return new Invalid("Wifi network was carrier merged but had invalid sub ID");
                }
                if (i2 == -1 || i2 < 0 || i2 > i3) {
                    return new Invalid(TextFieldBuffer$$ExternalSyntheticOutline0.m("Wifi network was carrier merged but had invalid level. 0 <= wifi level <= ", i3, i2, " required; level was "));
                }
                CarrierMerged carrierMerged = new CarrierMerged();
                carrierMerged.subscriptionId = i;
                carrierMerged.level = i2;
                carrierMerged.numberOfLevels = i3;
                if (i2 != -1 && i2 >= 0 && i2 <= i3) {
                    if (i == -1) {
                        throw new IllegalArgumentException("Wifi network was carrier merged but had invalid sub ID. This should only be an issue if the caller incorrectly used `copy` to get a new instance. Please use the `of` method instead.");
                    }
                    VarHandle.storeStoreFence();
                    return carrierMerged;
                }
                throw new IllegalArgumentException(("Wifi network was carrier merged but had invalid level. 0 <= wifi level <= " + i3 + " required; level was " + i2).concat(". This should only be an issue if the caller incorrectly used `copy` to get a new instance. Please use the `of` method instead.").toString());
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CarrierMerged)) {
                return false;
            }
            CarrierMerged carrierMerged = (CarrierMerged) obj;
            return this.subscriptionId == carrierMerged.subscriptionId && this.level == carrierMerged.level && this.numberOfLevels == carrierMerged.numberOfLevels;
        }

        public final int hashCode() {
            return Integer.hashCode(this.numberOfLevels) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.level, Integer.hashCode(this.subscriptionId) * 31, 31);
        }

        @Override // com.android.systemui.log.table.Diffable
        public final void logDiffs(Diffable diffable, TableRowLogger tableRowLogger) {
            WifiNetworkModel wifiNetworkModel = (WifiNetworkModel) diffable;
            if (!(wifiNetworkModel instanceof CarrierMerged)) {
                logFull(tableRowLogger);
                return;
            }
            CarrierMerged carrierMerged = (CarrierMerged) wifiNetworkModel;
            int i = carrierMerged.subscriptionId;
            int i2 = this.subscriptionId;
            if (i != i2) {
                tableRowLogger.logChange(i2, "subscriptionId");
            }
            int i3 = carrierMerged.level;
            int i4 = this.level;
            if (i3 != i4) {
                tableRowLogger.logChange(i4, "level");
            }
            int i5 = carrierMerged.numberOfLevels;
            int i6 = this.numberOfLevels;
            if (i5 != i6) {
                tableRowLogger.logChange(i6, "maxLevel");
            }
        }

        @Override // com.android.systemui.log.table.Diffable
        public final void logFull(TableRowLogger tableRowLogger) {
            tableRowLogger.logChange("type", "CarrierMerged");
            tableRowLogger.logChange(this.subscriptionId, "subscriptionId");
            tableRowLogger.logChange("isValidated", true);
            tableRowLogger.logChange(this.level, "level");
            tableRowLogger.logChange(this.numberOfLevels, "maxLevel");
            tableRowLogger.logChange("ssid", (String) null);
            tableRowLogger.logChange("hotspot", (String) null);
        }

        public final String toString() {
            int i = this.subscriptionId;
            int i2 = this.level;
            return FixedIntInsets$$ExternalSyntheticOutline0.m(MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "CarrierMerged(subscriptionId=", ", level=", ", numberOfLevels="), this.numberOfLevels, ")");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class HotspotDeviceType {
        public static final /* synthetic */ HotspotDeviceType[] $VALUES;
        public static final HotspotDeviceType AUTO;
        public static final HotspotDeviceType INVALID;
        public static final HotspotDeviceType LAPTOP;
        public static final HotspotDeviceType NONE;
        public static final HotspotDeviceType PHONE;
        public static final HotspotDeviceType TABLET;
        public static final HotspotDeviceType UNKNOWN;
        public static final HotspotDeviceType WATCH;

        static {
            HotspotDeviceType hotspotDeviceType = new HotspotDeviceType("NONE", 0);
            NONE = hotspotDeviceType;
            HotspotDeviceType hotspotDeviceType2 = new HotspotDeviceType("UNKNOWN", 1);
            UNKNOWN = hotspotDeviceType2;
            HotspotDeviceType hotspotDeviceType3 = new HotspotDeviceType("PHONE", 2);
            PHONE = hotspotDeviceType3;
            HotspotDeviceType hotspotDeviceType4 = new HotspotDeviceType("TABLET", 3);
            TABLET = hotspotDeviceType4;
            HotspotDeviceType hotspotDeviceType5 = new HotspotDeviceType("LAPTOP", 4);
            LAPTOP = hotspotDeviceType5;
            HotspotDeviceType hotspotDeviceType6 = new HotspotDeviceType("WATCH", 5);
            WATCH = hotspotDeviceType6;
            HotspotDeviceType hotspotDeviceType7 = new HotspotDeviceType("AUTO", 6);
            AUTO = hotspotDeviceType7;
            HotspotDeviceType hotspotDeviceType8 = new HotspotDeviceType("INVALID", 7);
            INVALID = hotspotDeviceType8;
            HotspotDeviceType[] hotspotDeviceTypeArr = {hotspotDeviceType, hotspotDeviceType2, hotspotDeviceType3, hotspotDeviceType4, hotspotDeviceType5, hotspotDeviceType6, hotspotDeviceType7, hotspotDeviceType8};
            $VALUES = hotspotDeviceTypeArr;
            EnumEntriesKt.enumEntries(hotspotDeviceTypeArr);
        }

        public static HotspotDeviceType valueOf(String str) {
            return (HotspotDeviceType) Enum.valueOf(HotspotDeviceType.class, str);
        }

        public static HotspotDeviceType[] values() {
            return (HotspotDeviceType[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Inactive extends WifiNetworkModel {
        public final String inactiveReason;

        public Inactive(String str) {
            this.inactiveReason = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Inactive) && Intrinsics.areEqual(this.inactiveReason, ((Inactive) obj).inactiveReason);
        }

        public final int hashCode() {
            String str = this.inactiveReason;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // com.android.systemui.log.table.Diffable
        public final void logDiffs(Diffable diffable, TableRowLogger tableRowLogger) {
            WifiNetworkModel wifiNetworkModel = (WifiNetworkModel) diffable;
            if (!(wifiNetworkModel instanceof Inactive)) {
                logFull(tableRowLogger);
                return;
            }
            String str = ((Inactive) wifiNetworkModel).inactiveReason;
            String str2 = this.inactiveReason;
            if (Intrinsics.areEqual(str2, str)) {
                return;
            }
            tableRowLogger.logChange("type", "Inactive[reason=" + str2 + "]");
        }

        @Override // com.android.systemui.log.table.Diffable
        public final void logFull(TableRowLogger tableRowLogger) {
            tableRowLogger.logChange("type", "Inactive[reason=" + this.inactiveReason + "]");
            tableRowLogger.logChange("subscriptionId", (String) null);
            tableRowLogger.logChange("isValidated", false);
            tableRowLogger.logChange("level", (String) null);
            tableRowLogger.logChange("maxLevel", (String) null);
            tableRowLogger.logChange("ssid", (String) null);
            tableRowLogger.logChange("hotspot", (String) null);
        }

        public final String toString() {
            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("WifiNetwork.Inactive[reason=", this.inactiveReason, "]");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Invalid extends WifiNetworkModel {
        public final String invalidReason;

        public Invalid(String str) {
            this.invalidReason = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Invalid) && Intrinsics.areEqual(this.invalidReason, ((Invalid) obj).invalidReason);
        }

        public final int hashCode() {
            return this.invalidReason.hashCode();
        }

        @Override // com.android.systemui.log.table.Diffable
        public final void logDiffs(Diffable diffable, TableRowLogger tableRowLogger) {
            WifiNetworkModel wifiNetworkModel = (WifiNetworkModel) diffable;
            if (!(wifiNetworkModel instanceof Invalid)) {
                logFull(tableRowLogger);
                return;
            }
            String str = ((Invalid) wifiNetworkModel).invalidReason;
            String str2 = this.invalidReason;
            if (str2.equals(str)) {
                return;
            }
            tableRowLogger.logChange("type", "Unavailable[reason=" + str2 + "]");
        }

        @Override // com.android.systemui.log.table.Diffable
        public final void logFull(TableRowLogger tableRowLogger) {
            tableRowLogger.logChange("type", "Unavailable[reason=" + this.invalidReason + "]");
            tableRowLogger.logChange("subscriptionId", (String) null);
            tableRowLogger.logChange("isValidated", false);
            tableRowLogger.logChange("level", (String) null);
            tableRowLogger.logChange("maxLevel", (String) null);
            tableRowLogger.logChange("ssid", (String) null);
            tableRowLogger.logChange("hotspot", (String) null);
        }

        public final String toString() {
            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("WifiNetwork.Invalid[reason=", this.invalidReason, "]");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Unavailable extends WifiNetworkModel {
        public static final Unavailable INSTANCE = new Unavailable();

        @Override // com.android.systemui.log.table.Diffable
        public final void logDiffs(Diffable diffable, TableRowLogger tableRowLogger) {
            if (((WifiNetworkModel) diffable) instanceof Unavailable) {
                return;
            }
            logFull(tableRowLogger);
        }

        @Override // com.android.systemui.log.table.Diffable
        public final void logFull(TableRowLogger tableRowLogger) {
            tableRowLogger.logChange("type", "Unavailable");
            tableRowLogger.logChange("subscriptionId", (String) null);
            tableRowLogger.logChange("isValidated", false);
            tableRowLogger.logChange("level", (String) null);
            tableRowLogger.logChange("maxLevel", (String) null);
            tableRowLogger.logChange("ssid", (String) null);
            tableRowLogger.logChange("hotspot", (String) null);
        }

        public final String toString() {
            return "WifiNetwork.Unavailable";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Active extends WifiNetworkModel {
        public HotspotDeviceType hotspotDeviceType;
        public boolean isValidated;
        public int level;
        public String ssid;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Active)) {
                return false;
            }
            Active active = (Active) obj;
            return this.isValidated == active.isValidated && this.level == active.level && Intrinsics.areEqual(this.ssid, active.ssid) && this.hotspotDeviceType == active.hotspotDeviceType;
        }

        public final int hashCode() {
            int iM = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.level, Boolean.hashCode(this.isValidated) * 31, 31);
            String str = this.ssid;
            return this.hotspotDeviceType.hashCode() + ((iM + (str == null ? 0 : str.hashCode())) * 31);
        }

        @Override // com.android.systemui.log.table.Diffable
        public final void logDiffs(Diffable diffable, TableRowLogger tableRowLogger) {
            WifiNetworkModel wifiNetworkModel = (WifiNetworkModel) diffable;
            String str = this.ssid;
            if (!(wifiNetworkModel instanceof Active)) {
                logFull(tableRowLogger);
                return;
            }
            Active active = (Active) wifiNetworkModel;
            boolean z = active.isValidated;
            boolean z2 = this.isValidated;
            if (z != z2) {
                tableRowLogger.logChange("isValidated", z2);
            }
            int i = active.level;
            int i2 = this.level;
            if (i != i2) {
                tableRowLogger.logChange(i2, "level");
            }
            if (!Intrinsics.areEqual(active.ssid, str)) {
                tableRowLogger.logChange("ssid", str);
            }
            HotspotDeviceType hotspotDeviceType = active.hotspotDeviceType;
            HotspotDeviceType hotspotDeviceType2 = this.hotspotDeviceType;
            if (hotspotDeviceType != hotspotDeviceType2) {
                tableRowLogger.logChange("hotspot", hotspotDeviceType2.name());
            }
        }

        @Override // com.android.systemui.log.table.Diffable
        public final void logFull(TableRowLogger tableRowLogger) {
            tableRowLogger.logChange("type", "Active");
            tableRowLogger.logChange("subscriptionId", (String) null);
            tableRowLogger.logChange("isValidated", this.isValidated);
            tableRowLogger.logChange(this.level, "level");
            tableRowLogger.logChange("maxLevel", (String) null);
            tableRowLogger.logChange("ssid", this.ssid);
            tableRowLogger.logChange("hotspot", this.hotspotDeviceType.name());
        }

        public final String toString() {
            return "Active(isValidated=" + this.isValidated + ", level=" + this.level + ", ssid=" + this.ssid + ", hotspotDeviceType=" + this.hotspotDeviceType + ")";
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public abstract class Companion {
            public static WifiNetworkModel of(boolean z, int i, String str, HotspotDeviceType hotspotDeviceType) {
                if (i == -1 || i < 0 || i >= 5) {
                    return new Inactive(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Wifi network was active but had invalid level. 0 <= wifi level <= 4 required; level was "));
                }
                Active active = new Active();
                active.isValidated = z;
                active.level = i;
                active.ssid = str;
                active.hotspotDeviceType = hotspotDeviceType;
                if (i != -1 && i >= 0 && i < 5) {
                    VarHandle.storeStoreFence();
                    return active;
                }
                throw new IllegalArgumentException(("Wifi network was active but had invalid level. 0 <= wifi level <= 4 required; level was " + i).concat(". This should only be an issue if the caller incorrectly used `copy` to get a new instance. Please use the `of` method instead.").toString());
            }

            public static /* synthetic */ void getMAX_VALID_LEVEL$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
            }
        }
    }
}
