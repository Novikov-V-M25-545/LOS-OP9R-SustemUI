package com.android.systemui.volume.dialog.domain.model;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.VolumeDialogController;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface VolumeDialogEventModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AccessibilityModeChanged implements VolumeDialogEventModel {
        public boolean showA11yStream;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AccessibilityModeChanged) && this.showA11yStream == ((AccessibilityModeChanged) obj).showA11yStream;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.showA11yStream);
        }

        public final String toString() {
            return ClockEventController$$ExternalSyntheticOutline0.m("AccessibilityModeChanged(showA11yStream=", ")", this.showA11yStream);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DismissRequested implements VolumeDialogEventModel {
        public final int reason;

        public DismissRequested(int i) {
            this.reason = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DismissRequested) && this.reason == ((DismissRequested) obj).reason;
        }

        public final int hashCode() {
            return Integer.hashCode(this.reason);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.reason, "DismissRequested(reason=", ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LayoutDirectionChanged implements VolumeDialogEventModel {
        public int layoutDirection;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LayoutDirectionChanged) && this.layoutDirection == ((LayoutDirectionChanged) obj).layoutDirection;
        }

        public final int hashCode() {
            return Integer.hashCode(this.layoutDirection);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.layoutDirection, "LayoutDirectionChanged(layoutDirection=", ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ScreenOff implements VolumeDialogEventModel {
        public static final ScreenOff INSTANCE = new ScreenOff();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ScreenOff);
        }

        public final int hashCode() {
            return 941304516;
        }

        public final String toString() {
            return "ScreenOff";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ShowCsdWarning implements VolumeDialogEventModel {
        public int csdWarning;
        public int durationMs;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ShowCsdWarning)) {
                return false;
            }
            ShowCsdWarning showCsdWarning = (ShowCsdWarning) obj;
            return this.csdWarning == showCsdWarning.csdWarning && this.durationMs == showCsdWarning.durationMs;
        }

        public final int hashCode() {
            return Integer.hashCode(this.durationMs) + (Integer.hashCode(this.csdWarning) * 31);
        }

        public final String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m(this.csdWarning, this.durationMs, "ShowCsdWarning(csdWarning=", ", durationMs=", ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ShowRequested implements VolumeDialogEventModel {
        public boolean keyguardLocked;
        public int lockTaskModeState;
        public int reason;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ShowRequested)) {
                return false;
            }
            ShowRequested showRequested = (ShowRequested) obj;
            return this.reason == showRequested.reason && this.keyguardLocked == showRequested.keyguardLocked && this.lockTaskModeState == showRequested.lockTaskModeState;
        }

        public final int hashCode() {
            return Integer.hashCode(this.lockTaskModeState) + TransitionData$$ExternalSyntheticOutline0.m(Integer.hashCode(this.reason) * 31, 31, this.keyguardLocked);
        }

        public final String toString() {
            int i = this.reason;
            boolean z = this.keyguardLocked;
            return FixedIntInsets$$ExternalSyntheticOutline0.m(KeyguardLogger$$ExternalSyntheticOutline0.m("ShowRequested(reason=", i, ", keyguardLocked=", z, ", lockTaskModeState="), this.lockTaskModeState, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ShowSafetyWarning implements VolumeDialogEventModel {
        public int flags;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ShowSafetyWarning) && this.flags == ((ShowSafetyWarning) obj).flags;
        }

        public final int hashCode() {
            return Integer.hashCode(this.flags);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.flags, "ShowSafetyWarning(flags=", ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StateChanged implements VolumeDialogEventModel {
        public VolumeDialogController.State state;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof StateChanged) && Intrinsics.areEqual(this.state, ((StateChanged) obj).state);
        }

        public final int hashCode() {
            return this.state.hashCode();
        }

        public final String toString() {
            return "StateChanged(state=" + this.state + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SubscribedToEvents implements VolumeDialogEventModel {
        public static final SubscribedToEvents INSTANCE = new SubscribedToEvents();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SubscribedToEvents);
        }

        public final int hashCode() {
            return 725608877;
        }

        public final String toString() {
            return "SubscribedToEvents";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class VolumeChangedFromKey implements VolumeDialogEventModel {
        public static final VolumeChangedFromKey INSTANCE = new VolumeChangedFromKey();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof VolumeChangedFromKey);
        }

        public final int hashCode() {
            return -1496276294;
        }

        public final String toString() {
            return "VolumeChangedFromKey";
        }
    }
}
