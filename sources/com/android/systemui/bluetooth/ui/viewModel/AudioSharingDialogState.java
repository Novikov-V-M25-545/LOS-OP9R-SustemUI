package com.android.systemui.bluetooth.ui.viewModel;

import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AudioSharingDialogState {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Hide extends AudioSharingDialogState {
        public static final Hide INSTANCE = new Hide();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Hide);
        }

        public final int hashCode() {
            return 1046202866;
        }

        public final String toString() {
            return "Hide";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Show extends AudioSharingDialogState {
        public String subtitle;
        public String switchButtonText;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Show)) {
                return false;
            }
            Show show = (Show) obj;
            return Intrinsics.areEqual(this.subtitle, show.subtitle) && Intrinsics.areEqual(this.switchButtonText, show.switchButtonText);
        }

        public final int hashCode() {
            return this.switchButtonText.hashCode() + (this.subtitle.hashCode() * 31);
        }

        public final String toString() {
            return MotionLayout$$ExternalSyntheticOutline0.m("Show(subtitle=", this.subtitle, ", switchButtonText=", this.switchButtonText, ")");
        }
    }
}
