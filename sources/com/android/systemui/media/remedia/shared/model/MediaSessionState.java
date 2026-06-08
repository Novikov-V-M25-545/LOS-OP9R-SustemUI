package com.android.systemui.media.remedia.shared.model;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface MediaSessionState {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Buffering implements MediaSessionState {
        public static final Buffering INSTANCE = new Buffering();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Buffering);
        }

        public final int hashCode() {
            return 693029931;
        }

        public final String toString() {
            return "Buffering";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Paused implements MediaSessionState {
        public static final Paused INSTANCE = new Paused();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Paused);
        }

        public final int hashCode() {
            return 801922373;
        }

        public final String toString() {
            return "Paused";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Playing implements MediaSessionState {
        public static final Playing INSTANCE = new Playing();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Playing);
        }

        public final int hashCode() {
            return -613576969;
        }

        public final String toString() {
            return "Playing";
        }
    }
}
