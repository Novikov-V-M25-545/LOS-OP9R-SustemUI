package com.android.wm.shell.startingsurface;

import android.os.IBinder;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl$$ExternalSyntheticLambda17;
import com.android.wm.shell.startingsurface.StartingWindowController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StartingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ StartingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                StartingWindowController.StartingSurfaceImpl startingSurfaceImpl = (StartingWindowController.StartingSurfaceImpl) this.f$0;
                CentralSurfacesImpl$$ExternalSyntheticLambda17 centralSurfacesImpl$$ExternalSyntheticLambda17 = (CentralSurfacesImpl$$ExternalSyntheticLambda17) this.f$1;
                StartingSurfaceDrawer startingSurfaceDrawer = startingSurfaceImpl.this$0.mStartingSurfaceDrawer;
                startingSurfaceDrawer.mSplashscreenWindowCreator.mSysuiProxy = centralSurfacesImpl$$ExternalSyntheticLambda17;
                startingSurfaceDrawer.mWindowlessSplashWindowCreator.mSysuiProxy = centralSurfacesImpl$$ExternalSyntheticLambda17;
                break;
            default:
                ((StartingWindowController.RemoveStartingObserver) this.f$0).uncertainTrackComplete((IBinder) this.f$1);
                break;
        }
    }
}
