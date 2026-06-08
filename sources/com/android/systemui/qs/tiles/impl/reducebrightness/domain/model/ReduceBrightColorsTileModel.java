package com.android.systemui.qs.tiles.impl.reducebrightness.domain.model;

import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ReduceBrightColorsTileModel {
    public boolean isEnabled;

    public final boolean equals(Object obj) {
        return (obj instanceof ReduceBrightColorsTileModel) && this.isEnabled == ((ReduceBrightColorsTileModel) obj).isEnabled;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isEnabled);
    }

    public final String toString() {
        return ClockEventController$$ExternalSyntheticOutline0.m("ReduceBrightColorsTileModel(isEnabled=", ")", this.isEnabled);
    }
}
