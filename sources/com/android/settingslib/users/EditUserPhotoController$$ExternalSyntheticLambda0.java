package com.android.settingslib.users;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class EditUserPhotoController$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ EditUserPhotoController f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        EditUserPhotoController editUserPhotoController = this.f$0;
        Intent intent = new Intent("com.android.avatarpicker.FULL_SCREEN_ACTIVITY");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.putExtra("is_user_new", true);
        Activity activity = editUserPhotoController.mActivity;
        intent.setClassName(activity.getString(R.string.config_avatar_picker_package), activity.getString(R.string.config_avatar_picker_class));
        intent.putExtra("file_authority", editUserPhotoController.mFileAuthority);
        editUserPhotoController.mActivityStarter.startActivityForResult(intent);
    }
}
