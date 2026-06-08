package com.android.settingslib.users;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CreateUserDialogController$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CreateUserDialogController f$0;
    public /* synthetic */ boolean f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                CreateUserDialogController createUserDialogController = this.f$0;
                boolean z = this.f$1;
                int i = createUserDialogController.mCurrentState;
                int i2 = i + 1;
                createUserDialogController.mCurrentState = i2;
                if (i2 == 1 && !z) {
                    createUserDialogController.mCurrentState = i + 2;
                }
                createUserDialogController.updateLayout();
                break;
            default:
                CreateUserDialogController createUserDialogController2 = this.f$0;
                boolean z2 = this.f$1;
                int i3 = createUserDialogController2.mCurrentState;
                int i4 = i3 - 1;
                createUserDialogController2.mCurrentState = i4;
                if (i4 == 1 && !z2) {
                    createUserDialogController2.mCurrentState = i3 - 2;
                }
                createUserDialogController2.updateLayout();
                break;
        }
    }
}
