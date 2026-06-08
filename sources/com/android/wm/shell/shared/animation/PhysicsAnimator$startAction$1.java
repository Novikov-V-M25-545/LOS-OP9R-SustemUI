package com.android.wm.shell.shared.animation;

import android.util.ArrayMap;
import android.util.Log;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class PhysicsAnimator$startAction$1 extends FunctionReferenceImpl implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i;
        PhysicsAnimator physicsAnimator = (PhysicsAnimator) this.receiver;
        Object obj = physicsAnimator.weakTarget.get();
        if (obj == null) {
            Log.w("PhysicsAnimator", "Trying to animate a GC-ed object.");
        } else {
            ArrayList arrayList = new ArrayList();
            Set setKeySet = physicsAnimator.springConfigs.keySet();
            Set setKeySet2 = physicsAnimator.flingConfigs.keySet();
            Set mutableSet = CollectionsKt.toMutableSet(setKeySet);
            CollectionsKt__MutableCollectionsKt.addAll(setKeySet2, mutableSet);
            Iterator it = mutableSet.iterator();
            while (true) {
                i = 0;
                if (!it.hasNext()) {
                    break;
                }
                FloatPropertyCompat floatPropertyCompat = (FloatPropertyCompat) it.next();
                PhysicsAnimator.FlingConfig flingConfig = (PhysicsAnimator.FlingConfig) physicsAnimator.flingConfigs.get(floatPropertyCompat);
                PhysicsAnimator.SpringConfig springConfig = (PhysicsAnimator.SpringConfig) physicsAnimator.springConfigs.get(floatPropertyCompat);
                float value = floatPropertyCompat.getValue(obj);
                if (flingConfig != null) {
                    PhysicsAnimator$$ExternalSyntheticLambda1 physicsAnimator$$ExternalSyntheticLambda1 = new PhysicsAnimator$$ExternalSyntheticLambda1();
                    physicsAnimator$$ExternalSyntheticLambda1.f$0 = flingConfig;
                    physicsAnimator$$ExternalSyntheticLambda1.f$1 = physicsAnimator;
                    physicsAnimator$$ExternalSyntheticLambda1.f$2 = floatPropertyCompat;
                    physicsAnimator$$ExternalSyntheticLambda1.f$3 = obj;
                    physicsAnimator$$ExternalSyntheticLambda1.f$4 = value;
                    VarHandle.storeStoreFence();
                    arrayList.add(physicsAnimator$$ExternalSyntheticLambda1);
                }
                if (springConfig != null) {
                    if (flingConfig == null) {
                        ArrayMap arrayMap = physicsAnimator.springAnimations;
                        Object obj2 = arrayMap.get(floatPropertyCompat);
                        Object obj3 = obj2;
                        if (obj2 == null) {
                            SpringAnimation springAnimation = new SpringAnimation(obj, floatPropertyCompat);
                            physicsAnimator.configureDynamicAnimation(springAnimation, floatPropertyCompat);
                            arrayMap.put(floatPropertyCompat, springAnimation);
                            obj3 = springAnimation;
                        }
                        SpringAnimation springAnimation2 = (SpringAnimation) obj3;
                        springConfig.applyToAnimation$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(springAnimation2);
                        arrayList.add(new PhysicsAnimator$startInternal$2(0, springAnimation2, SpringAnimation.class, "start", "start()V", 0));
                    } else {
                        float f = flingConfig.min;
                        float f2 = flingConfig.max;
                        ArrayList arrayList2 = physicsAnimator.endListeners;
                        PhysicsAnimator$startInternal$3 physicsAnimator$startInternal$3 = new PhysicsAnimator$startInternal$3();
                        physicsAnimator$startInternal$3.$animatedProperty = floatPropertyCompat;
                        physicsAnimator$startInternal$3.$flingMin = f;
                        physicsAnimator$startInternal$3.$flingMax = f2;
                        physicsAnimator$startInternal$3.$springConfig = springConfig;
                        physicsAnimator$startInternal$3.this$0 = physicsAnimator;
                        VarHandle.storeStoreFence();
                        arrayList2.add(0, physicsAnimator$startInternal$3);
                    }
                }
            }
            ArrayList arrayList3 = physicsAnimator.internalListeners;
            Set setKeySet3 = physicsAnimator.springConfigs.keySet();
            Set setKeySet4 = physicsAnimator.flingConfigs.keySet();
            Set mutableSet2 = CollectionsKt.toMutableSet(setKeySet3);
            CollectionsKt__MutableCollectionsKt.addAll(setKeySet4, mutableSet2);
            ArrayList arrayList4 = new ArrayList(physicsAnimator.updateListeners);
            ArrayList arrayList5 = new ArrayList(physicsAnimator.endListeners);
            ArrayList arrayList6 = new ArrayList(physicsAnimator.endActions);
            ArrayList arrayList7 = new ArrayList(physicsAnimator.endOrCancelActions);
            PhysicsAnimator.InternalListener internalListener = new PhysicsAnimator.InternalListener();
            internalListener.this$0 = physicsAnimator;
            internalListener.target = obj;
            internalListener.properties = mutableSet2;
            internalListener.updateListeners = arrayList4;
            internalListener.endListeners = arrayList5;
            internalListener.endActions = arrayList6;
            internalListener.endOrCancelActions = arrayList7;
            internalListener.numPropertiesAnimating = mutableSet2.size();
            internalListener.undispatchedUpdates = new ArrayMap();
            VarHandle.storeStoreFence();
            arrayList3.add(internalListener);
            int size = arrayList.size();
            while (i < size) {
                Object obj4 = arrayList.get(i);
                i++;
                ((Function0) obj4).invoke();
            }
            physicsAnimator.springConfigs.clear();
            physicsAnimator.flingConfigs.clear();
            physicsAnimator.updateListeners.clear();
            physicsAnimator.endListeners.clear();
            physicsAnimator.endActions.clear();
            physicsAnimator.endOrCancelActions.clear();
        }
        return Unit.INSTANCE;
    }
}
