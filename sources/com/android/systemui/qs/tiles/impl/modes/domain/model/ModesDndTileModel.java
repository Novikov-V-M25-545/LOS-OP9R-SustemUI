package com.android.systemui.qs.tiles.impl.modes.domain.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ModesDndTileModel {
    public String extraStatus;
    public boolean isActivated;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ModesDndTileModel)) {
            return false;
        }
        ModesDndTileModel modesDndTileModel = (ModesDndTileModel) obj;
        return this.isActivated == modesDndTileModel.isActivated && Intrinsics.areEqual(this.extraStatus, modesDndTileModel.extraStatus);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.isActivated) * 31;
        String str = this.extraStatus;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ModesDndTileModel(isActivated=" + this.isActivated + ", extraStatus=" + this.extraStatus + ")";
    }
}
