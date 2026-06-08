package com.android.wm.shell.transition;

import android.view.SurfaceControl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DefaultTransitionHandler$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DefaultTransitionHandler f$0;
    public /* synthetic */ WindowThumbnail f$1;
    public /* synthetic */ SurfaceControl.Transaction f$2;
    public /* synthetic */ DefaultTransitionHandler$$ExternalSyntheticLambda2 f$3;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                DefaultTransitionHandler defaultTransitionHandler = this.f$0;
                WindowThumbnail windowThumbnail = this.f$1;
                SurfaceControl.Transaction transaction = this.f$2;
                DefaultTransitionHandler$$ExternalSyntheticLambda2 defaultTransitionHandler$$ExternalSyntheticLambda2 = this.f$3;
                SurfaceControl surfaceControl = windowThumbnail.mSurfaceControl;
                if (surfaceControl != null) {
                    transaction.remove(surfaceControl);
                    transaction.apply();
                    windowThumbnail.mSurfaceControl.release();
                    windowThumbnail.mSurfaceControl = null;
                }
                defaultTransitionHandler.mTransactionPool.release(transaction);
                defaultTransitionHandler$$ExternalSyntheticLambda2.run();
                break;
            default:
                DefaultTransitionHandler defaultTransitionHandler2 = this.f$0;
                WindowThumbnail windowThumbnail2 = this.f$1;
                SurfaceControl.Transaction transaction2 = this.f$2;
                DefaultTransitionHandler$$ExternalSyntheticLambda2 defaultTransitionHandler$$ExternalSyntheticLambda22 = this.f$3;
                SurfaceControl surfaceControl2 = windowThumbnail2.mSurfaceControl;
                if (surfaceControl2 != null) {
                    transaction2.remove(surfaceControl2);
                    transaction2.apply();
                    windowThumbnail2.mSurfaceControl.release();
                    windowThumbnail2.mSurfaceControl = null;
                }
                defaultTransitionHandler2.mTransactionPool.release(transaction2);
                defaultTransitionHandler$$ExternalSyntheticLambda22.run();
                break;
        }
    }
}
