package com.android.systemui.statusbar.notification.domain.model;

import com.android.systemui.statusbar.notification.headsup.PinnedStatus;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface TopPinnedState {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NothingPinned implements TopPinnedState {
        public static final NothingPinned INSTANCE = new NothingPinned();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NothingPinned);
        }

        public final int hashCode() {
            return -1049767245;
        }

        public final String toString() {
            return "NothingPinned";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Pinned implements TopPinnedState {
        public String key;
        public PinnedStatus status;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Pinned)) {
                return false;
            }
            Pinned pinned = (Pinned) obj;
            return Intrinsics.areEqual(this.key, pinned.key) && this.status == pinned.status;
        }

        public final int hashCode() {
            return this.status.hashCode() + (this.key.hashCode() * 31);
        }

        public final String toString() {
            return "Pinned(key=" + this.key + ", status=" + this.status + ")";
        }
    }
}
