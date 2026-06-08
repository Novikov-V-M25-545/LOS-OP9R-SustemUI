package com.android.settingslib.users;

import android.content.DialogInterface;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CreateUserDialogController$$ExternalSyntheticLambda0 implements DialogInterface.OnDismissListener {
    public /* synthetic */ CreateUserDialogController f$0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        CreateUserDialogController createUserDialogController = this.f$0;
        if (createUserDialogController.mCurrentState == 3) {
            NewUserData newUserData = createUserDialogController.mSuccessCallback;
            if (newUserData != null) {
                EditUserPhotoController editUserPhotoController = createUserDialogController.mEditUserPhotoController;
                if (editUserPhotoController != null && createUserDialogController.mCachedDrawablePath == null) {
                    createUserDialogController.mCachedDrawablePath = editUserPhotoController.mCachedDrawablePath;
                }
                newUserData.onSuccess(createUserDialogController.mUserName, createUserDialogController.mNewUserIcon, createUserDialogController.mCachedDrawablePath, Boolean.valueOf(Boolean.TRUE.equals(createUserDialogController.mIsAdmin)));
            }
        } else {
            Runnable runnable = createUserDialogController.mCancelCallback;
            if (runnable != null) {
                runnable.run();
            }
        }
        createUserDialogController.mUserCreationDialog = null;
        createUserDialogController.mCustomDialogHelper = null;
        createUserDialogController.mEditUserPhotoController = null;
        createUserDialogController.mSavedPhoto = null;
        createUserDialogController.mSavedName = null;
        createUserDialogController.mSavedDrawable = null;
        createUserDialogController.mIsAdmin = null;
        createUserDialogController.mActivity = null;
        createUserDialogController.mActivityStarter = null;
        createUserDialogController.mGrantAdminView = null;
        createUserDialogController.mEditUserInfoView = null;
        createUserDialogController.mUserNameView = null;
        createUserDialogController.mSuccessCallback = null;
        createUserDialogController.mCancelCallback = null;
        createUserDialogController.mCachedDrawablePath = null;
        createUserDialogController.mCurrentState = 0;
    }
}
