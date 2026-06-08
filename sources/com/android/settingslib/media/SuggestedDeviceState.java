package com.android.settingslib.media;

import android.media.SuggestedDeviceInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SuggestedDeviceState {
    public final int connectionState;
    public final SuggestedDeviceInfo suggestedDeviceInfo;

    public SuggestedDeviceState(SuggestedDeviceInfo suggestedDeviceInfo, int i) {
        this.suggestedDeviceInfo = suggestedDeviceInfo;
        this.connectionState = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuggestedDeviceState)) {
            return false;
        }
        SuggestedDeviceState suggestedDeviceState = (SuggestedDeviceState) obj;
        return Intrinsics.areEqual(this.suggestedDeviceInfo, suggestedDeviceState.suggestedDeviceInfo) && this.connectionState == suggestedDeviceState.connectionState;
    }

    public final int hashCode() {
        return Integer.hashCode(this.connectionState) + (this.suggestedDeviceInfo.hashCode() * 31);
    }

    public final String toString() {
        return "SuggestedDeviceState(suggestedDeviceInfo=" + this.suggestedDeviceInfo + ", connectionState=" + this.connectionState + ")";
    }
}
