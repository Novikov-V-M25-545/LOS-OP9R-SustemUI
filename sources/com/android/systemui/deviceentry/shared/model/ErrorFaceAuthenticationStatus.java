package com.android.systemui.deviceentry.shared.model;

import android.os.SystemClock;
import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ErrorFaceAuthenticationStatus extends FaceAuthenticationStatus {
    public final long createdAt;
    public final String msg;
    public final int msgId;

    public ErrorFaceAuthenticationStatus(int i, String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.msgId = i;
        this.msg = str;
        this.createdAt = jElapsedRealtime;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ErrorFaceAuthenticationStatus)) {
            return false;
        }
        ErrorFaceAuthenticationStatus errorFaceAuthenticationStatus = (ErrorFaceAuthenticationStatus) obj;
        return this.msgId == errorFaceAuthenticationStatus.msgId && Intrinsics.areEqual(this.msg, errorFaceAuthenticationStatus.msg) && this.createdAt == errorFaceAuthenticationStatus.createdAt;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.msgId) * 31;
        String str = this.msg;
        return Long.hashCode(this.createdAt) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final boolean isLockoutError() {
        int i = this.msgId;
        return i == 9 || i == 7;
    }

    public final String toString() {
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.createdAt, ")", BiometricUnlockLogger$$ExternalSyntheticOutline0.m(this.msgId, "ErrorFaceAuthenticationStatus(msgId=", ", msg=", this.msg, ", createdAt="));
    }
}
