package com.android.wm.shell.bubbles.animation;

import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ SpringForce f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ SpringAnimation f$4;
    public /* synthetic */ float f$5;

    @Override // java.lang.Runnable
    public final void run() {
        SpringForce springForce = this.f$0;
        float f = this.f$1;
        float f2 = this.f$2;
        float f3 = this.f$3;
        SpringAnimation springAnimation = this.f$4;
        float f4 = this.f$5;
        springForce.setStiffness(f);
        springForce.setDampingRatio(f2);
        if (f3 > -3.4028235E38f) {
            springAnimation.mVelocity = f3;
        }
        springForce.mFinalPosition = f4;
        springAnimation.start();
    }
}
