package com.android.systemui.user;

import android.content.Intent;
import com.android.systemui.plugins.ActivityStarter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CreateUserActivity$$ExternalSyntheticLambda4 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ CreateUserActivity f$0;
    public /* synthetic */ Intent f$1;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        CreateUserActivity createUserActivity = this.f$0;
        Intent intent = this.f$1;
        createUserActivity.mCreateUserDialogController.mWaitingForActivityResult = true;
        createUserActivity.startActivityForResult(intent, 1004);
        return true;
    }
}
