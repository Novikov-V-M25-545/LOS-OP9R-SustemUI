package com.android.systemui.utils;

import com.android.settingslib.RestrictedLockUtils;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface PolicyRestriction {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NoRestriction implements PolicyRestriction {
        public static final NoRestriction INSTANCE = new NoRestriction();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NoRestriction);
        }

        public final int hashCode() {
            return 204915163;
        }

        public final String toString() {
            return "NoRestriction";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Restricted implements PolicyRestriction {
        public final RestrictedLockUtils.EnforcedAdmin admin;

        public Restricted(RestrictedLockUtils.EnforcedAdmin enforcedAdmin) {
            this.admin = enforcedAdmin;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Restricted) && Intrinsics.areEqual(this.admin, ((Restricted) obj).admin);
        }

        public final int hashCode() {
            return this.admin.hashCode();
        }

        public final String toString() {
            return "Restricted(admin=" + this.admin + ")";
        }
    }
}
