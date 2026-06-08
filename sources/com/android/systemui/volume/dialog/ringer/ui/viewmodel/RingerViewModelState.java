package com.android.systemui.volume.dialog.ringer.ui.viewmodel;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class RingerViewModelState {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Available extends RingerViewModelState {
        public int orientation;
        public RingerViewModel uiModel;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Available)) {
                return false;
            }
            Available available = (Available) obj;
            return Intrinsics.areEqual(this.uiModel, available.uiModel) && this.orientation == available.orientation;
        }

        public final int hashCode() {
            return Integer.hashCode(this.orientation) + (this.uiModel.hashCode() * 31);
        }

        public final String toString() {
            return "Available(uiModel=" + this.uiModel + ", orientation=" + this.orientation + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Unavailable extends RingerViewModelState {
        public static final Unavailable INSTANCE = new Unavailable();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Unavailable);
        }

        public final int hashCode() {
            return 1154574160;
        }

        public final String toString() {
            return "Unavailable";
        }
    }
}
