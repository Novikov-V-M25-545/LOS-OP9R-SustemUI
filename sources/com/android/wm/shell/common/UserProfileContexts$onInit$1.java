package com.android.wm.shell.common;

import android.content.Context;
import com.android.wm.shell.sysui.UserChangeListener;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserProfileContexts$onInit$1 implements UserChangeListener {
    public /* synthetic */ UserProfileContexts this$0;

    @Override // com.android.wm.shell.sysui.UserChangeListener
    public final void onUserChanged(int i, Context context) {
        UserProfileContexts userProfileContexts = this.this$0;
        userProfileContexts.currentProfilesContext.clear();
        userProfileContexts.userContext = context;
        userProfileContexts.currentProfilesContext.put(i, context);
        int i2 = userProfileContexts.shellUserId;
        if (i != i2) {
            userProfileContexts.currentProfilesContext.put(i2, userProfileContexts.baseContext);
        }
    }

    @Override // com.android.wm.shell.sysui.UserChangeListener
    public final void onUserProfilesChanged(List list) {
        this.this$0.updateProfilesContexts(list);
    }
}
