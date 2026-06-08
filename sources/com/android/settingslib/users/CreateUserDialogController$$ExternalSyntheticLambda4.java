package com.android.settingslib.users;

import android.widget.RadioGroup;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CreateUserDialogController$$ExternalSyntheticLambda4 implements RadioGroup.OnCheckedChangeListener {
    public /* synthetic */ CreateUserDialogController f$0;

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public final void onCheckedChanged(RadioGroup radioGroup, int i) {
        CreateUserDialogController createUserDialogController = this.f$0;
        createUserDialogController.mCustomDialogHelper.setButtonEnabled(true);
        createUserDialogController.mIsAdmin = Boolean.valueOf(i == R.id.grant_admin_yes);
    }
}
