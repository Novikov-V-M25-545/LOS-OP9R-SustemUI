package com.android.settingslib.users;

import android.graphics.Bitmap;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class EditUserPhotoController$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ EditUserPhotoController f$0;

    @Override // java.lang.Runnable
    public final void run() {
        EditUserPhotoController editUserPhotoController = this.f$0;
        File file = null;
        if (editUserPhotoController.mNewUserPhotoBitmap != null) {
            try {
                File file2 = new File(editUserPhotoController.mImagesDir, "NewUserPhoto.png");
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                editUserPhotoController.mNewUserPhotoBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                file = file2;
            } catch (IOException e) {
                Log.e("EditUserPhotoController", "Cannot create temp file", e);
            }
        }
        editUserPhotoController.mCachedDrawablePath = file.getPath();
    }
}
