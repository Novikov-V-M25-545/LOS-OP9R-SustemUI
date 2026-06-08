package com.android.systemui.mediaprojection.permission;

import com.android.systemui.statusbar.phone.AlertDialogWithDelegate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaProjectionPermissionActivity$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                int i2 = MediaProjectionPermissionActivity.$r8$clinit;
                ((MediaProjectionPermissionActivity) obj).finish(0, null);
                break;
            case 1:
                MediaProjectionPermissionActivity mediaProjectionPermissionActivity = (MediaProjectionPermissionActivity) obj;
                int i3 = MediaProjectionPermissionActivity.$r8$clinit;
                if (!mediaProjectionPermissionActivity.isFinishing()) {
                    mediaProjectionPermissionActivity.finish();
                }
                break;
            default:
                ((AlertDialogWithDelegate) obj).show();
                break;
        }
    }
}
