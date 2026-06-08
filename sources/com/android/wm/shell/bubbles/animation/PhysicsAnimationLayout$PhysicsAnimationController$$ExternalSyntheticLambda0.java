package com.android.wm.shell.bubbles.animation;

import androidx.dynamicanimation.animation.DynamicAnimation;
import com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PhysicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda0 {
    public /* synthetic */ PhysicsAnimationLayout.PhysicsAnimationController f$0;
    public /* synthetic */ Set f$1;
    public /* synthetic */ List f$2;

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
    public final void startAll(Runnable[] runnableArr) {
        PhysicsAnimationLayout.PhysicsAnimationController physicsAnimationController = this.f$0;
        Set set = this.f$1;
        List list = this.f$2;
        PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda0 physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda0 = new PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda0(1);
        physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda0.f$0 = runnableArr;
        VarHandle.storeStoreFence();
        if (physicsAnimationController.mLayout.getChildCount() == 0) {
            physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda0.run();
            return;
        }
        physicsAnimationController.setEndActionForMultipleProperties(physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda0, (DynamicAnimation.ViewProperty[]) set.toArray(new DynamicAnimation.ViewProperty[0]));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((PhysicsAnimationLayout.PhysicsPropertyAnimator) it.next()).start(new Runnable[0]);
        }
    }
}
