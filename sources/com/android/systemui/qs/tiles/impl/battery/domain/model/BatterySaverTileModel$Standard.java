package com.android.systemui.qs.tiles.impl.battery.domain.model;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BatterySaverTileModel$Standard {
    public boolean isPluggedIn;
    public boolean isPowerSaving;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BatterySaverTileModel$Standard)) {
            return false;
        }
        BatterySaverTileModel$Standard batterySaverTileModel$Standard = (BatterySaverTileModel$Standard) obj;
        return this.isPluggedIn == batterySaverTileModel$Standard.isPluggedIn && this.isPowerSaving == batterySaverTileModel$Standard.isPowerSaving;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isPowerSaving) + (Boolean.hashCode(this.isPluggedIn) * 31);
    }

    public final String toString() {
        return "Standard(isPluggedIn=" + this.isPluggedIn + ", isPowerSaving=" + this.isPowerSaving + ")";
    }
}
