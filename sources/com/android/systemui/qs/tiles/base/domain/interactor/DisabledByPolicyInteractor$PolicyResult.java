package com.android.systemui.qs.tiles.base.domain.interactor;

import com.android.settingslib.RestrictedLockUtils;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface DisabledByPolicyInteractor$PolicyResult {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TileDisabled implements DisabledByPolicyInteractor$PolicyResult {
        public RestrictedLockUtils.EnforcedAdmin admin;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TileDisabled) && Intrinsics.areEqual(this.admin, ((TileDisabled) obj).admin);
        }

        public final int hashCode() {
            return this.admin.hashCode();
        }

        public final String toString() {
            return "TileDisabled(admin=" + this.admin + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TileEnabled implements DisabledByPolicyInteractor$PolicyResult {
        public static final TileEnabled INSTANCE = new TileEnabled();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TileEnabled);
        }

        public final int hashCode() {
            return -1667683822;
        }

        public final String toString() {
            return "TileEnabled";
        }
    }
}
