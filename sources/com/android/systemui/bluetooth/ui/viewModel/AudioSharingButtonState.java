package com.android.systemui.bluetooth.ui.viewModel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AudioSharingButtonState {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Gone extends AudioSharingButtonState {
        public static final Gone INSTANCE = new Gone();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Visible extends AudioSharingButtonState {
        public final boolean isActive;
        public final int resId;

        public Visible(int i, boolean z) {
            this.resId = i;
            this.isActive = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Visible)) {
                return false;
            }
            Visible visible = (Visible) obj;
            return this.resId == visible.resId && this.isActive == visible.isActive;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isActive) + (Integer.hashCode(this.resId) * 31);
        }

        public final String toString() {
            return "Visible(resId=" + this.resId + ", isActive=" + this.isActive + ")";
        }
    }
}
