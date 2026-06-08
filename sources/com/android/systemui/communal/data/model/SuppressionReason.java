package com.android.systemui.communal.data.model;

import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface SuppressionReason {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ReasonCarProjection implements SuppressionReason {
        public static final ReasonCarProjection INSTANCE = new ReasonCarProjection();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ReasonCarProjection);
        }

        @Override // com.android.systemui.communal.data.model.SuppressionReason
        public final int getSuppressedFeatures() {
            return 1;
        }

        public final int hashCode() {
            return -433527650;
        }

        public final String toString() {
            return "ReasonCarProjection";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ReasonDevicePolicy implements SuppressionReason {
        public static final ReasonDevicePolicy INSTANCE = new ReasonDevicePolicy();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ReasonDevicePolicy);
        }

        @Override // com.android.systemui.communal.data.model.SuppressionReason
        public final int getSuppressedFeatures() {
            return 7;
        }

        public final int hashCode() {
            return -265435027;
        }

        public final String toString() {
            return "ReasonDevicePolicy";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ReasonFlagDisabled implements SuppressionReason {
        public static final ReasonFlagDisabled INSTANCE = new ReasonFlagDisabled();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ReasonFlagDisabled);
        }

        @Override // com.android.systemui.communal.data.model.SuppressionReason
        public final int getSuppressedFeatures() {
            return 7;
        }

        public final int hashCode() {
            return 1502028621;
        }

        public final String toString() {
            return "ReasonFlagDisabled";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ReasonSecondaryUser implements SuppressionReason {
        public static final ReasonSecondaryUser INSTANCE = new ReasonSecondaryUser();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ReasonSecondaryUser);
        }

        @Override // com.android.systemui.communal.data.model.SuppressionReason
        public final int getSuppressedFeatures() {
            return 7;
        }

        public final int hashCode() {
            return 1008627386;
        }

        public final String toString() {
            return "ReasonSecondaryUser";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ReasonSettingDisabled implements SuppressionReason {
        public static final ReasonSettingDisabled INSTANCE = new ReasonSettingDisabled();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ReasonSettingDisabled);
        }

        @Override // com.android.systemui.communal.data.model.SuppressionReason
        public final int getSuppressedFeatures() {
            return 7;
        }

        public final int hashCode() {
            return 12806535;
        }

        public final String toString() {
            return "ReasonSettingDisabled";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ReasonUnknown implements SuppressionReason {
        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ReasonUnknown);
        }

        @Override // com.android.systemui.communal.data.model.SuppressionReason
        public final int getSuppressedFeatures() {
            return 7;
        }

        public final int hashCode() {
            return Integer.hashCode(7);
        }

        public final String toString() {
            return "ReasonUnknown(suppressedFeatures=7)";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ReasonUserLocked implements SuppressionReason {
        public static final ReasonUserLocked INSTANCE = new ReasonUserLocked();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ReasonUserLocked);
        }

        @Override // com.android.systemui.communal.data.model.SuppressionReason
        public final int getSuppressedFeatures() {
            return 7;
        }

        public final int hashCode() {
            return 1302529338;
        }

        public final String toString() {
            return "ReasonUserLocked";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ReasonWhenToAutoShow implements SuppressionReason {
        public int suppressedFeatures;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ReasonWhenToAutoShow) && this.suppressedFeatures == ((ReasonWhenToAutoShow) obj).suppressedFeatures;
        }

        @Override // com.android.systemui.communal.data.model.SuppressionReason
        public final int getSuppressedFeatures() {
            return this.suppressedFeatures;
        }

        public final int hashCode() {
            return Integer.hashCode(this.suppressedFeatures);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.suppressedFeatures, "ReasonWhenToAutoShow(suppressedFeatures=", ")");
        }
    }

    int getSuppressedFeatures();
}
