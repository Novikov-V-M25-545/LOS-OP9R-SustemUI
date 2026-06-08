package com.android.wm.shell.bubbles.appinfo;

import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubbleAppInfo {
    public Drawable appIcon;
    public String appName;
    public UserHandle user;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BubbleAppInfo)) {
            return false;
        }
        BubbleAppInfo bubbleAppInfo = (BubbleAppInfo) obj;
        return Intrinsics.areEqual(this.appName, bubbleAppInfo.appName) && Intrinsics.areEqual(this.appIcon, bubbleAppInfo.appIcon) && Intrinsics.areEqual(this.user, bubbleAppInfo.user);
    }

    public final int hashCode() {
        String str = this.appName;
        int iHashCode = str == null ? 0 : str.hashCode();
        return this.user.hashCode() + ((this.appIcon.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "BubbleAppInfo(appName=" + this.appName + ", appIcon=" + this.appIcon + ", user=" + this.user + ")";
    }
}
