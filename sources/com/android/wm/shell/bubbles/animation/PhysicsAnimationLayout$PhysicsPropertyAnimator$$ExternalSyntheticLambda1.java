package com.android.wm.shell.bubbles.animation;

import androidx.dynamicanimation.animation.SpringAnimation;
import com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ PhysicsAnimationLayout.PhysicsPropertyAnimator f$0;
    public /* synthetic */ SpringAnimation f$1;
    public /* synthetic */ SpringAnimation f$2;
    public /* synthetic */ SpringAnimation f$3;

    @Override // java.lang.Runnable
    public final void run() {
        PhysicsAnimationLayout.PhysicsPropertyAnimator physicsPropertyAnimator = this.f$0;
        SpringAnimation springAnimation = this.f$1;
        SpringAnimation springAnimation2 = this.f$2;
        SpringAnimation springAnimation3 = this.f$3;
        if (springAnimation.mRunning || springAnimation2.mRunning || springAnimation3.mRunning) {
            return;
        }
        Runnable[] runnableArr = physicsPropertyAnimator.mPositionEndActions;
        if (runnableArr != null) {
            for (Runnable runnable : runnableArr) {
                runnable.run();
            }
        }
        physicsPropertyAnimator.mPositionEndActions = null;
    }
}
