package com.android.wm.shell.pip;

import android.view.SurfaceControl;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipTaskOrganizer$$ExternalSyntheticLambda11 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipTaskOrganizer f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ PipTaskOrganizer$$ExternalSyntheticLambda11(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                PipTaskOrganizer pipTaskOrganizer = this.f$0;
                ((HandlerExecutor) pipTaskOrganizer.mMainExecutor).execute((PipTaskOrganizer$1$$ExternalSyntheticLambda2) this.f$1);
                break;
            default:
                PipTaskOrganizer pipTaskOrganizer2 = this.f$0;
                WeakReference weakReference = (WeakReference) this.f$1;
                pipTaskOrganizer2.getClass();
                SurfaceControl surfaceControl = (SurfaceControl) weakReference.get();
                if (surfaceControl != null && surfaceControl.isValid() && surfaceControl == pipTaskOrganizer2.mPipOverlay) {
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                        ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -4618800347912193311L, 0, String.valueOf(surfaceControl));
                    }
                    pipTaskOrganizer2.removeContentOverlay(surfaceControl);
                    break;
                }
                break;
        }
    }
}
