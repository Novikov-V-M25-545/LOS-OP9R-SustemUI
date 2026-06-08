package com.android.systemui.common.shared.model;

import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface PackageChangeModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Changed implements PackageChangeModel {
        public String packageName;
        public int packageUid;
        public long timeMillis;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Changed)) {
                return false;
            }
            Changed changed = (Changed) obj;
            return Intrinsics.areEqual(this.packageName, changed.packageName) && this.packageUid == changed.packageUid && this.timeMillis == changed.timeMillis;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public final String getPackageName() {
            return this.packageName;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public final int getPackageUid() {
            return this.packageUid;
        }

        public final int hashCode() {
            return Long.hashCode(this.timeMillis) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.packageUid, this.packageName.hashCode() * 31, 31);
        }

        public final String toString() {
            String str = this.packageName;
            return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.timeMillis, ")", ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(this.packageUid, "Changed(packageName=", str, ", packageUid=", ", timeMillis="));
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Empty implements PackageChangeModel {
        public static final Empty INSTANCE = new Empty();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Empty);
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public final String getPackageName() {
            return "";
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public final int getPackageUid() {
            return 0;
        }

        public final int hashCode() {
            return 1254368764;
        }

        public final String toString() {
            return "Empty";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Installed implements PackageChangeModel {
        public String packageName;
        public int packageUid;
        public long timeMillis;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Installed)) {
                return false;
            }
            Installed installed = (Installed) obj;
            return Intrinsics.areEqual(this.packageName, installed.packageName) && this.packageUid == installed.packageUid && this.timeMillis == installed.timeMillis;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public final String getPackageName() {
            return this.packageName;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public final int getPackageUid() {
            return this.packageUid;
        }

        public final int hashCode() {
            return Long.hashCode(this.timeMillis) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.packageUid, this.packageName.hashCode() * 31, 31);
        }

        public final String toString() {
            String str = this.packageName;
            return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.timeMillis, ")", ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(this.packageUid, "Installed(packageName=", str, ", packageUid=", ", timeMillis="));
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Uninstalled implements PackageChangeModel {
        public String packageName;
        public int packageUid;
        public long timeMillis;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Uninstalled)) {
                return false;
            }
            Uninstalled uninstalled = (Uninstalled) obj;
            return Intrinsics.areEqual(this.packageName, uninstalled.packageName) && this.packageUid == uninstalled.packageUid && this.timeMillis == uninstalled.timeMillis;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public final String getPackageName() {
            return this.packageName;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public final int getPackageUid() {
            return this.packageUid;
        }

        public final int hashCode() {
            return Long.hashCode(this.timeMillis) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.packageUid, this.packageName.hashCode() * 31, 31);
        }

        public final String toString() {
            String str = this.packageName;
            return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.timeMillis, ")", ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(this.packageUid, "Uninstalled(packageName=", str, ", packageUid=", ", timeMillis="));
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UpdateFinished implements PackageChangeModel {
        public String packageName;
        public int packageUid;
        public long timeMillis;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UpdateFinished)) {
                return false;
            }
            UpdateFinished updateFinished = (UpdateFinished) obj;
            return Intrinsics.areEqual(this.packageName, updateFinished.packageName) && this.packageUid == updateFinished.packageUid && this.timeMillis == updateFinished.timeMillis;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public final String getPackageName() {
            return this.packageName;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public final int getPackageUid() {
            return this.packageUid;
        }

        public final int hashCode() {
            return Long.hashCode(this.timeMillis) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.packageUid, this.packageName.hashCode() * 31, 31);
        }

        public final String toString() {
            String str = this.packageName;
            return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.timeMillis, ")", ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(this.packageUid, "UpdateFinished(packageName=", str, ", packageUid=", ", timeMillis="));
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UpdateStarted implements PackageChangeModel {
        public String packageName;
        public int packageUid;
        public long timeMillis;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UpdateStarted)) {
                return false;
            }
            UpdateStarted updateStarted = (UpdateStarted) obj;
            return Intrinsics.areEqual(this.packageName, updateStarted.packageName) && this.packageUid == updateStarted.packageUid && this.timeMillis == updateStarted.timeMillis;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public final String getPackageName() {
            return this.packageName;
        }

        @Override // com.android.systemui.common.shared.model.PackageChangeModel
        public final int getPackageUid() {
            return this.packageUid;
        }

        public final int hashCode() {
            return Long.hashCode(this.timeMillis) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.packageUid, this.packageName.hashCode() * 31, 31);
        }

        public final String toString() {
            String str = this.packageName;
            return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.timeMillis, ")", ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(this.packageUid, "UpdateStarted(packageName=", str, ", packageUid=", ", timeMillis="));
        }
    }

    String getPackageName();

    int getPackageUid();
}
