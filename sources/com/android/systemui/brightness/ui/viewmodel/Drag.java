package com.android.systemui.brightness.ui.viewmodel;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import com.android.systemui.brightness.shared.model.GammaBrightness;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface Drag {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Dragging implements Drag {
        public int brightness;

        public final boolean equals(Object obj) {
            return (obj instanceof Dragging) && this.brightness == ((Dragging) obj).brightness;
        }

        public final int hashCode() {
            return Integer.hashCode(this.brightness);
        }

        public final String toString() {
            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Dragging(brightness=", GammaBrightness.m942toStringimpl(this.brightness), ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Stopped implements Drag {
        public int brightness;

        public final boolean equals(Object obj) {
            return (obj instanceof Stopped) && this.brightness == ((Stopped) obj).brightness;
        }

        public final int hashCode() {
            return Integer.hashCode(this.brightness);
        }

        public final String toString() {
            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Stopped(brightness=", GammaBrightness.m942toStringimpl(this.brightness), ")");
        }
    }
}
