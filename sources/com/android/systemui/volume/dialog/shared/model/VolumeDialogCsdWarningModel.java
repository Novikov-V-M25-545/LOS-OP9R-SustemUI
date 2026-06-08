package com.android.systemui.volume.dialog.shared.model;

import kotlin.time.Duration;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface VolumeDialogCsdWarningModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Invisible implements VolumeDialogCsdWarningModel {
        public static final Invisible INSTANCE = new Invisible();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Invisible);
        }

        public final int hashCode() {
            return -883243775;
        }

        public final String toString() {
            return "Invisible";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Visible implements VolumeDialogCsdWarningModel {
        public long duration;
        public int warning;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Visible)) {
                return false;
            }
            Visible visible = (Visible) obj;
            if (this.warning != visible.warning) {
                return false;
            }
            long j = this.duration;
            long j2 = visible.duration;
            int i = Duration.$r8$clinit;
            return j == j2;
        }

        public final int hashCode() {
            int iHashCode = Integer.hashCode(this.warning) * 31;
            long j = this.duration;
            int i = Duration.$r8$clinit;
            return Long.hashCode(j) + iHashCode;
        }

        public final String toString() {
            return "Visible(warning=" + this.warning + ", duration=" + Duration.m2666toStringimpl(this.duration) + ")";
        }
    }
}
