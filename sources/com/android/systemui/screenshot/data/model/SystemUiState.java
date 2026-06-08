package com.android.systemui.screenshot.data.model;

import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemUiState {
    public boolean shadeExpanded;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SystemUiState) && this.shadeExpanded == ((SystemUiState) obj).shadeExpanded;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.shadeExpanded);
    }

    public final String toString() {
        return ClockEventController$$ExternalSyntheticOutline0.m("SystemUiState(shadeExpanded=", ")", this.shadeExpanded);
    }
}
