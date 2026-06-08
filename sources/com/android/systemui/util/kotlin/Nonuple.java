package com.android.systemui.util.kotlin;

import com.android.keyguard.KeyguardSecurityModel;
import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.keyguard.shared.model.AuthenticationFlags;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class Nonuple {
    public Object eighth;
    public Object fifth;
    public KeyguardSecurityModel.SecurityMode first;
    public Object fourth;
    public BiometricModalities ninth;
    public AuthenticationFlags second;
    public Object seventh;
    public Object sixth;
    public Object third;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Nonuple)) {
            return false;
        }
        Nonuple nonuple = (Nonuple) obj;
        return Intrinsics.areEqual(this.first, nonuple.first) && Intrinsics.areEqual(this.second, nonuple.second) && this.third.equals(nonuple.third) && this.fourth.equals(nonuple.fourth) && this.fifth.equals(nonuple.fifth) && this.sixth.equals(nonuple.sixth) && this.seventh.equals(nonuple.seventh) && this.eighth.equals(nonuple.eighth) && Intrinsics.areEqual(this.ninth, nonuple.ninth);
    }

    public final int hashCode() {
        KeyguardSecurityModel.SecurityMode securityMode = this.first;
        int iHashCode = (securityMode == null ? 0 : securityMode.hashCode()) * 31;
        AuthenticationFlags authenticationFlags = this.second;
        int iHashCode2 = (this.eighth.hashCode() + ((this.seventh.hashCode() + ((this.sixth.hashCode() + ((this.fifth.hashCode() + ((this.fourth.hashCode() + ((this.third.hashCode() + ((iHashCode + (authenticationFlags == null ? 0 : authenticationFlags.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        BiometricModalities biometricModalities = this.ninth;
        return iHashCode2 + (biometricModalities != null ? biometricModalities.hashCode() : 0);
    }

    public final String toString() {
        return "Nonuple(first=" + this.first + ", second=" + this.second + ", third=" + this.third + ", fourth=" + this.fourth + ", fifth=" + this.fifth + ", sixth=" + this.sixth + ", seventh=" + this.seventh + ", eighth=" + this.eighth + ", ninth=" + this.ninth + ")";
    }
}
