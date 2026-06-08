package com.android.wm.shell.shared.animation;

import android.util.ArrayMap;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PhysicsAnimator$startInternal$3 implements PhysicsAnimator.EndListener {
    public /* synthetic */ FloatPropertyCompat $animatedProperty;
    public /* synthetic */ float $flingMax;
    public /* synthetic */ float $flingMin;
    public /* synthetic */ PhysicsAnimator.SpringConfig $springConfig;
    public /* synthetic */ PhysicsAnimator this$0;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.android.wm.shell.shared.animation.PhysicsAnimator.EndListener
    public final void onAnimationEnd(Object obj, FloatPropertyCompat floatPropertyCompat, boolean z, boolean z2, float f, float f2) {
        PhysicsAnimator.SpringConfig springConfig = this.$springConfig;
        float f3 = this.$flingMax;
        FloatPropertyCompat floatPropertyCompat2 = this.$animatedProperty;
        if (floatPropertyCompat.equals(floatPropertyCompat2) && z && !z2) {
            boolean z3 = Math.abs(f2) > 0.0f;
            float f4 = this.$flingMin;
            boolean z4 = f4 <= f && f <= f3;
            if (z3 || !z4) {
                springConfig.startVelocity = f2;
                float f5 = springConfig.finalPosition;
                WeakHashMap weakHashMap = PhysicsAnimatorKt.animators;
                if (f5 == -3.4028235E38f) {
                    if (z3) {
                        if (f2 < 0.0f) {
                            f3 = f4;
                        }
                        springConfig.finalPosition = f3;
                    } else if (!z4) {
                        if (f < f4) {
                            f3 = f4;
                        }
                        springConfig.finalPosition = f3;
                    }
                }
                PhysicsAnimator physicsAnimator = this.this$0;
                ArrayMap arrayMap = physicsAnimator.springAnimations;
                Object obj2 = arrayMap.get(floatPropertyCompat2);
                Object obj3 = obj2;
                if (obj2 == null) {
                    SpringAnimation springAnimation = new SpringAnimation(obj, floatPropertyCompat2);
                    physicsAnimator.configureDynamicAnimation(springAnimation, floatPropertyCompat2);
                    arrayMap.put(floatPropertyCompat2, springAnimation);
                    obj3 = springAnimation;
                }
                SpringAnimation springAnimation2 = (SpringAnimation) obj3;
                springConfig.applyToAnimation$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(springAnimation2);
                springAnimation2.start();
            }
        }
    }
}
