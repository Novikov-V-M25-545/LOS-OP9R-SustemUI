package com.android.wm.shell.shared.animation;

import android.util.ArrayMap;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FlingAnimation;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PhysicsAnimator$configureDynamicAnimation$2$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ FloatPropertyCompat f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ DynamicAnimation f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        FloatPropertyCompat floatPropertyCompat = this.f$0;
        boolean z2 = this.f$1;
        float f = this.f$2;
        float f2 = this.f$3;
        PhysicsAnimator.InternalListener internalListener = (PhysicsAnimator.InternalListener) obj;
        boolean z3 = this.f$4 instanceof FlingAnimation;
        PhysicsAnimator physicsAnimator = internalListener.this$0;
        Object obj2 = internalListener.target;
        if (!internalListener.properties.contains(floatPropertyCompat)) {
            z = false;
            break;
        }
        internalListener.numPropertiesAnimating--;
        internalListener.maybeDispatchUpdates();
        if (internalListener.undispatchedUpdates.containsKey(floatPropertyCompat)) {
            for (PhysicsAnimator.UpdateListener updateListener : internalListener.updateListeners) {
                new ArrayMap().put(floatPropertyCompat, internalListener.undispatchedUpdates.get(floatPropertyCompat));
                updateListener.onAnimationUpdateForProperty(obj2);
            }
            internalListener.undispatchedUpdates.remove(floatPropertyCompat);
        }
        boolean zArePropertiesAnimating = physicsAnimator.arePropertiesAnimating(internalListener.properties);
        z = !zArePropertiesAnimating;
        Iterator it = internalListener.endListeners.iterator();
        while (it.hasNext()) {
            ((PhysicsAnimator.EndListener) it.next()).onAnimationEnd(obj2, floatPropertyCompat, z3, z2, f, f2);
            if (physicsAnimator.isPropertyAnimating(floatPropertyCompat)) {
                z = false;
                break;
            }
        }
        if (!zArePropertiesAnimating) {
            if (!z2) {
                Iterator it2 = internalListener.endActions.iterator();
                while (it2.hasNext()) {
                    ((Function0) it2.next()).invoke();
                }
            }
            Iterator it3 = internalListener.endOrCancelActions.iterator();
            while (it3.hasNext()) {
                ((Function0) it3.next()).invoke();
            }
        }
        return Boolean.valueOf(z);
    }
}
