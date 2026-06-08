package com.android.systemui.statusbar.notification;

import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PhysicsPropertyAnimatorKt$startAnimation$2 implements DynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ Ref$ObjectRef $animator;
    public /* synthetic */ PropertyData $propertyData;

    public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
        boolean z = Math.signum(f2) == Math.signum(this.$propertyData.startOffset);
        boolean z2 = ((SpringAnimation) this.$animator.element).getSpring().getDampingRatio() == 1.0f;
        boolean z3 = Math.signum(f) == Math.signum(this.$propertyData.startOffset);
        if (!z3 && z && !z2) {
            ((SpringAnimation) this.$animator.element).getSpring().setDampingRatio(1.0f);
        } else if (z3) {
            if (z2 || z) {
                ((SpringAnimation) this.$animator.element).skipToEnd();
            }
        }
    }
}
