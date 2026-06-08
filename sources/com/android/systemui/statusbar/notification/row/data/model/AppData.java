package com.android.systemui.statusbar.notification.row.data.model;

import android.os.UserHandle;
import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppData {
    public String packageName;
    public long timeAddedToBundle;
    public UserHandle user;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppData)) {
            return false;
        }
        AppData appData = (AppData) obj;
        return Intrinsics.areEqual(this.packageName, appData.packageName) && Intrinsics.areEqual(this.user, appData.user) && this.timeAddedToBundle == appData.timeAddedToBundle;
    }

    public final int hashCode() {
        return Long.hashCode(this.timeAddedToBundle) + ((this.user.hashCode() + (this.packageName.hashCode() * 31)) * 31);
    }

    public final String toString() {
        String str = this.packageName;
        UserHandle userHandle = this.user;
        long j = this.timeAddedToBundle;
        StringBuilder sb = new StringBuilder("AppData(packageName=");
        sb.append(str);
        sb.append(", user=");
        sb.append(userHandle);
        sb.append(", timeAddedToBundle=");
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(j, ")", sb);
    }
}
