package com.android.systemui.qs.tiles.impl.work.domain.model;

import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface WorkModeTileModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class HasActiveProfile implements WorkModeTileModel {
        public boolean isEnabled;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof HasActiveProfile) && this.isEnabled == ((HasActiveProfile) obj).isEnabled;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isEnabled);
        }

        public final String toString() {
            return ClockEventController$$ExternalSyntheticOutline0.m("HasActiveProfile(isEnabled=", ")", this.isEnabled);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NoActiveProfile implements WorkModeTileModel {
        public static final NoActiveProfile INSTANCE = new NoActiveProfile();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NoActiveProfile);
        }

        public final int hashCode() {
            return -872501935;
        }

        public final String toString() {
            return "NoActiveProfile";
        }
    }
}
