package com.android.systemui.statusbar.notification.row.icon;

import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import java.util.Collection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface AppIconProvider {
    Drawable getOrFetchAppIcon(UserHandle userHandle, String str, String str2);

    Drawable getOrFetchSkeletonAppIcon(String str, UserHandle userHandle);

    void purgeCache(Collection collection);
}
