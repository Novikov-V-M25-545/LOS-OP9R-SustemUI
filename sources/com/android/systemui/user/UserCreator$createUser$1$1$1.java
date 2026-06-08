package com.android.systemui.user;

import android.content.pm.UserInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.android.internal.util.UserIcons;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserCreator$createUser$1$1$1 implements Runnable {
    public /* synthetic */ UserInfo $user;
    public /* synthetic */ Drawable $userIcon;
    public /* synthetic */ UserCreator this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Drawable defaultUserIcon = this.$userIcon;
        Resources resources = this.this$0.context.getResources();
        if (defaultUserIcon == null) {
            defaultUserIcon = UserIcons.getDefaultUserIcon(resources, this.$user.id, false);
        }
        this.this$0.userManager.setUserIcon(this.$user.id, UserIcons.convertToBitmapAtUserIconSize(resources, defaultUserIcon));
    }
}
