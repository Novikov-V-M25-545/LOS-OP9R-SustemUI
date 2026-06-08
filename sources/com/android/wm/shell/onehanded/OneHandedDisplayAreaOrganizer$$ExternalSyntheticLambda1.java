package com.android.wm.shell.onehanded;

import android.view.SurfaceControl;
import android.window.WindowContainerToken;
import com.android.wm.shell.onehanded.OneHandedAnimationController;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class OneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda1 implements BiConsumer {
    public /* synthetic */ OneHandedDisplayAreaOrganizer f$0;
    public /* synthetic */ SurfaceControl.Transaction f$1;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        OneHandedDisplayAreaOrganizer oneHandedDisplayAreaOrganizer = this.f$0;
        SurfaceControl.Transaction transaction = this.f$1;
        SurfaceControl surfaceControl = (SurfaceControl) obj2;
        OneHandedAnimationController.OneHandedTransitionAnimator oneHandedTransitionAnimator = (OneHandedAnimationController.OneHandedTransitionAnimator) oneHandedDisplayAreaOrganizer.mAnimationController.mAnimatorMap.remove((WindowContainerToken) obj);
        if (oneHandedTransitionAnimator != null && oneHandedTransitionAnimator.isRunning()) {
            oneHandedTransitionAnimator.cancel();
        }
        transaction.setPosition(surfaceControl, 0.0f, 0.0f).setWindowCrop(surfaceControl, -1, -1).setCornerRadius(surfaceControl, -1.0f);
    }
}
