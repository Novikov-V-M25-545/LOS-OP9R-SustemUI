package com.android.wm.shell.windowdecor.viewholder;

import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AppHeaderViewHolder$HeaderStyle$Background {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Opaque extends AppHeaderViewHolder$HeaderStyle$Background {
        public final int color;

        public Opaque(int i) {
            this.color = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Opaque) && this.color == ((Opaque) obj).color;
        }

        public final int hashCode() {
            return Integer.hashCode(this.color);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.color, "Opaque(color=", ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Transparent extends AppHeaderViewHolder$HeaderStyle$Background {
        public static final Transparent INSTANCE = new Transparent();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Transparent);
        }

        public final int hashCode() {
            return -653789275;
        }

        public final String toString() {
            return "Transparent";
        }
    }
}
