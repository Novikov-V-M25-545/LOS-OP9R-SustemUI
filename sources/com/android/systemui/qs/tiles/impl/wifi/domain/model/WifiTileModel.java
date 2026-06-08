package com.android.systemui.qs.tiles.impl.wifi.domain.model;

import com.android.systemui.statusbar.pipeline.wifi.ui.model.WifiTileIconModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface WifiTileModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Active implements WifiTileModel {
        public final WifiTileIconModel icon;
        public final CharSequence secondaryLabel;

        public Active(WifiTileIconModel wifiTileIconModel, CharSequence charSequence) {
            this.icon = wifiTileIconModel;
            this.secondaryLabel = charSequence;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Active)) {
                return false;
            }
            Active active = (Active) obj;
            return Intrinsics.areEqual(this.icon, active.icon) && Intrinsics.areEqual(this.secondaryLabel, active.secondaryLabel);
        }

        @Override // com.android.systemui.qs.tiles.impl.wifi.domain.model.WifiTileModel
        public final WifiTileIconModel getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.qs.tiles.impl.wifi.domain.model.WifiTileModel
        public final CharSequence getSecondaryLabel() {
            return this.secondaryLabel;
        }

        public final int hashCode() {
            int iHashCode = Integer.hashCode(this.icon.resId) * 31;
            CharSequence charSequence = this.secondaryLabel;
            return iHashCode + (charSequence == null ? 0 : charSequence.hashCode());
        }

        public final String toString() {
            return "Active(icon=" + this.icon + ", secondaryLabel=" + ((Object) this.secondaryLabel) + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Inactive implements WifiTileModel {
        public final WifiTileIconModel icon;
        public final CharSequence secondaryLabel;

        public Inactive(WifiTileIconModel wifiTileIconModel, CharSequence charSequence) {
            this.icon = wifiTileIconModel;
            this.secondaryLabel = charSequence;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Inactive)) {
                return false;
            }
            Inactive inactive = (Inactive) obj;
            return Intrinsics.areEqual(this.icon, inactive.icon) && Intrinsics.areEqual(this.secondaryLabel, inactive.secondaryLabel);
        }

        @Override // com.android.systemui.qs.tiles.impl.wifi.domain.model.WifiTileModel
        public final WifiTileIconModel getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.qs.tiles.impl.wifi.domain.model.WifiTileModel
        public final CharSequence getSecondaryLabel() {
            return this.secondaryLabel;
        }

        public final int hashCode() {
            int iHashCode = Integer.hashCode(this.icon.resId) * 31;
            CharSequence charSequence = this.secondaryLabel;
            return iHashCode + (charSequence == null ? 0 : charSequence.hashCode());
        }

        public final String toString() {
            return "Inactive(icon=" + this.icon + ", secondaryLabel=" + ((Object) this.secondaryLabel) + ")";
        }
    }

    WifiTileIconModel getIcon();

    CharSequence getSecondaryLabel();
}
