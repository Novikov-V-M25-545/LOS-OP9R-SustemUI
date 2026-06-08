package com.android.systemui.volume.panel.component.anc.domain.model;

import androidx.slice.Slice;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface AncSlices {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Ready implements AncSlices {
        public Slice buttonSlice;
        public Slice popupSlice;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Ready)) {
                return false;
            }
            Ready ready = (Ready) obj;
            return Intrinsics.areEqual(this.popupSlice, ready.popupSlice) && Intrinsics.areEqual(this.buttonSlice, ready.buttonSlice);
        }

        public final int hashCode() {
            return this.buttonSlice.hashCode() + (this.popupSlice.hashCode() * 31);
        }

        public final String toString() {
            return "Ready(popupSlice=" + this.popupSlice + ", buttonSlice=" + this.buttonSlice + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Unavailable implements AncSlices {
        public static final Unavailable INSTANCE = new Unavailable();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Unavailable);
        }

        public final int hashCode() {
            return -1541257742;
        }

        public final String toString() {
            return "Unavailable";
        }
    }
}
