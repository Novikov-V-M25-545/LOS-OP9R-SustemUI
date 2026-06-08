package com.android.systemui.actioncorner.data.model;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ActionCornerState {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ActiveActionCorner extends ActionCornerState {
        public final int displayId;
        public final ActionCornerRegion region;

        public ActiveActionCorner(ActionCornerRegion actionCornerRegion, int i) {
            this.region = actionCornerRegion;
            this.displayId = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ActiveActionCorner)) {
                return false;
            }
            ActiveActionCorner activeActionCorner = (ActiveActionCorner) obj;
            return this.region == activeActionCorner.region && this.displayId == activeActionCorner.displayId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.displayId) + (this.region.hashCode() * 31);
        }

        public final String toString() {
            return "ActiveActionCorner(region=" + this.region + ", displayId=" + this.displayId + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InactiveActionCorner extends ActionCornerState {
        public static final InactiveActionCorner INSTANCE = new InactiveActionCorner();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof InactiveActionCorner);
        }

        public final int hashCode() {
            return 180413603;
        }

        public final String toString() {
            return "InactiveActionCorner";
        }
    }
}
