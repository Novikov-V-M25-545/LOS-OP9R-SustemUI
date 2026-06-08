package com.android.launcher3.util;

import android.os.UserHandle;
import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UserIconInfo {
    public final int type;
    public final UserHandle user;
    public final long userSerial;

    public UserIconInfo(UserHandle userHandle, int i) {
        long jHashCode = userHandle.hashCode();
        this.user = userHandle;
        this.type = i;
        this.userSerial = jHashCode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserIconInfo)) {
            return false;
        }
        UserIconInfo userIconInfo = (UserIconInfo) obj;
        return Intrinsics.areEqual(this.user, userIconInfo.user) && this.type == userIconInfo.type && this.userSerial == userIconInfo.userSerial;
    }

    public final int hashCode() {
        return Long.hashCode(this.userSerial) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.type, this.user.hashCode() * 31, 31);
    }

    public final String toString() {
        UserHandle userHandle = this.user;
        StringBuilder sb = new StringBuilder("UserIconInfo(user=");
        sb.append(userHandle);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", userSerial=");
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.userSerial, ")", sb);
    }
}
