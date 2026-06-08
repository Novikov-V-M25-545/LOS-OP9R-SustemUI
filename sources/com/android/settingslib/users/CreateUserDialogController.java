package com.android.settingslib.users;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.UserHandle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.android.internal.util.UserIcons;
import com.android.settingslib.RestrictedLockUtils;
import com.android.settingslib.RestrictedLockUtilsInternal;
import com.android.settingslib.drawable.CircleFramedDrawable;
import com.android.settingslib.users.EditUserPhotoController;
import com.android.settingslib.utils.CustomDialogHelper;
import com.android.settingslib.utils.ThreadUtils;
import com.android.wm.shell.R;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CreateUserDialogController {
    public Activity mActivity;
    public ActivityStarter mActivityStarter;
    public String mCachedDrawablePath;
    public Runnable mCancelCallback;
    public int mCurrentState;
    public CustomDialogHelper mCustomDialogHelper;
    public View mEditUserInfoView;
    public EditUserPhotoController mEditUserPhotoController;
    public final String mFileAuthority;
    public View mGrantAdminView;
    public Boolean mIsAdmin;
    public Drawable mNewUserIcon;
    public CircleFramedDrawable mSavedDrawable;
    public String mSavedName;
    public Bitmap mSavedPhoto;
    public NewUserData mSuccessCallback;
    public Dialog mUserCreationDialog;
    public String mUserName;
    public EditText mUserNameView;
    public boolean mWaitingForActivityResult;

    public CreateUserDialogController(String str) {
        this.mFileAuthority = str;
    }

    public final Dialog createDialog(Activity activity, ActivityStarter activityStarter, boolean z, NewUserData newUserData, Runnable runnable) {
        this.mActivity = activity;
        CustomDialogHelper customDialogHelper = new CustomDialogHelper();
        View viewInflate = LayoutInflater.from(activity).inflate(R.layout.dialog_with_icon, (ViewGroup) null);
        customDialogHelper.mDialogIcon = (ImageView) viewInflate.findViewById(R.id.dialog_with_icon_icon);
        customDialogHelper.mDialogTitle = (TextView) viewInflate.findViewById(R.id.dialog_with_icon_title);
        customDialogHelper.mDialogMessage = (TextView) viewInflate.findViewById(R.id.dialog_with_icon_message);
        customDialogHelper.mCustomLayout = (LinearLayout) viewInflate.findViewById(R.id.custom_layout);
        customDialogHelper.mPositiveButton = (Button) viewInflate.findViewById(R.id.button_ok);
        customDialogHelper.mNegativeButton = (Button) viewInflate.findViewById(R.id.button_cancel);
        customDialogHelper.mBackButton = (Button) viewInflate.findViewById(R.id.button_back);
        AlertDialog alertDialogCreate = new AlertDialog.Builder(activity).setView(viewInflate).setCancelable(true).create();
        customDialogHelper.mDialog = alertDialogCreate;
        alertDialogCreate.getWindow().setSoftInputMode(4);
        this.mCustomDialogHelper = customDialogHelper;
        this.mSuccessCallback = newUserData;
        this.mCancelCallback = runnable;
        this.mActivityStarter = activityStarter;
        View viewInflate2 = View.inflate(this.mActivity, R.layout.grant_admin_dialog_content, null);
        this.mGrantAdminView = viewInflate2;
        this.mCustomDialogHelper.mCustomLayout.addView(viewInflate2);
        RadioGroup radioGroup = (RadioGroup) this.mGrantAdminView.findViewById(R.id.choose_admin);
        CreateUserDialogController$$ExternalSyntheticLambda4 createUserDialogController$$ExternalSyntheticLambda4 = new CreateUserDialogController$$ExternalSyntheticLambda4();
        createUserDialogController$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        radioGroup.setOnCheckedChangeListener(createUserDialogController$$ExternalSyntheticLambda4);
        if (Boolean.TRUE.equals(this.mIsAdmin)) {
            ((RadioButton) radioGroup.findViewById(R.id.grant_admin_yes)).setChecked(true);
        } else if (Boolean.FALSE.equals(this.mIsAdmin)) {
            ((RadioButton) radioGroup.findViewById(R.id.grant_admin_no)).setChecked(true);
        }
        View viewInflate3 = View.inflate(this.mActivity, R.layout.edit_user_info_dialog_content, null);
        this.mEditUserInfoView = viewInflate3;
        this.mCustomDialogHelper.mCustomLayout.addView(viewInflate3);
        EditText editText = (EditText) this.mEditUserInfoView.findViewById(R.id.user_name);
        this.mUserNameView = editText;
        String str = this.mSavedName;
        if (str == null) {
            editText.setText(R.string.user_new_user_name);
        } else {
            editText.setText(str);
        }
        ImageView imageView = (ImageView) this.mEditUserInfoView.findViewById(R.id.user_photo);
        Drawable defaultUserIcon = UserIcons.getDefaultUserIcon(this.mActivity.getResources(), -10000, false);
        if (this.mCachedDrawablePath != null) {
            MoreExecutors.ListeningDecorator backgroundExecutor = ThreadUtils.getBackgroundExecutor();
            CreateUserDialogController$$ExternalSyntheticLambda5 createUserDialogController$$ExternalSyntheticLambda5 = new CreateUserDialogController$$ExternalSyntheticLambda5();
            createUserDialogController$$ExternalSyntheticLambda5.f$0 = this;
            VarHandle.storeStoreFence();
            ListenableFuture listenableFutureSubmit = backgroundExecutor.submit((Callable) createUserDialogController$$ExternalSyntheticLambda5);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.val$userPhotoView = imageView;
            VarHandle.storeStoreFence();
            Futures.addCallback(listenableFutureSubmit, anonymousClass1, this.mActivity.getMainExecutor());
        } else {
            imageView.setImageDrawable(defaultUserIcon);
        }
        if (isChangePhotoRestrictedByBase(this.mActivity)) {
            this.mEditUserInfoView.findViewById(R.id.add_a_photo_icon).setVisibility(8);
        } else {
            RestrictedLockUtils.EnforcedAdmin changePhotoAdminRestriction = getChangePhotoAdminRestriction(this.mActivity);
            if (changePhotoAdminRestriction != null) {
                CreateUserDialogController$$ExternalSyntheticLambda3 createUserDialogController$$ExternalSyntheticLambda3 = new CreateUserDialogController$$ExternalSyntheticLambda3();
                createUserDialogController$$ExternalSyntheticLambda3.f$0 = this;
                createUserDialogController$$ExternalSyntheticLambda3.f$1 = changePhotoAdminRestriction;
                VarHandle.storeStoreFence();
                imageView.setOnClickListener(createUserDialogController$$ExternalSyntheticLambda3);
            } else {
                this.mEditUserPhotoController = createEditUserPhotoController(imageView);
            }
        }
        CustomDialogHelper customDialogHelper2 = this.mCustomDialogHelper;
        CreateUserDialogController$$ExternalSyntheticLambda1 createUserDialogController$$ExternalSyntheticLambda1 = new CreateUserDialogController$$ExternalSyntheticLambda1(0);
        createUserDialogController$$ExternalSyntheticLambda1.f$0 = this;
        createUserDialogController$$ExternalSyntheticLambda1.f$1 = z;
        VarHandle.storeStoreFence();
        customDialogHelper2.setButton(6, R.string.next, createUserDialogController$$ExternalSyntheticLambda1);
        CustomDialogHelper customDialogHelper3 = this.mCustomDialogHelper;
        CreateUserDialogController$$ExternalSyntheticLambda1 createUserDialogController$$ExternalSyntheticLambda12 = new CreateUserDialogController$$ExternalSyntheticLambda1(1);
        createUserDialogController$$ExternalSyntheticLambda12.f$0 = this;
        createUserDialogController$$ExternalSyntheticLambda12.f$1 = z;
        VarHandle.storeStoreFence();
        customDialogHelper3.setButton(5, R.string.back, createUserDialogController$$ExternalSyntheticLambda12);
        this.mUserCreationDialog = this.mCustomDialogHelper.mDialog;
        updateLayout();
        Dialog dialog = this.mUserCreationDialog;
        CreateUserDialogController$$ExternalSyntheticLambda0 createUserDialogController$$ExternalSyntheticLambda0 = new CreateUserDialogController$$ExternalSyntheticLambda0();
        createUserDialogController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        dialog.setOnDismissListener(createUserDialogController$$ExternalSyntheticLambda0);
        this.mCustomDialogHelper.mDialogMessage.setPadding(10, 10, 10, 10);
        this.mUserCreationDialog.setCanceledOnTouchOutside(true);
        return this.mUserCreationDialog;
    }

    public EditUserPhotoController createEditUserPhotoController(ImageView imageView) {
        Activity activity = this.mActivity;
        ActivityStarter activityStarter = this.mActivityStarter;
        Bitmap bitmap = this.mSavedPhoto;
        CircleFramedDrawable circleFramedDrawable = this.mSavedDrawable;
        EditUserPhotoController editUserPhotoController = new EditUserPhotoController();
        editUserPhotoController.mActivity = activity;
        editUserPhotoController.mActivityStarter = activityStarter;
        editUserPhotoController.mFileAuthority = this.mFileAuthority;
        File file = new File(activity.getCacheDir(), "multi_user");
        editUserPhotoController.mImagesDir = file;
        file.mkdir();
        editUserPhotoController.mImageView = imageView;
        EditUserPhotoController$$ExternalSyntheticLambda0 editUserPhotoController$$ExternalSyntheticLambda0 = new EditUserPhotoController$$ExternalSyntheticLambda0();
        editUserPhotoController$$ExternalSyntheticLambda0.f$0 = editUserPhotoController;
        VarHandle.storeStoreFence();
        imageView.setOnClickListener(editUserPhotoController$$ExternalSyntheticLambda0);
        editUserPhotoController.mNewUserPhotoBitmap = bitmap;
        editUserPhotoController.mNewUserPhotoDrawable = circleFramedDrawable;
        editUserPhotoController.mExecutorService = ThreadUtils.getBackgroundExecutor();
        VarHandle.storeStoreFence();
        return editUserPhotoController;
    }

    public RestrictedLockUtils.EnforcedAdmin getChangePhotoAdminRestriction(Context context) {
        return RestrictedLockUtilsInternal.checkIfRestrictionEnforced(context, "no_set_user_icon", UserHandle.myUserId());
    }

    public boolean isChangePhotoRestrictedByBase(Context context) {
        return RestrictedLockUtilsInternal.hasBaseUserRestriction(context, "no_set_user_icon", UserHandle.myUserId());
    }

    public final void onActivityResult(int i, int i2, Intent intent) {
        int i3 = 0;
        this.mWaitingForActivityResult = false;
        EditUserPhotoController editUserPhotoController = this.mEditUserPhotoController;
        if (editUserPhotoController != null) {
            MoreExecutors.ListeningDecorator listeningDecorator = editUserPhotoController.mExecutorService;
            if (i2 == -1 && i == 1004) {
                if (intent.hasExtra("default_icon_tint_color")) {
                    int intExtra = intent.getIntExtra("default_icon_tint_color", -1);
                    EditUserPhotoController$$ExternalSyntheticLambda2 editUserPhotoController$$ExternalSyntheticLambda2 = new EditUserPhotoController$$ExternalSyntheticLambda2();
                    editUserPhotoController$$ExternalSyntheticLambda2.f$0 = editUserPhotoController;
                    editUserPhotoController$$ExternalSyntheticLambda2.f$1 = intExtra;
                    VarHandle.storeStoreFence();
                    ListenableFuture listenableFutureSubmit = listeningDecorator.submit((Callable) editUserPhotoController$$ExternalSyntheticLambda2);
                    EditUserPhotoController.AnonymousClass1 anonymousClass1 = new EditUserPhotoController.AnonymousClass1(i3);
                    anonymousClass1.this$0 = editUserPhotoController;
                    VarHandle.storeStoreFence();
                    Futures.addCallback(listenableFutureSubmit, anonymousClass1, editUserPhotoController.mImageView.getContext().getMainExecutor());
                    return;
                }
                if (intent.getData() != null) {
                    Uri data = intent.getData();
                    EditUserPhotoController$$ExternalSyntheticLambda1 editUserPhotoController$$ExternalSyntheticLambda1 = new EditUserPhotoController$$ExternalSyntheticLambda1();
                    editUserPhotoController$$ExternalSyntheticLambda1.f$0 = editUserPhotoController;
                    editUserPhotoController$$ExternalSyntheticLambda1.f$1 = data;
                    VarHandle.storeStoreFence();
                    ListenableFuture listenableFutureSubmit2 = listeningDecorator.submit((Callable) editUserPhotoController$$ExternalSyntheticLambda1);
                    EditUserPhotoController.AnonymousClass1 anonymousClass12 = new EditUserPhotoController.AnonymousClass1(1);
                    anonymousClass12.this$0 = editUserPhotoController;
                    VarHandle.storeStoreFence();
                    Futures.addCallback(listenableFutureSubmit2, anonymousClass12, editUserPhotoController.mImageView.getContext().getMainExecutor());
                }
            }
        }
    }

    public final void onRestoreInstanceState(Bundle bundle) {
        this.mCachedDrawablePath = bundle.getString("pending_photo");
        this.mCurrentState = bundle.getInt("current_state");
        if (bundle.containsKey("admin_status")) {
            this.mIsAdmin = Boolean.valueOf(bundle.getBoolean("admin_status"));
        }
        this.mSavedName = bundle.getString("saved_name");
        this.mWaitingForActivityResult = bundle.getBoolean("awaiting_result", false);
    }

    public final void onSaveInstanceState(Bundle bundle) {
        EditUserPhotoController editUserPhotoController;
        if (this.mUserCreationDialog != null && (editUserPhotoController = this.mEditUserPhotoController) != null && this.mCachedDrawablePath == null) {
            this.mCachedDrawablePath = editUserPhotoController.mCachedDrawablePath;
        }
        String str = this.mCachedDrawablePath;
        if (str != null) {
            bundle.putString("pending_photo", str);
        }
        Boolean bool = this.mIsAdmin;
        if (bool != null) {
            bundle.putBoolean("admin_status", Boolean.TRUE.equals(bool));
        }
        bundle.putString("saved_name", this.mUserNameView.getText().toString().trim());
        bundle.putInt("current_state", this.mCurrentState);
        bundle.putBoolean("awaiting_result", this.mWaitingForActivityResult);
    }

    public final void updateLayout() {
        CircleFramedDrawable circleFramedDrawable;
        int i = this.mCurrentState;
        if (i == -1) {
            this.mUserCreationDialog.dismiss();
            return;
        }
        if (i == 0) {
            this.mEditUserInfoView.setVisibility(8);
            this.mGrantAdminView.setVisibility(8);
            SharedPreferences preferences = this.mActivity.getPreferences(0);
            boolean z = preferences.getBoolean("key_add_user_long_message_displayed", false);
            int i2 = z ? R.string.user_add_user_message_short : R.string.user_add_user_message_long;
            if (!z) {
                preferences.edit().putBoolean("key_add_user_long_message_displayed", true).apply();
            }
            Drawable drawable = this.mActivity.getDrawable(R.drawable.ic_person_add);
            CustomDialogHelper customDialogHelper = this.mCustomDialogHelper;
            customDialogHelper.setVisibility(0, true);
            customDialogHelper.setVisibility(2, true);
            customDialogHelper.mDialogIcon.setImageDrawable(drawable);
            customDialogHelper.setButtonEnabled(true);
            customDialogHelper.mDialogTitle.setText(R.string.user_add_user_title);
            customDialogHelper.mDialogMessage.setText(i2);
            customDialogHelper.mNegativeButton.setText(R.string.cancel);
            customDialogHelper.mPositiveButton.setText(R.string.next);
            CustomDialogHelper customDialogHelper2 = this.mCustomDialogHelper;
            customDialogHelper2.mDialogTitle.requestFocus();
            customDialogHelper2.mDialogTitle.sendAccessibilityEvent(8);
            return;
        }
        if (i == 1) {
            this.mEditUserInfoView.setVisibility(8);
            this.mGrantAdminView.setVisibility(0);
            CustomDialogHelper customDialogHelper3 = this.mCustomDialogHelper;
            customDialogHelper3.setVisibility(0, true);
            customDialogHelper3.setVisibility(2, true);
            customDialogHelper3.mDialogIcon.setImageDrawable(this.mActivity.getDrawable(R.drawable.ic_admin_panel_settings));
            customDialogHelper3.mDialogTitle.setText(R.string.user_grant_admin_title);
            customDialogHelper3.mDialogMessage.setText(R.string.user_grant_admin_message);
            customDialogHelper3.mNegativeButton.setText(R.string.back);
            customDialogHelper3.mPositiveButton.setText(R.string.next);
            CustomDialogHelper customDialogHelper4 = this.mCustomDialogHelper;
            customDialogHelper4.mDialogTitle.requestFocus();
            customDialogHelper4.mDialogTitle.sendAccessibilityEvent(8);
            if (this.mIsAdmin == null) {
                this.mCustomDialogHelper.setButtonEnabled(false);
                return;
            }
            return;
        }
        if (i == 2) {
            CustomDialogHelper customDialogHelper5 = this.mCustomDialogHelper;
            customDialogHelper5.setVisibility(0, false);
            customDialogHelper5.setVisibility(2, false);
            customDialogHelper5.mDialogTitle.setText(R.string.user_info_settings_title);
            customDialogHelper5.mNegativeButton.setText(R.string.back);
            customDialogHelper5.mPositiveButton.setText(R.string.done);
            CustomDialogHelper customDialogHelper6 = this.mCustomDialogHelper;
            customDialogHelper6.mDialogTitle.requestFocus();
            customDialogHelper6.mDialogTitle.sendAccessibilityEvent(8);
            this.mEditUserInfoView.setVisibility(0);
            this.mGrantAdminView.setVisibility(8);
            return;
        }
        if (i != 3) {
            if (i < -1) {
                this.mCurrentState = -1;
                updateLayout();
                return;
            } else {
                this.mCurrentState = 3;
                updateLayout();
                return;
            }
        }
        EditUserPhotoController editUserPhotoController = this.mEditUserPhotoController;
        if (editUserPhotoController == null || (circleFramedDrawable = editUserPhotoController.mNewUserPhotoDrawable) == null) {
            circleFramedDrawable = this.mSavedDrawable;
        }
        this.mNewUserIcon = circleFramedDrawable;
        String strTrim = this.mUserNameView.getText().toString().trim();
        String string = this.mActivity.getString(R.string.user_new_user_name);
        if (strTrim.isEmpty()) {
            strTrim = string;
        }
        this.mUserName = strTrim;
        this.mCustomDialogHelper.mDialog.dismiss();
    }

    /* JADX INFO: renamed from: com.android.settingslib.users.CreateUserDialogController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FutureCallback {
        public /* synthetic */ ImageView val$userPhotoView;

        @Override // com.google.common.util.concurrent.FutureCallback
        public final void onSuccess(Object obj) {
            this.val$userPhotoView.setImageDrawable((Drawable) obj);
        }

        @Override // com.google.common.util.concurrent.FutureCallback
        public final void onFailure(Throwable th) {
        }
    }
}
