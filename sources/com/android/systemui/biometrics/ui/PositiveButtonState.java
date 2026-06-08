package com.android.systemui.biometrics.ui;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class PositiveButtonState {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Confirm extends PositiveButtonState {
        public static final Confirm INSTANCE = new Confirm();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Confirm);
        }

        public final int hashCode() {
            return -850621998;
        }

        public final String toString() {
            return "Confirm";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Gone extends PositiveButtonState {
        public static final Gone INSTANCE = new Gone();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Gone);
        }

        public final int hashCode() {
            return 364119757;
        }

        public final String toString() {
            return "Gone";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TryAgain extends PositiveButtonState {
        public static final TryAgain INSTANCE = new TryAgain();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TryAgain);
        }

        public final int hashCode() {
            return 1906711955;
        }

        public final String toString() {
            return "TryAgain";
        }
    }
}
