package com.android.systemui.authentication.shared.model;

import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationWipeModel {
    public int failedAttempts;
    public int remainingAttempts;
    public WipeTarget wipeTarget;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class WipeTarget {
        public final int messageIdForAlmostWipe;
        public final int messageIdForWipe;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class ManagedProfile extends WipeTarget {
            public static final ManagedProfile INSTANCE = new ManagedProfile(R.string.kg_failed_attempts_almost_at_erase_profile, R.string.kg_failed_attempts_now_erasing_profile);

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ManagedProfile);
            }

            public final int hashCode() {
                return -1539762587;
            }

            public final String toString() {
                return "ManagedProfile";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class User extends WipeTarget {
            public static final User INSTANCE = new User(R.string.kg_failed_attempts_almost_at_erase_user, R.string.kg_failed_attempts_now_erasing_user);

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof User);
            }

            public final int hashCode() {
                return -1642015002;
            }

            public final String toString() {
                return "User";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class WholeDevice extends WipeTarget {
            public static final WholeDevice INSTANCE = new WholeDevice(R.string.kg_failed_attempts_almost_at_wipe, R.string.kg_failed_attempts_now_wiping);

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof WholeDevice);
            }

            public final int hashCode() {
                return 744290162;
            }

            public final String toString() {
                return "WholeDevice";
            }
        }

        public WipeTarget(int i, int i2) {
            this.messageIdForAlmostWipe = i;
            this.messageIdForWipe = i2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthenticationWipeModel)) {
            return false;
        }
        AuthenticationWipeModel authenticationWipeModel = (AuthenticationWipeModel) obj;
        return Intrinsics.areEqual(this.wipeTarget, authenticationWipeModel.wipeTarget) && this.failedAttempts == authenticationWipeModel.failedAttempts && this.remainingAttempts == authenticationWipeModel.remainingAttempts;
    }

    public final int hashCode() {
        return Integer.hashCode(this.remainingAttempts) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.failedAttempts, this.wipeTarget.hashCode() * 31, 31);
    }

    public final String toString() {
        WipeTarget wipeTarget = this.wipeTarget;
        int i = this.failedAttempts;
        int i2 = this.remainingAttempts;
        StringBuilder sb = new StringBuilder("AuthenticationWipeModel(wipeTarget=");
        sb.append(wipeTarget);
        sb.append(", failedAttempts=");
        sb.append(i);
        sb.append(", remainingAttempts=");
        return FixedIntInsets$$ExternalSyntheticOutline0.m(sb, i2, ")");
    }
}
