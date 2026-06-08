package com.android.settingslib.users;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.android.settingslib.drawable.CircleFramedDrawable;
import java.io.File;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CreateUserDialogController$$ExternalSyntheticLambda5 implements Callable {
    public /* synthetic */ CreateUserDialogController f$0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        CreateUserDialogController createUserDialogController = this.f$0;
        createUserDialogController.getClass();
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(new File(createUserDialogController.mCachedDrawablePath).getAbsolutePath());
        createUserDialogController.mSavedPhoto = bitmapDecodeFile;
        Activity activity = createUserDialogController.mActivity;
        int i = CircleFramedDrawable.$r8$clinit;
        CircleFramedDrawable circleFramedDrawable = new CircleFramedDrawable(bitmapDecodeFile, activity.getResources().getDimensionPixelSize(17105871));
        createUserDialogController.mSavedDrawable = circleFramedDrawable;
        return circleFramedDrawable;
    }
}
