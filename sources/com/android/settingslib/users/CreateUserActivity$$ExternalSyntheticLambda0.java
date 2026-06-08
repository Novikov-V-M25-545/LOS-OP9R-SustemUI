package com.android.settingslib.users;

import android.content.Intent;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CreateUserActivity$$ExternalSyntheticLambda0 implements ActivityStarter, NewUserData {
    public /* synthetic */ CreateUserActivity f$0;

    @Override // com.android.settingslib.users.NewUserData
    public void onSuccess(String str, Drawable drawable, String str2, Boolean bool) {
        this.f$0.setSuccessResult(str, drawable, str2, bool);
    }

    @Override // com.android.settingslib.users.ActivityStarter
    public void startActivityForResult(Intent intent) {
        CreateUserActivity createUserActivity = this.f$0;
        int i = CreateUserActivity.$r8$clinit;
        createUserActivity.startActivityForResult(intent, 1004);
        createUserActivity.mCreateUserDialogController.mWaitingForActivityResult = true;
    }
}
