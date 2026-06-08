package com.android.systemui.user;

import android.content.pm.UserInfo;
import android.os.RemoteException;
import android.util.Log;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CreateUserActivity$$ExternalSyntheticLambda5 implements Consumer {
    public /* synthetic */ CreateUserActivity f$0;
    public /* synthetic */ Boolean f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        CreateUserActivity createUserActivity = this.f$0;
        Boolean bool = this.f$1;
        UserInfo userInfo = (UserInfo) obj;
        int i = CreateUserActivity.$r8$clinit;
        if (bool.booleanValue()) {
            UserCreator userCreator = createUserActivity.mUserCreator;
            userCreator.userManager.setUserAdmin(userInfo.id);
        }
        try {
            createUserActivity.mActivityManager.switchUser(userInfo.id);
        } catch (RemoteException e) {
            Log.e("CreateUserActivity", "Couldn't switch user.", e);
        }
        if (createUserActivity.isFinishing() || createUserActivity.isDestroyed()) {
            return;
        }
        createUserActivity.finish();
    }
}
