package com.android.systemui.bouncer.shared.model;

import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BouncerActionButtonModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EmergencyButtonModel extends BouncerActionButtonModel {
        public int labelResourceId;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof EmergencyButtonModel) && this.labelResourceId == ((EmergencyButtonModel) obj).labelResourceId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.labelResourceId);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.labelResourceId, "EmergencyButtonModel(labelResourceId=", ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ReturnToCallButtonModel extends BouncerActionButtonModel {
        public int labelResourceId;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ReturnToCallButtonModel) && this.labelResourceId == ((ReturnToCallButtonModel) obj).labelResourceId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.labelResourceId);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.labelResourceId, "ReturnToCallButtonModel(labelResourceId=", ")");
        }
    }

    public BouncerActionButtonModel(int i) {
    }
}
