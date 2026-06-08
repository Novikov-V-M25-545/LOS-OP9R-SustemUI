package com.android.wm.shell.pip2.phone;

import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.wm.shell.pip2.animation.PipEnterAnimator;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipTransition$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipEnterAnimator f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ PipTransition$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.setEnterStartState((TransitionInfo.Change) this.f$1);
                break;
            default:
                PipTransition pipTransition = (PipTransition) this.f$1;
                PipEnterAnimator pipEnterAnimator = this.f$0;
                PipAppIconOverlay pipAppIconOverlay = pipEnterAnimator.mContentOverlay;
                if ((pipAppIconOverlay == null ? null : pipAppIconOverlay.mLeash) != null) {
                    PipScheduler pipScheduler = pipTransition.mPipScheduler;
                    SurfaceControl surfaceControl = pipAppIconOverlay != null ? pipAppIconOverlay.mLeash : null;
                    PipTransition$$ExternalSyntheticLambda1 pipTransition$$ExternalSyntheticLambda1 = new PipTransition$$ExternalSyntheticLambda1(2);
                    pipTransition$$ExternalSyntheticLambda1.f$0 = pipEnterAnimator;
                    VarHandle.storeStoreFence();
                    pipScheduler.startOverlayFadeoutAnimation(surfaceControl, true, pipTransition$$ExternalSyntheticLambda1);
                }
                pipTransition.finishTransition();
                break;
        }
    }
}
