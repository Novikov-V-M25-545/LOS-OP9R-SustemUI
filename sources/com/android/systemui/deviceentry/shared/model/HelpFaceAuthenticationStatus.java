package com.android.systemui.deviceentry.shared.model;

import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HelpFaceAuthenticationStatus extends FaceAuthenticationStatus {
    public final long createdAt;
    public final String msg;
    public final int msgId;

    public HelpFaceAuthenticationStatus(int i, long j, String str) {
        this.msgId = i;
        this.msg = str;
        this.createdAt = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HelpFaceAuthenticationStatus)) {
            return false;
        }
        HelpFaceAuthenticationStatus helpFaceAuthenticationStatus = (HelpFaceAuthenticationStatus) obj;
        return this.msgId == helpFaceAuthenticationStatus.msgId && Intrinsics.areEqual(this.msg, helpFaceAuthenticationStatus.msg) && this.createdAt == helpFaceAuthenticationStatus.createdAt;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.msgId) * 31;
        String str = this.msg;
        return Long.hashCode(this.createdAt) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.createdAt, ")", BiometricUnlockLogger$$ExternalSyntheticOutline0.m(this.msgId, "HelpFaceAuthenticationStatus(msgId=", ", msg=", this.msg, ", createdAt="));
    }
}
