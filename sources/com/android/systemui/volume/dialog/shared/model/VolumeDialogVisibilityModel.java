package com.android.systemui.volume.dialog.shared.model;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface VolumeDialogVisibilityModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Dismissed implements Invisible {
        public final int reason;

        public Dismissed(int i) {
            this.reason = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Dismissed) && this.reason == ((Dismissed) obj).reason;
        }

        public final int hashCode() {
            return Integer.hashCode(this.reason);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.reason, "Dismissed(reason=", ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Invisible extends VolumeDialogVisibilityModel {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Companion implements Invisible {
            public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Visible implements VolumeDialogVisibilityModel {
        public boolean keyguardLocked;
        public int lockTaskModeState;
        public int reason;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Visible)) {
                return false;
            }
            Visible visible = (Visible) obj;
            return this.reason == visible.reason && this.keyguardLocked == visible.keyguardLocked && this.lockTaskModeState == visible.lockTaskModeState;
        }

        public final int hashCode() {
            return Integer.hashCode(this.lockTaskModeState) + TransitionData$$ExternalSyntheticOutline0.m(Integer.hashCode(this.reason) * 31, 31, this.keyguardLocked);
        }

        public final String toString() {
            int i = this.reason;
            boolean z = this.keyguardLocked;
            return FixedIntInsets$$ExternalSyntheticOutline0.m(KeyguardLogger$$ExternalSyntheticOutline0.m("Visible(reason=", i, ", keyguardLocked=", z, ", lockTaskModeState="), this.lockTaskModeState, ")");
        }
    }
}
