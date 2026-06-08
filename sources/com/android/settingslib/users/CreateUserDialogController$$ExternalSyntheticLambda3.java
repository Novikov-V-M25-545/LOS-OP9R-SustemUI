package com.android.settingslib.users;

import android.view.View;
import com.android.settingslib.RestrictedLockUtils;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CreateUserDialogController$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public /* synthetic */ CreateUserDialogController f$0;
    public /* synthetic */ RestrictedLockUtils.EnforcedAdmin f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CreateUserDialogController createUserDialogController = this.f$0;
        RestrictedLockUtils.sendShowAdminSupportDetailsIntent(createUserDialogController.mActivity, this.f$1);
    }
}
