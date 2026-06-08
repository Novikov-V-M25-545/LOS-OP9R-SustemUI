package com.android.settingslib.users;

import android.content.res.Resources;
import com.android.internal.util.UserIcons;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class EditUserPhotoController$$ExternalSyntheticLambda2 implements Callable {
    public /* synthetic */ EditUserPhotoController f$0;
    public /* synthetic */ int f$1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        EditUserPhotoController editUserPhotoController = this.f$0;
        int i = this.f$1;
        Resources resources = editUserPhotoController.mActivity.getResources();
        return UserIcons.convertToBitmapAtUserIconSize(resources, UserIcons.getDefaultUserIconInColor(resources, i));
    }
}
