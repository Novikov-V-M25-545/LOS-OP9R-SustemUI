package com.android.systemui.user;

import android.content.pm.UserInfo;
import android.graphics.drawable.Drawable;
import com.android.settingslib.users.UserCreatingDialog;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserCreator$createUser$1 implements Runnable {
    public /* synthetic */ CreateUserActivity$$ExternalSyntheticLambda2 $errorCallback;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CreateUserActivity$$ExternalSyntheticLambda5 $successCallback;
    public /* synthetic */ UserCreatingDialog $userCreationProgressDialog;
    public /* synthetic */ Drawable $userIcon;
    public /* synthetic */ Object $userName;
    public /* synthetic */ UserCreator this$0;

    public /* synthetic */ UserCreator$createUser$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                UserInfo userInfoCreateUser = this.this$0.userManager.createUser((String) this.$userName, "android.os.usertype.full.SECONDARY", 0);
                UserCreator userCreator = this.this$0;
                Executor executor = userCreator.mainExecutor;
                UserCreatingDialog userCreatingDialog = this.$userCreationProgressDialog;
                CreateUserActivity$$ExternalSyntheticLambda2 createUserActivity$$ExternalSyntheticLambda2 = this.$errorCallback;
                CreateUserActivity$$ExternalSyntheticLambda5 createUserActivity$$ExternalSyntheticLambda5 = this.$successCallback;
                Drawable drawable = this.$userIcon;
                UserCreator$createUser$1 userCreator$createUser$1 = new UserCreator$createUser$1(1);
                userCreator$createUser$1.$userName = userInfoCreateUser;
                userCreator$createUser$1.$userCreationProgressDialog = userCreatingDialog;
                userCreator$createUser$1.$errorCallback = createUserActivity$$ExternalSyntheticLambda2;
                userCreator$createUser$1.this$0 = userCreator;
                userCreator$createUser$1.$successCallback = createUserActivity$$ExternalSyntheticLambda5;
                userCreator$createUser$1.$userIcon = drawable;
                VarHandle.storeStoreFence();
                executor.execute(userCreator$createUser$1);
                break;
            default:
                UserInfo userInfo = (UserInfo) this.$userName;
                if (userInfo != null) {
                    UserCreator userCreator2 = this.this$0;
                    Executor executor2 = userCreator2.bgExecutor;
                    Drawable drawable2 = this.$userIcon;
                    UserCreator$createUser$1$1$1 userCreator$createUser$1$1$1 = new UserCreator$createUser$1$1$1();
                    userCreator$createUser$1$1$1.$userIcon = drawable2;
                    userCreator$createUser$1$1$1.this$0 = userCreator2;
                    userCreator$createUser$1$1$1.$user = userInfo;
                    VarHandle.storeStoreFence();
                    executor2.execute(userCreator$createUser$1$1$1);
                    this.$userCreationProgressDialog.dismiss();
                    this.$successCallback.accept((UserInfo) this.$userName);
                } else {
                    this.$userCreationProgressDialog.dismiss();
                    this.$errorCallback.run();
                }
                break;
        }
    }
}
