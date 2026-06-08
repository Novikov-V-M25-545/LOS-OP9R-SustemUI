package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CallbackEvent;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptySet;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TelephonyCallbackState {
    public final Set addedCallbackModes;
    public final CallbackEvent.OnCarrierNetworkChange onCarrierNetworkChange;
    public final CallbackEvent.OnCarrierRoamingNtnModeChanged onCarrierRoamingNtnModeChanged;
    public final CallbackEvent.OnCarrierRoamingNtnSignalStrengthChanged onCarrierRoamingNtnSignalStrengthChanged;
    public final CallbackEvent.OnDataActivity onDataActivity;
    public final CallbackEvent.OnDataConnectionStateChanged onDataConnectionStateChanged;
    public final CallbackEvent.OnDataEnabledChanged onDataEnabledChanged;
    public final CallbackEvent.OnDisplayInfoChanged onDisplayInfoChanged;
    public final CallbackEvent.OnServiceStateChanged onServiceStateChanged;
    public final CallbackEvent.OnSignalStrengthChanged onSignalStrengthChanged;
    public final Set removedCallbackModes;

    /* JADX WARN: Illegal instructions before constructor call */
    public TelephonyCallbackState() {
        EmptySet emptySet = EmptySet.INSTANCE;
        this(null, null, null, null, null, null, null, null, null, emptySet, emptySet);
    }

    public static TelephonyCallbackState copy$default(TelephonyCallbackState telephonyCallbackState, CallbackEvent.OnDataActivity onDataActivity, CallbackEvent.OnCarrierNetworkChange onCarrierNetworkChange, CallbackEvent.OnCarrierRoamingNtnModeChanged onCarrierRoamingNtnModeChanged, CallbackEvent.OnDataConnectionStateChanged onDataConnectionStateChanged, CallbackEvent.OnDataEnabledChanged onDataEnabledChanged, CallbackEvent.OnDisplayInfoChanged onDisplayInfoChanged, CallbackEvent.OnServiceStateChanged onServiceStateChanged, CallbackEvent.OnSignalStrengthChanged onSignalStrengthChanged, CallbackEvent.OnCarrierRoamingNtnSignalStrengthChanged onCarrierRoamingNtnSignalStrengthChanged, Set set, Set set2, int i) {
        if ((i & 1) != 0) {
            onDataActivity = telephonyCallbackState.onDataActivity;
        }
        CallbackEvent.OnDataActivity onDataActivity2 = onDataActivity;
        if ((i & 2) != 0) {
            onCarrierNetworkChange = telephonyCallbackState.onCarrierNetworkChange;
        }
        CallbackEvent.OnCarrierNetworkChange onCarrierNetworkChange2 = onCarrierNetworkChange;
        if ((i & 4) != 0) {
            onCarrierRoamingNtnModeChanged = telephonyCallbackState.onCarrierRoamingNtnModeChanged;
        }
        return new TelephonyCallbackState(onDataActivity2, onCarrierNetworkChange2, onCarrierRoamingNtnModeChanged, (i & 8) != 0 ? telephonyCallbackState.onDataConnectionStateChanged : onDataConnectionStateChanged, (i & 16) != 0 ? telephonyCallbackState.onDataEnabledChanged : onDataEnabledChanged, (i & 32) != 0 ? telephonyCallbackState.onDisplayInfoChanged : onDisplayInfoChanged, (i & 64) != 0 ? telephonyCallbackState.onServiceStateChanged : onServiceStateChanged, (i & 128) != 0 ? telephonyCallbackState.onSignalStrengthChanged : onSignalStrengthChanged, (i & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 ? telephonyCallbackState.onCarrierRoamingNtnSignalStrengthChanged : onCarrierRoamingNtnSignalStrengthChanged, (i & 512) != 0 ? telephonyCallbackState.addedCallbackModes : set, (i & LineageHardwareManager.FEATURE_VIBRATOR) != 0 ? telephonyCallbackState.removedCallbackModes : set2);
    }

    public final TelephonyCallbackState applyEvent(CallbackEvent callbackEvent) {
        if (callbackEvent instanceof CallbackEvent.OnCarrierNetworkChange) {
            return copy$default(this, null, (CallbackEvent.OnCarrierNetworkChange) callbackEvent, null, null, null, null, null, null, null, null, null, 2045);
        }
        if (callbackEvent instanceof CallbackEvent.OnCarrierRoamingNtnModeChanged) {
            return copy$default(this, null, null, (CallbackEvent.OnCarrierRoamingNtnModeChanged) callbackEvent, null, null, null, null, null, null, null, null, 2043);
        }
        if (callbackEvent instanceof CallbackEvent.OnDataActivity) {
            return copy$default(this, (CallbackEvent.OnDataActivity) callbackEvent, null, null, null, null, null, null, null, null, null, null, 2046);
        }
        if (callbackEvent instanceof CallbackEvent.OnDataConnectionStateChanged) {
            return copy$default(this, null, null, null, (CallbackEvent.OnDataConnectionStateChanged) callbackEvent, null, null, null, null, null, null, null, 2039);
        }
        if (callbackEvent instanceof CallbackEvent.OnDataEnabledChanged) {
            return copy$default(this, null, null, null, null, (CallbackEvent.OnDataEnabledChanged) callbackEvent, null, null, null, null, null, null, 2031);
        }
        if (callbackEvent instanceof CallbackEvent.OnDisplayInfoChanged) {
            return copy$default(this, null, null, null, null, null, (CallbackEvent.OnDisplayInfoChanged) callbackEvent, null, null, null, null, null, 2015);
        }
        if (callbackEvent instanceof CallbackEvent.OnServiceStateChanged) {
            return copy$default(this, null, null, null, null, null, null, (CallbackEvent.OnServiceStateChanged) callbackEvent, null, null, null, null, 1983);
        }
        if (callbackEvent instanceof CallbackEvent.OnSignalStrengthChanged) {
            return copy$default(this, null, null, null, null, null, null, null, (CallbackEvent.OnSignalStrengthChanged) callbackEvent, null, null, null, 1919);
        }
        if (callbackEvent instanceof CallbackEvent.OnCarrierRoamingNtnSignalStrengthChanged) {
            return copy$default(this, null, null, null, null, null, null, null, null, (CallbackEvent.OnCarrierRoamingNtnSignalStrengthChanged) callbackEvent, null, null, 1791);
        }
        if (callbackEvent instanceof CallbackEvent.OnCallBackModeStarted) {
            Set set = this.removedCallbackModes;
            int i = ((CallbackEvent.OnCallBackModeStarted) callbackEvent).type;
            return copy$default(this, null, null, null, null, null, null, null, null, null, !set.contains(Integer.valueOf(i)) ? SetsKt.plus(this.addedCallbackModes, Integer.valueOf(i)) : this.addedCallbackModes, !this.addedCallbackModes.contains(Integer.valueOf(i)) ? SetsKt.minus(this.removedCallbackModes, Integer.valueOf(i)) : this.removedCallbackModes, 511);
        }
        if (!(callbackEvent instanceof CallbackEvent.OnCallBackModeStopped)) {
            throw new NoWhenBranchMatchedException();
        }
        Set set2 = this.removedCallbackModes;
        int i2 = ((CallbackEvent.OnCallBackModeStopped) callbackEvent).type;
        return copy$default(this, null, null, null, null, null, null, null, null, null, !set2.contains(Integer.valueOf(i2)) ? SetsKt.minus(this.addedCallbackModes, Integer.valueOf(i2)) : this.addedCallbackModes, !this.addedCallbackModes.contains(Integer.valueOf(i2)) ? SetsKt.plus(this.removedCallbackModes, Integer.valueOf(i2)) : this.removedCallbackModes, 511);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TelephonyCallbackState)) {
            return false;
        }
        TelephonyCallbackState telephonyCallbackState = (TelephonyCallbackState) obj;
        return Intrinsics.areEqual(this.onDataActivity, telephonyCallbackState.onDataActivity) && Intrinsics.areEqual(this.onCarrierNetworkChange, telephonyCallbackState.onCarrierNetworkChange) && Intrinsics.areEqual(this.onCarrierRoamingNtnModeChanged, telephonyCallbackState.onCarrierRoamingNtnModeChanged) && Intrinsics.areEqual(this.onDataConnectionStateChanged, telephonyCallbackState.onDataConnectionStateChanged) && Intrinsics.areEqual(this.onDataEnabledChanged, telephonyCallbackState.onDataEnabledChanged) && Intrinsics.areEqual(this.onDisplayInfoChanged, telephonyCallbackState.onDisplayInfoChanged) && Intrinsics.areEqual(this.onServiceStateChanged, telephonyCallbackState.onServiceStateChanged) && Intrinsics.areEqual(this.onSignalStrengthChanged, telephonyCallbackState.onSignalStrengthChanged) && Intrinsics.areEqual(this.onCarrierRoamingNtnSignalStrengthChanged, telephonyCallbackState.onCarrierRoamingNtnSignalStrengthChanged) && Intrinsics.areEqual(this.addedCallbackModes, telephonyCallbackState.addedCallbackModes) && Intrinsics.areEqual(this.removedCallbackModes, telephonyCallbackState.removedCallbackModes);
    }

    public final int hashCode() {
        CallbackEvent.OnDataActivity onDataActivity = this.onDataActivity;
        int iHashCode = (onDataActivity == null ? 0 : Integer.hashCode(onDataActivity.direction)) * 31;
        CallbackEvent.OnCarrierNetworkChange onCarrierNetworkChange = this.onCarrierNetworkChange;
        int iHashCode2 = (iHashCode + (onCarrierNetworkChange == null ? 0 : Boolean.hashCode(onCarrierNetworkChange.active))) * 31;
        CallbackEvent.OnCarrierRoamingNtnModeChanged onCarrierRoamingNtnModeChanged = this.onCarrierRoamingNtnModeChanged;
        int iHashCode3 = (iHashCode2 + (onCarrierRoamingNtnModeChanged == null ? 0 : Boolean.hashCode(onCarrierRoamingNtnModeChanged.active))) * 31;
        CallbackEvent.OnDataConnectionStateChanged onDataConnectionStateChanged = this.onDataConnectionStateChanged;
        int iHashCode4 = (iHashCode3 + (onDataConnectionStateChanged == null ? 0 : Integer.hashCode(onDataConnectionStateChanged.dataState))) * 31;
        CallbackEvent.OnDataEnabledChanged onDataEnabledChanged = this.onDataEnabledChanged;
        int iHashCode5 = (iHashCode4 + (onDataEnabledChanged == null ? 0 : Boolean.hashCode(onDataEnabledChanged.enabled))) * 31;
        CallbackEvent.OnDisplayInfoChanged onDisplayInfoChanged = this.onDisplayInfoChanged;
        int iHashCode6 = (iHashCode5 + (onDisplayInfoChanged == null ? 0 : onDisplayInfoChanged.telephonyDisplayInfo.hashCode())) * 31;
        CallbackEvent.OnServiceStateChanged onServiceStateChanged = this.onServiceStateChanged;
        int iHashCode7 = (iHashCode6 + (onServiceStateChanged == null ? 0 : onServiceStateChanged.serviceState.hashCode())) * 31;
        CallbackEvent.OnSignalStrengthChanged onSignalStrengthChanged = this.onSignalStrengthChanged;
        int iHashCode8 = (iHashCode7 + (onSignalStrengthChanged == null ? 0 : onSignalStrengthChanged.signalStrength.hashCode())) * 31;
        CallbackEvent.OnCarrierRoamingNtnSignalStrengthChanged onCarrierRoamingNtnSignalStrengthChanged = this.onCarrierRoamingNtnSignalStrengthChanged;
        return this.removedCallbackModes.hashCode() + ((this.addedCallbackModes.hashCode() + ((iHashCode8 + (onCarrierRoamingNtnSignalStrengthChanged != null ? onCarrierRoamingNtnSignalStrengthChanged.signalStrength.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "TelephonyCallbackState(onDataActivity=" + this.onDataActivity + ", onCarrierNetworkChange=" + this.onCarrierNetworkChange + ", onCarrierRoamingNtnModeChanged=" + this.onCarrierRoamingNtnModeChanged + ", onDataConnectionStateChanged=" + this.onDataConnectionStateChanged + ", onDataEnabledChanged=" + this.onDataEnabledChanged + ", onDisplayInfoChanged=" + this.onDisplayInfoChanged + ", onServiceStateChanged=" + this.onServiceStateChanged + ", onSignalStrengthChanged=" + this.onSignalStrengthChanged + ", onCarrierRoamingNtnSignalStrengthChanged=" + this.onCarrierRoamingNtnSignalStrengthChanged + ", addedCallbackModes=" + this.addedCallbackModes + ", removedCallbackModes=" + this.removedCallbackModes + ")";
    }

    public TelephonyCallbackState(CallbackEvent.OnDataActivity onDataActivity, CallbackEvent.OnCarrierNetworkChange onCarrierNetworkChange, CallbackEvent.OnCarrierRoamingNtnModeChanged onCarrierRoamingNtnModeChanged, CallbackEvent.OnDataConnectionStateChanged onDataConnectionStateChanged, CallbackEvent.OnDataEnabledChanged onDataEnabledChanged, CallbackEvent.OnDisplayInfoChanged onDisplayInfoChanged, CallbackEvent.OnServiceStateChanged onServiceStateChanged, CallbackEvent.OnSignalStrengthChanged onSignalStrengthChanged, CallbackEvent.OnCarrierRoamingNtnSignalStrengthChanged onCarrierRoamingNtnSignalStrengthChanged, Set set, Set set2) {
        this.onDataActivity = onDataActivity;
        this.onCarrierNetworkChange = onCarrierNetworkChange;
        this.onCarrierRoamingNtnModeChanged = onCarrierRoamingNtnModeChanged;
        this.onDataConnectionStateChanged = onDataConnectionStateChanged;
        this.onDataEnabledChanged = onDataEnabledChanged;
        this.onDisplayInfoChanged = onDisplayInfoChanged;
        this.onServiceStateChanged = onServiceStateChanged;
        this.onSignalStrengthChanged = onSignalStrengthChanged;
        this.onCarrierRoamingNtnSignalStrengthChanged = onCarrierRoamingNtnSignalStrengthChanged;
        this.addedCallbackModes = set;
        this.removedCallbackModes = set2;
    }
}
