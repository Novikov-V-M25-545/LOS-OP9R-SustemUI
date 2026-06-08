package com.android.wm.shell.pip2.phone.transition;

import android.view.SurfaceControl;
import android.window.TransitionInfo;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipExpandHandler$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipExpandHandler f$0;
    public /* synthetic */ SurfaceControl f$1;
    public /* synthetic */ TransitionInfo.Change f$2;
    public /* synthetic */ Object f$3;
    public /* synthetic */ SurfaceControl.Transaction f$4;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                PipExpandHandler pipExpandHandler = this.f$0;
                SurfaceControl surfaceControl = this.f$1;
                TransitionInfo.Change change = this.f$2;
                TransitionInfo transitionInfo = (TransitionInfo) this.f$3;
                SurfaceControl.Transaction transaction = this.f$4;
                pipExpandHandler.mPipInteractionHandler.begin(surfaceControl, 0);
                if (change != null && pipExpandHandler.mPipDesktopState.isDesktopWindowingPipEnabled()) {
                    int iFindRootIndex = transitionInfo.findRootIndex(pipExpandHandler.mPipDisplayLayoutState.mDisplayId);
                    int windowingMode = change.getTaskInfo().getWindowingMode();
                    if (iFindRootIndex != -1 && windowingMode == 5) {
                        transaction.reparent(surfaceControl, transitionInfo.getRoot(iFindRootIndex).getLeash());
                        transaction.setAlpha(change.getLeash(), 0.0f);
                    } else if (windowingMode == 1) {
                        change.setStartAbsBounds(change.getEndAbsBounds());
                        transaction.setPosition(change.getLeash(), change.getStartAbsBounds().left, change.getStartAbsBounds().top);
                        transaction.setCrop(change.getLeash(), change.getEndAbsBounds());
                    }
                    break;
                }
                break;
            default:
                PipExpandHandler pipExpandHandler2 = this.f$0;
                TransitionInfo.Change change2 = this.f$2;
                SurfaceControl.Transaction transaction2 = this.f$4;
                SurfaceControl surfaceControl2 = this.f$1;
                TransitionInfo.Change change3 = (TransitionInfo.Change) this.f$3;
                if (change2.getTaskInfo() == null) {
                    transaction2.setCrop(surfaceControl2, null);
                }
                if (change3 != null && pipExpandHandler2.mPipDesktopState.isDesktopWindowingPipEnabled() && change3.getTaskInfo().getWindowingMode() == 5) {
                    transaction2.reparent(surfaceControl2, change3.getLeash());
                    transaction2.setPosition(surfaceControl2, change2.getEndRelOffset().x, change2.getEndRelOffset().y);
                    transaction2.setAlpha(change3.getLeash(), 1.0f);
                }
                pipExpandHandler2.finishTransition$2();
                pipExpandHandler2.mPipInteractionHandler.mInteractionJankMonitor.end(35);
                break;
        }
    }
}
