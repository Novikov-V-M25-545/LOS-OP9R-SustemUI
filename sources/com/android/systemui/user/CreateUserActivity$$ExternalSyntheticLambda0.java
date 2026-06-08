package com.android.systemui.user;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import com.android.settingslib.users.ActivityStarter;
import com.android.settingslib.users.NewUserData;
import com.android.settingslib.users.UserCreatingDialog;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CreateUserActivity$$ExternalSyntheticLambda0 implements ActivityStarter, NewUserData {
    public /* synthetic */ CreateUserActivity f$0;

    @Override // com.android.settingslib.users.NewUserData
    public void onSuccess(String str, Drawable drawable, String str2, Boolean bool) {
        CreateUserActivity createUserActivity = this.f$0;
        createUserActivity.mSetupUserDialog.dismiss();
        if (str == null || str.trim().isEmpty()) {
            str = createUserActivity.getString(R.string.user_new_user_name);
        }
        UserCreator userCreator = createUserActivity.mUserCreator;
        CreateUserActivity$$ExternalSyntheticLambda5 createUserActivity$$ExternalSyntheticLambda5 = new CreateUserActivity$$ExternalSyntheticLambda5();
        createUserActivity$$ExternalSyntheticLambda5.f$0 = createUserActivity;
        createUserActivity$$ExternalSyntheticLambda5.f$1 = bool;
        VarHandle.storeStoreFence();
        CreateUserActivity$$ExternalSyntheticLambda2 createUserActivity$$ExternalSyntheticLambda2 = new CreateUserActivity$$ExternalSyntheticLambda2(1);
        createUserActivity$$ExternalSyntheticLambda2.f$0 = createUserActivity;
        VarHandle.storeStoreFence();
        userCreator.getClass();
        UserCreatingDialog userCreatingDialog = new UserCreatingDialog(userCreator.context, false);
        userCreatingDialog.show();
        Executor executor = userCreator.bgExecutor;
        UserCreator$createUser$1 userCreator$createUser$1 = new UserCreator$createUser$1(0);
        userCreator$createUser$1.this$0 = userCreator;
        userCreator$createUser$1.$userName = str;
        userCreator$createUser$1.$userCreationProgressDialog = userCreatingDialog;
        userCreator$createUser$1.$errorCallback = createUserActivity$$ExternalSyntheticLambda2;
        userCreator$createUser$1.$successCallback = createUserActivity$$ExternalSyntheticLambda5;
        userCreator$createUser$1.$userIcon = drawable;
        VarHandle.storeStoreFence();
        executor.execute(userCreator$createUser$1);
    }

    @Override // com.android.settingslib.users.ActivityStarter
    public void startActivityForResult(Intent intent) {
        CreateUserActivity createUserActivity = this.f$0;
        com.android.systemui.plugins.ActivityStarter activityStarter = createUserActivity.mActivityStarter;
        CreateUserActivity$$ExternalSyntheticLambda4 createUserActivity$$ExternalSyntheticLambda4 = new CreateUserActivity$$ExternalSyntheticLambda4();
        createUserActivity$$ExternalSyntheticLambda4.f$0 = createUserActivity;
        createUserActivity$$ExternalSyntheticLambda4.f$1 = intent;
        VarHandle.storeStoreFence();
        activityStarter.dismissKeyguardThenExecute(createUserActivity$$ExternalSyntheticLambda4, null, true);
    }
}
