package com.android.systemui.statusbar.notification.headsup;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NextHunPriority {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class HigherPriority extends NextHunPriority {
        public static final HigherPriority INSTANCE = new HigherPriority();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof HigherPriority);
        }

        public final int hashCode() {
            return -1679143034;
        }

        public final String toString() {
            return "HigherPriority";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LowerPriority extends NextHunPriority {
        public static final LowerPriority INSTANCE = new LowerPriority();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LowerPriority);
        }

        public final int hashCode() {
            return -671242638;
        }

        public final String toString() {
            return "LowerPriority";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ReplaceImmediately extends NextHunPriority {
        public String message;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SamePriority extends NextHunPriority {
        public static final SamePriority INSTANCE = new SamePriority();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SamePriority);
        }

        public final int hashCode() {
            return 2135597021;
        }

        public final String toString() {
            return "SamePriority";
        }
    }
}
