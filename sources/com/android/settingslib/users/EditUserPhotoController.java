package com.android.settingslib.users;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import android.widget.ImageView;
import com.android.settingslib.drawable.CircleFramedDrawable;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.MoreExecutors;
import java.io.File;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EditUserPhotoController {
    public Activity mActivity;
    public ActivityStarter mActivityStarter;
    public String mCachedDrawablePath;
    public MoreExecutors.ListeningDecorator mExecutorService;
    public String mFileAuthority;
    public ImageView mImageView;
    public File mImagesDir;
    public Bitmap mNewUserPhotoBitmap;
    public CircleFramedDrawable mNewUserPhotoDrawable;

    /* JADX INFO: renamed from: -$$Nest$monPhotoProcessed, reason: not valid java name */
    public static void m907$$Nest$monPhotoProcessed(EditUserPhotoController editUserPhotoController, Bitmap bitmap) {
        if (bitmap == null) {
            editUserPhotoController.getClass();
            return;
        }
        editUserPhotoController.mNewUserPhotoBitmap = bitmap;
        MoreExecutors.ListeningDecorator listeningDecorator = editUserPhotoController.mExecutorService;
        EditUserPhotoController$$ExternalSyntheticLambda3 editUserPhotoController$$ExternalSyntheticLambda3 = new EditUserPhotoController$$ExternalSyntheticLambda3();
        editUserPhotoController$$ExternalSyntheticLambda3.f$0 = editUserPhotoController;
        VarHandle.storeStoreFence();
        listeningDecorator.submit((Runnable) editUserPhotoController$$ExternalSyntheticLambda3);
        Context context = editUserPhotoController.mImageView.getContext();
        Bitmap bitmap2 = editUserPhotoController.mNewUserPhotoBitmap;
        int i = CircleFramedDrawable.$r8$clinit;
        CircleFramedDrawable circleFramedDrawable = new CircleFramedDrawable(bitmap2, context.getResources().getDimensionPixelSize(17105871));
        editUserPhotoController.mNewUserPhotoDrawable = circleFramedDrawable;
        editUserPhotoController.mImageView.setImageDrawable(circleFramedDrawable);
    }

    /* JADX INFO: renamed from: com.android.settingslib.users.EditUserPhotoController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FutureCallback {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ EditUserPhotoController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // com.google.common.util.concurrent.FutureCallback
        public final void onFailure(Throwable th) {
            switch (this.$r8$classId) {
                case 0:
                    Log.e("EditUserPhotoController", "Error processing default icon", th);
                    break;
            }
        }

        @Override // com.google.common.util.concurrent.FutureCallback
        public final void onSuccess(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    EditUserPhotoController.m907$$Nest$monPhotoProcessed(this.this$0, (Bitmap) obj);
                    break;
                default:
                    EditUserPhotoController.m907$$Nest$monPhotoProcessed(this.this$0, (Bitmap) obj);
                    break;
            }
        }

        private final void onFailure$com$android$settingslib$users$EditUserPhotoController$2(Throwable th) {
        }
    }
}
