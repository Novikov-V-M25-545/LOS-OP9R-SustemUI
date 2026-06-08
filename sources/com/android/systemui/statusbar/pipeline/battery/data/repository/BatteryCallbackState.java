package com.android.systemui.statusbar.pipeline.battery.data.repository;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BatteryCallbackState {
    public final boolean isBatteryDefenderEnabled;
    public final boolean isIncompatibleCharging;
    public final boolean isPluggedIn;
    public final boolean isPowerSaveEnabled;
    public final boolean isStateUnknown;
    public final Integer level;

    public /* synthetic */ BatteryCallbackState(int i) {
        this(null, false, false, false, (i & 32) == 0, false);
    }

    public static BatteryCallbackState copy$default(BatteryCallbackState batteryCallbackState, Integer num, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        if ((i & 1) != 0) {
            num = batteryCallbackState.level;
        }
        Integer num2 = num;
        if ((i & 2) != 0) {
            z = batteryCallbackState.isPluggedIn;
        }
        boolean z5 = z;
        if ((i & 4) != 0) {
            z2 = batteryCallbackState.isPowerSaveEnabled;
        }
        boolean z6 = z2;
        batteryCallbackState.getClass();
        if ((i & 16) != 0) {
            z3 = batteryCallbackState.isBatteryDefenderEnabled;
        }
        boolean z7 = z3;
        boolean z8 = (i & 32) != 0 ? batteryCallbackState.isStateUnknown : false;
        if ((i & 64) != 0) {
            z4 = batteryCallbackState.isIncompatibleCharging;
        }
        batteryCallbackState.getClass();
        return new BatteryCallbackState(num2, z5, z6, z7, z8, z4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BatteryCallbackState)) {
            return false;
        }
        BatteryCallbackState batteryCallbackState = (BatteryCallbackState) obj;
        return Intrinsics.areEqual(this.level, batteryCallbackState.level) && this.isPluggedIn == batteryCallbackState.isPluggedIn && this.isPowerSaveEnabled == batteryCallbackState.isPowerSaveEnabled && this.isBatteryDefenderEnabled == batteryCallbackState.isBatteryDefenderEnabled && this.isStateUnknown == batteryCallbackState.isStateUnknown && this.isIncompatibleCharging == batteryCallbackState.isIncompatibleCharging;
    }

    public final int hashCode() {
        Integer num = this.level;
        return Boolean.hashCode(this.isIncompatibleCharging) + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m((num == null ? 0 : num.hashCode()) * 31, 31, this.isPluggedIn), 31, this.isPowerSaveEnabled), 31, false), 31, this.isBatteryDefenderEnabled), 31, this.isStateUnknown);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BatteryCallbackState(level=");
        sb.append(this.level);
        sb.append(", isPluggedIn=");
        sb.append(this.isPluggedIn);
        sb.append(", isPowerSaveEnabled=");
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", isExtremePowerSaveEnabled=false, isBatteryDefenderEnabled=", ", isStateUnknown=", sb, this.isPowerSaveEnabled, this.isBatteryDefenderEnabled);
        return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", isIncompatibleCharging=", ")", sb, this.isStateUnknown, this.isIncompatibleCharging);
    }

    public BatteryCallbackState(Integer num, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.level = num;
        this.isPluggedIn = z;
        this.isPowerSaveEnabled = z2;
        this.isBatteryDefenderEnabled = z3;
        this.isStateUnknown = z4;
        this.isIncompatibleCharging = z5;
    }
}
