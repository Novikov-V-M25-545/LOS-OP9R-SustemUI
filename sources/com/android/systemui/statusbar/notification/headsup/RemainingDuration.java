package com.android.systemui.statusbar.notification.headsup;

import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface RemainingDuration {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class HideImmediately implements RemainingDuration {
        public static final HideImmediately INSTANCE = new HideImmediately();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof HideImmediately);
        }

        public final int hashCode() {
            return 1590246497;
        }

        public final String toString() {
            return "HideImmediately";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UpdatedDuration implements RemainingDuration {
        public final int duration;

        public UpdatedDuration(int i) {
            this.duration = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof UpdatedDuration) && this.duration == ((UpdatedDuration) obj).duration;
        }

        public final int hashCode() {
            return Integer.hashCode(this.duration);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.duration, "UpdatedDuration(duration=", ")");
        }
    }
}
