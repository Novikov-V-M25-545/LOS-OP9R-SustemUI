package com.android.settingslib.volume.data.model;

import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface VolumeControllerEvent {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Dismiss implements VolumeControllerEvent {
        public static final Dismiss INSTANCE = new Dismiss();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Dismiss);
        }

        public final int hashCode() {
            return 524319987;
        }

        public final String toString() {
            return "Dismiss";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DisplayCsdWarning implements VolumeControllerEvent {
        public int csdWarning;
        public int displayDurationMs;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DisplayCsdWarning)) {
                return false;
            }
            DisplayCsdWarning displayCsdWarning = (DisplayCsdWarning) obj;
            return this.csdWarning == displayCsdWarning.csdWarning && this.displayDurationMs == displayCsdWarning.displayDurationMs;
        }

        public final int hashCode() {
            return Integer.hashCode(this.displayDurationMs) + (Integer.hashCode(this.csdWarning) * 31);
        }

        public final String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m(this.csdWarning, this.displayDurationMs, "DisplayCsdWarning(csdWarning=", ", displayDurationMs=", ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DisplaySafeVolumeWarning implements VolumeControllerEvent {
        public int flags;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DisplaySafeVolumeWarning) && this.flags == ((DisplaySafeVolumeWarning) obj).flags;
        }

        public final int hashCode() {
            return Integer.hashCode(this.flags);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.flags, "DisplaySafeVolumeWarning(flags=", ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MasterMuteChanged implements VolumeControllerEvent {
        public int flags;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MasterMuteChanged) && this.flags == ((MasterMuteChanged) obj).flags;
        }

        public final int hashCode() {
            return Integer.hashCode(this.flags);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.flags, "MasterMuteChanged(flags=", ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SetA11yMode implements VolumeControllerEvent {
        public int mode;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SetA11yMode) && this.mode == ((SetA11yMode) obj).mode;
        }

        public final int hashCode() {
            return Integer.hashCode(this.mode);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.mode, "SetA11yMode(mode=", ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SetLayoutDirection implements VolumeControllerEvent {
        public int layoutDirection;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SetLayoutDirection) && this.layoutDirection == ((SetLayoutDirection) obj).layoutDirection;
        }

        public final int hashCode() {
            return Integer.hashCode(this.layoutDirection);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.layoutDirection, "SetLayoutDirection(layoutDirection=", ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class VolumeChanged implements VolumeControllerEvent {
        public int flags;
        public int streamType;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VolumeChanged)) {
                return false;
            }
            VolumeChanged volumeChanged = (VolumeChanged) obj;
            return this.streamType == volumeChanged.streamType && this.flags == volumeChanged.flags;
        }

        public final int hashCode() {
            return Integer.hashCode(this.flags) + (Integer.hashCode(this.streamType) * 31);
        }

        public final String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m(this.streamType, this.flags, "VolumeChanged(streamType=", ", flags=", ")");
        }
    }
}
