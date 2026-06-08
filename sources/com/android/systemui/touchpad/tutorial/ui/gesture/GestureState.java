package com.android.systemui.touchpad.tutorial.ui.gesture;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface GestureState {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Error implements GestureState {
        public static final Error INSTANCE = new Error();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Error);
        }

        public final int hashCode() {
            return -1685839892;
        }

        public final String toString() {
            return "Error";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Finished implements GestureState {
        public static final Finished INSTANCE = new Finished();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Finished);
        }

        public final int hashCode() {
            return 421656590;
        }

        public final String toString() {
            return "Finished";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InProgress implements GestureState {
        public final GestureDirection direction;
        public final float progress;

        public /* synthetic */ InProgress(float f, int i) {
            this((i & 1) != 0 ? 0.0f : f, (GestureDirection) null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InProgress)) {
                return false;
            }
            InProgress inProgress = (InProgress) obj;
            return Float.compare(this.progress, inProgress.progress) == 0 && this.direction == inProgress.direction;
        }

        public final int hashCode() {
            int iHashCode = Float.hashCode(this.progress) * 31;
            GestureDirection gestureDirection = this.direction;
            return iHashCode + (gestureDirection == null ? 0 : gestureDirection.hashCode());
        }

        public final String toString() {
            return "InProgress(progress=" + this.progress + ", direction=" + this.direction + ")";
        }

        public InProgress(float f, GestureDirection gestureDirection) {
            this.progress = f;
            this.direction = gestureDirection;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NotStarted implements GestureState {
        public static final NotStarted INSTANCE = new NotStarted();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NotStarted);
        }

        public final int hashCode() {
            return 1497410250;
        }

        public final String toString() {
            return "NotStarted";
        }
    }
}
