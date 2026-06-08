package com.android.systemui.mediaprojection.permission;

import android.content.DialogInterface;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaProjectionPermissionActivity$$ExternalSyntheticLambda4 implements DialogInterface.OnCancelListener {
    public /* synthetic */ MediaProjectionPermissionActivity f$0;

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        MediaProjectionPermissionActivity mediaProjectionPermissionActivity = this.f$0;
        int i = MediaProjectionPermissionActivity.$r8$clinit;
        if (mediaProjectionPermissionActivity.isFinishing()) {
            return;
        }
        mediaProjectionPermissionActivity.finish();
    }
}
