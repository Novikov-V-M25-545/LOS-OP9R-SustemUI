package com.android.wm.shell.pip2.phone;

import android.view.SurfaceControl;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipScheduler$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipScheduler f$0;
    public /* synthetic */ Object f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                PipScheduler pipScheduler = this.f$0;
                ((PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory) pipScheduler.mSurfaceControlTransactionFactory).getTransaction().remove((SurfaceControl) this.f$1).apply();
                break;
            default:
                PipScheduler pipScheduler2 = this.f$0;
                Runnable runnable = (Runnable) this.f$1;
                pipScheduler2.getClass();
                runnable.run();
                pipScheduler2.mOverlayFadeoutAnimator = null;
                break;
        }
    }
}
