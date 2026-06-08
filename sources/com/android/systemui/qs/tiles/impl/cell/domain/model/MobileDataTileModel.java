package com.android.systemui.qs.tiles.impl.cell.domain.model;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileDataTileModel {
    public final MobileDataTileIcon icon;
    public final boolean isEnabled;
    public final boolean isSimActive;

    public MobileDataTileModel(boolean z, boolean z2, MobileDataTileIcon mobileDataTileIcon) {
        this.isSimActive = z;
        this.isEnabled = z2;
        this.icon = mobileDataTileIcon;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MobileDataTileModel)) {
            return false;
        }
        MobileDataTileModel mobileDataTileModel = (MobileDataTileModel) obj;
        return this.isSimActive == mobileDataTileModel.isSimActive && this.isEnabled == mobileDataTileModel.isEnabled && this.icon.equals(mobileDataTileModel.icon);
    }

    public final int hashCode() {
        return this.icon.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isSimActive) * 31, 31, this.isEnabled);
    }

    public final String toString() {
        StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m("MobileDataTileModel(isSimActive=", ", isEnabled=", ", icon=", this.isSimActive, this.isEnabled);
        sbM.append(this.icon);
        sbM.append(")");
        return sbM.toString();
    }
}
