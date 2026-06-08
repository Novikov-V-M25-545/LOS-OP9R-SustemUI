package com.android.systemui.bouncer.shared.model;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SecureLockDeviceBouncerActionButtonModel {
    public final Integer contentDescriptionId;
    public final int labelResId;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ConfirmStrongBiometricAuthButtonModel extends SecureLockDeviceBouncerActionButtonModel {
        public int contentDescId;
        public int labelResourceId;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ConfirmStrongBiometricAuthButtonModel)) {
                return false;
            }
            ConfirmStrongBiometricAuthButtonModel confirmStrongBiometricAuthButtonModel = (ConfirmStrongBiometricAuthButtonModel) obj;
            return this.labelResourceId == confirmStrongBiometricAuthButtonModel.labelResourceId && this.contentDescId == confirmStrongBiometricAuthButtonModel.contentDescId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.contentDescId) + (Integer.hashCode(this.labelResourceId) * 31);
        }

        public final String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m(this.labelResourceId, this.contentDescId, "ConfirmStrongBiometricAuthButtonModel(labelResourceId=", ", contentDescId=", ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TryAgainButtonModel extends SecureLockDeviceBouncerActionButtonModel {
        public int contentDescId;
        public int labelResourceId;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TryAgainButtonModel)) {
                return false;
            }
            TryAgainButtonModel tryAgainButtonModel = (TryAgainButtonModel) obj;
            return this.labelResourceId == tryAgainButtonModel.labelResourceId && this.contentDescId == tryAgainButtonModel.contentDescId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.contentDescId) + (Integer.hashCode(this.labelResourceId) * 31);
        }

        public final String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m(this.labelResourceId, this.contentDescId, "TryAgainButtonModel(labelResourceId=", ", contentDescId=", ")");
        }
    }

    public SecureLockDeviceBouncerActionButtonModel(int i, Integer num) {
        this.labelResId = i;
        this.contentDescriptionId = num;
    }
}
