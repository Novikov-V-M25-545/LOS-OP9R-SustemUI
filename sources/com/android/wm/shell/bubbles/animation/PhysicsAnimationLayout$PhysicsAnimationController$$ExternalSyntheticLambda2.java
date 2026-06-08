package com.android.wm.shell.bubbles.animation;

import androidx.dynamicanimation.animation.DynamicAnimation;
import com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PhysicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ PhysicsAnimationLayout.PhysicsAnimationController f$0;
    public /* synthetic */ DynamicAnimation.ViewProperty[] f$1;
    public /* synthetic */ Runnable f$2;

    @Override // java.lang.Runnable
    public final void run() {
        PhysicsAnimationLayout.PhysicsAnimationController physicsAnimationController = this.f$0;
        DynamicAnimation.ViewProperty[] viewPropertyArr = this.f$1;
        Runnable runnable = this.f$2;
        PhysicsAnimationLayout physicsAnimationLayout = physicsAnimationController.mLayout;
        for (int i = 0; i < physicsAnimationLayout.getChildCount(); i++) {
            if (PhysicsAnimationLayout.arePropertiesAnimatingOnView(physicsAnimationLayout.getChildAt(i), viewPropertyArr)) {
                return;
            }
        }
        runnable.run();
        for (DynamicAnimation.ViewProperty viewProperty : viewPropertyArr) {
            physicsAnimationController.mLayout.mEndActionForProperty.remove(viewProperty);
        }
    }
}
