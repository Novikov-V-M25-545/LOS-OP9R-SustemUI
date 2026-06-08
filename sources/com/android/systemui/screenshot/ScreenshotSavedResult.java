package com.android.systemui.screenshot;

import android.net.Uri;
import android.os.UserHandle;
import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotSavedResult {
    public long imageTime;
    public String subject;
    public Uri uri;
    public UserHandle user;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenshotSavedResult)) {
            return false;
        }
        ScreenshotSavedResult screenshotSavedResult = (ScreenshotSavedResult) obj;
        return Intrinsics.areEqual(this.uri, screenshotSavedResult.uri) && Intrinsics.areEqual(this.user, screenshotSavedResult.user) && this.imageTime == screenshotSavedResult.imageTime;
    }

    public final int hashCode() {
        return Long.hashCode(this.imageTime) + ((this.user.hashCode() + (this.uri.hashCode() * 31)) * 31);
    }

    public final String toString() {
        Uri uri = this.uri;
        UserHandle userHandle = this.user;
        long j = this.imageTime;
        StringBuilder sb = new StringBuilder("ScreenshotSavedResult(uri=");
        sb.append(uri);
        sb.append(", user=");
        sb.append(userHandle);
        sb.append(", imageTime=");
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(j, ")", sb);
    }
}
