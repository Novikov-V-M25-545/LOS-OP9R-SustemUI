package com.android.systemui.qs.tiles.base.shared.model;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface QSTileUIConfig {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Empty implements QSTileUIConfig {
        public static final Empty INSTANCE = new Empty();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Empty);
        }

        @Override // com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig
        public final int getIconRes() {
            return 0;
        }

        @Override // com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig
        public final int getLabelRes() {
            return 0;
        }

        public final int hashCode() {
            return 968923756;
        }

        public final String toString() {
            return "Empty";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Resource implements QSTileUIConfig {
        public final int iconRes;
        public final int labelRes;

        public Resource(int i, int i2) {
            this.iconRes = i;
            this.labelRes = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Resource)) {
                return false;
            }
            Resource resource = (Resource) obj;
            return this.iconRes == resource.iconRes && this.labelRes == resource.labelRes;
        }

        @Override // com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig
        public final int getIconRes() {
            return this.iconRes;
        }

        @Override // com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig
        public final int getLabelRes() {
            return this.labelRes;
        }

        public final int hashCode() {
            return Integer.hashCode(this.labelRes) + (Integer.hashCode(this.iconRes) * 31);
        }

        public final String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m(this.iconRes, this.labelRes, "Resource(iconRes=", ", labelRes=", ")");
        }
    }

    int getIconRes();

    int getLabelRes();
}
