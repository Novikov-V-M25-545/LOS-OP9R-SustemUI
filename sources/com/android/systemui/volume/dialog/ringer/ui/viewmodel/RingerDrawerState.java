package com.android.systemui.volume.dialog.ringer.ui.viewmodel;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.shared.model.RingerMode;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface RingerDrawerState {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Closed implements RingerDrawerState {
        public int currentMode;
        public int previousMode;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Closed)) {
                return false;
            }
            Closed closed = (Closed) obj;
            int i = this.currentMode;
            int i2 = closed.currentMode;
            Set set = RingerMode.supportedRingerModes;
            return i == i2 && this.previousMode == closed.previousMode;
        }

        public final int hashCode() {
            int i = this.currentMode;
            Set set = RingerMode.supportedRingerModes;
            return Integer.hashCode(this.previousMode) + (Integer.hashCode(i) * 31);
        }

        public final String toString() {
            return MotionLayout$$ExternalSyntheticOutline0.m("Closed(currentMode=", RingerMode.m923toStringimpl(this.currentMode), ", previousMode=", RingerMode.m923toStringimpl(this.previousMode), ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Open implements RingerDrawerState {
        public final int mode;

        public Open(int i) {
            this.mode = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Open)) {
                return false;
            }
            int i = ((Open) obj).mode;
            Set set = RingerMode.supportedRingerModes;
            return this.mode == i;
        }

        public final int hashCode() {
            Set set = RingerMode.supportedRingerModes;
            return Integer.hashCode(this.mode);
        }

        public final String toString() {
            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Open(mode=", RingerMode.m923toStringimpl(this.mode), ")");
        }
    }
}
