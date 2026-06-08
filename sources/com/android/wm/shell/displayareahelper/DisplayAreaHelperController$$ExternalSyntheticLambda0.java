package com.android.wm.shell.displayareahelper;

import android.view.SurfaceControl;
import com.android.systemui.unfold.FullscreenLightRevealAnimationController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DisplayAreaHelperController$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DisplayAreaHelperController f$0;
    public /* synthetic */ SurfaceControl.Builder f$2;
    public /* synthetic */ FullscreenLightRevealAnimationController.AnonymousClass1 f$3;

    @Override // java.lang.Runnable
    public final void run() {
        DisplayAreaHelperController displayAreaHelperController = this.f$0;
        SurfaceControl.Builder builder = this.f$2;
        FullscreenLightRevealAnimationController.AnonymousClass1 anonymousClass1 = this.f$3;
        SurfaceControl surfaceControl = (SurfaceControl) displayAreaHelperController.mRootDisplayAreaOrganizer.mLeashes.get(0);
        if (surfaceControl != null) {
            builder.setParent(surfaceControl);
        }
        anonymousClass1.accept(builder);
    }
}
