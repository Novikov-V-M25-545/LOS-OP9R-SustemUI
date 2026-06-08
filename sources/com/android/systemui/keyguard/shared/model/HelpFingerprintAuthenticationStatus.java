package com.android.systemui.keyguard.shared.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HelpFingerprintAuthenticationStatus extends FingerprintAuthenticationStatus {
    public String msg;
    public int msgId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HelpFingerprintAuthenticationStatus)) {
            return false;
        }
        HelpFingerprintAuthenticationStatus helpFingerprintAuthenticationStatus = (HelpFingerprintAuthenticationStatus) obj;
        return this.msgId == helpFingerprintAuthenticationStatus.msgId && Intrinsics.areEqual(this.msg, helpFingerprintAuthenticationStatus.msg);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.msgId) * 31;
        String str = this.msg;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "HelpFingerprintAuthenticationStatus(msgId=" + this.msgId + ", msg=" + this.msg + ")";
    }
}
