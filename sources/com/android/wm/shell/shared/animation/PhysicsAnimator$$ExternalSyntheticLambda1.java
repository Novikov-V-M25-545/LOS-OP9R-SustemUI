package com.android.wm.shell.shared.animation;

import android.util.ArrayMap;
import androidx.dynamicanimation.animation.FlingAnimation;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PhysicsAnimator$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ PhysicsAnimator.FlingConfig f$0;
    public /* synthetic */ PhysicsAnimator f$1;
    public /* synthetic */ FloatPropertyCompat f$2;
    public /* synthetic */ Object f$3;
    public /* synthetic */ float f$4;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PhysicsAnimator.FlingConfig flingConfig = this.f$0;
        PhysicsAnimator physicsAnimator = this.f$1;
        FloatPropertyCompat floatPropertyCompat = this.f$2;
        Object obj = this.f$3;
        float f = this.f$4;
        flingConfig.min = Math.min(f, flingConfig.min);
        flingConfig.max = Math.max(f, flingConfig.max);
        physicsAnimator.cancel(floatPropertyCompat);
        ArrayMap arrayMap = physicsAnimator.flingAnimations;
        Object obj2 = arrayMap.get(floatPropertyCompat);
        Object obj3 = obj2;
        if (obj2 == null) {
            FlingAnimation flingAnimation = new FlingAnimation(obj, floatPropertyCompat);
            physicsAnimator.configureDynamicAnimation(flingAnimation, floatPropertyCompat);
            arrayMap.put(floatPropertyCompat, flingAnimation);
            obj3 = flingAnimation;
        }
        FlingAnimation flingAnimation2 = (FlingAnimation) obj3;
        flingAnimation2.setFriction(flingConfig.friction);
        flingAnimation2.mMinValue = flingConfig.min;
        flingAnimation2.mMaxValue = flingConfig.max;
        flingAnimation2.mVelocity = flingConfig.startVelocity;
        flingAnimation2.start();
        return Unit.INSTANCE;
    }
}
