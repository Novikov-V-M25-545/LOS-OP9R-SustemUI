package com.android.wm.shell.bubbles.animation;

import android.view.View;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.lang.Runnable
    public final void run() {
        SpringForce springForce;
        SpringForce springForce2;
        int i = this.$r8$classId;
        int i2 = 0;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                Runnable[] runnableArr = (Runnable[]) obj;
                int length = runnableArr.length;
                while (i2 < length) {
                    runnableArr[i2].run();
                    i2++;
                }
                break;
            case 1:
                Runnable[] runnableArr2 = (Runnable[]) obj;
                int length2 = runnableArr2.length;
                while (i2 < length2) {
                    runnableArr2[i2].run();
                    i2++;
                }
                break;
            default:
                PhysicsAnimationLayout.PhysicsPropertyAnimator physicsPropertyAnimator = (PhysicsAnimationLayout.PhysicsPropertyAnimator) obj;
                PhysicsAnimationLayout physicsAnimationLayout = physicsPropertyAnimator.this$0;
                View view = physicsPropertyAnimator.mView;
                float f = physicsPropertyAnimator.mCurrentPointOnPath.x;
                if (view != null) {
                    int i3 = PhysicsAnimationLayout.$r8$clinit;
                    physicsAnimationLayout.getClass();
                    SpringAnimation springAnimation = (SpringAnimation) view.getTag(PhysicsAnimationLayout.getTagIdForProperty(DynamicAnimation.TRANSLATION_X));
                    if (springAnimation != null && (springForce2 = springAnimation.mSpring) != null) {
                        springForce2.mFinalPosition = f;
                        springAnimation.start();
                    }
                }
                View view2 = physicsPropertyAnimator.mView;
                float f2 = physicsPropertyAnimator.mCurrentPointOnPath.y;
                if (view2 != null) {
                    int i4 = PhysicsAnimationLayout.$r8$clinit;
                    physicsAnimationLayout.getClass();
                    SpringAnimation springAnimation2 = (SpringAnimation) view2.getTag(PhysicsAnimationLayout.getTagIdForProperty(DynamicAnimation.TRANSLATION_Y));
                    if (springAnimation2 != null && (springForce = springAnimation2.mSpring) != null) {
                        springForce.mFinalPosition = f2;
                        springAnimation2.start();
                    }
                }
                break;
        }
    }
}
