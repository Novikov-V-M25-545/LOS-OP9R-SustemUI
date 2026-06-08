package com.android.wm.shell.recents;

import android.window.PictureInPictureSurfaceTransaction;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.RecentsTransitionHandler;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ RecentsTransitionHandler.RecentsController f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ PictureInPictureSurfaceTransaction f$2;

    @Override // java.lang.Runnable
    public final void run() {
        RecentsTransitionHandler.RecentsController recentsController = this.f$0;
        int i = this.f$1;
        PictureInPictureSurfaceTransaction pictureInPictureSurfaceTransaction = this.f$2;
        int i2 = RecentsTransitionHandler.RecentsController.$r8$clinit;
        recentsController.getClass();
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENTS_TRANSITION_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION, 518525023057359864L, 53, Long.valueOf(recentsController.mInstanceId), Long.valueOf(i), Boolean.valueOf(recentsController.mFinishCB != null));
        }
        if (recentsController.mFinishCB == null) {
            return;
        }
        recentsController.mPipTransaction = pictureInPictureSurfaceTransaction;
        recentsController.mPipTaskId = i;
    }
}
