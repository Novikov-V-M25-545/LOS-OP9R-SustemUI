package com.android.wm.shell.shared.animation;

import android.util.ArrayMap;
import android.util.Log;
import androidx.appcompat.widget.AppCompatTextHelper$$ExternalSyntheticOutline0;
import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FlingAnimation;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PhysicsAnimator {
    public static final Companion Companion = null;
    public static final PhysicsAnimator$$ExternalSyntheticLambda0 onAnimatorCreated = null;
    public Function1 cancelAction;
    public SpringConfig defaultSpring;
    public ArrayList endActions;
    public ArrayList endListeners;
    public ArrayList endOrCancelActions;
    public ArrayMap flingAnimations;
    public ArrayMap flingConfigs;
    public ArrayList internalListeners;
    public ArrayMap springAnimations;
    public ArrayMap springConfigs;
    public Function0 startAction;
    public ArrayList updateListeners;
    public WeakReference weakTarget;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnimationUpdate {
        public float value;
        public float velocity;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AnimationUpdate)) {
                return false;
            }
            AnimationUpdate animationUpdate = (AnimationUpdate) obj;
            return Float.compare(this.value, animationUpdate.value) == 0 && Float.compare(this.velocity, animationUpdate.velocity) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.velocity) + (Float.hashCode(this.value) * 31);
        }

        public final String toString() {
            return AppCompatTextHelper$$ExternalSyntheticOutline0.m("AnimationUpdate(value=", this.value, ", velocity=", this.velocity, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static PhysicsAnimator getInstance(Object obj) {
            WeakHashMap weakHashMap = PhysicsAnimatorKt.animators;
            if (!weakHashMap.containsKey(obj)) {
                PhysicsAnimator physicsAnimator = new PhysicsAnimator();
                physicsAnimator.weakTarget = new WeakReference(obj);
                physicsAnimator.springAnimations = new ArrayMap();
                physicsAnimator.flingAnimations = new ArrayMap();
                physicsAnimator.springConfigs = new ArrayMap();
                physicsAnimator.flingConfigs = new ArrayMap();
                physicsAnimator.updateListeners = new ArrayList();
                physicsAnimator.endListeners = new ArrayList();
                physicsAnimator.endActions = new ArrayList();
                physicsAnimator.endOrCancelActions = new ArrayList();
                physicsAnimator.defaultSpring = PhysicsAnimatorKt.globalDefaultSpring;
                physicsAnimator.internalListeners = new ArrayList();
                physicsAnimator.startAction = new PhysicsAnimator$startAction$1(0, physicsAnimator, PhysicsAnimator.class, "startInternal", "startInternal$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared()V", 0);
                physicsAnimator.cancelAction = new PhysicsAnimator$cancelAction$1(1, physicsAnimator, PhysicsAnimator.class, "cancelInternal", "cancelInternal$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(Ljava/util/Set;)V", 0);
                VarHandle.storeStoreFence();
                weakHashMap.put(obj, physicsAnimator);
            }
            return (PhysicsAnimator) weakHashMap.get(obj);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface EndListener {
        void onAnimationEnd(Object obj, FloatPropertyCompat floatPropertyCompat, boolean z, boolean z2, float f, float f2);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InternalListener {
        public List endActions;
        public List endListeners;
        public List endOrCancelActions;
        public int numPropertiesAnimating;
        public Set properties;
        public Object target;
        public /* synthetic */ PhysicsAnimator this$0;
        public ArrayMap undispatchedUpdates;
        public List updateListeners;

        public final void maybeDispatchUpdates() {
            if (this.undispatchedUpdates.size() < this.numPropertiesAnimating || this.undispatchedUpdates.size() <= 0) {
                return;
            }
            for (UpdateListener updateListener : this.updateListeners) {
                Object obj = this.target;
                new ArrayMap(this.undispatchedUpdates);
                updateListener.onAnimationUpdateForProperty(obj);
            }
            this.undispatchedUpdates.clear();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface UpdateListener {
        void onAnimationUpdateForProperty(Object obj);
    }

    /* JADX INFO: renamed from: com.android.wm.shell.shared.animation.PhysicsAnimator$configureDynamicAnimation$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DynamicAnimation.OnAnimationUpdateListener {
        public /* synthetic */ FloatPropertyCompat $property;
        public /* synthetic */ PhysicsAnimator this$0;

        @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener
        public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
            PhysicsAnimator physicsAnimator = this.this$0;
            int size = physicsAnimator.internalListeners.size();
            for (int i = 0; i < size; i++) {
                InternalListener internalListener = (InternalListener) physicsAnimator.internalListeners.get(i);
                FloatPropertyCompat floatPropertyCompat = this.$property;
                if (internalListener.properties.contains(floatPropertyCompat)) {
                    ArrayMap arrayMap = internalListener.undispatchedUpdates;
                    AnimationUpdate animationUpdate = new AnimationUpdate();
                    animationUpdate.value = f;
                    animationUpdate.velocity = f2;
                    VarHandle.storeStoreFence();
                    arrayMap.put(floatPropertyCompat, animationUpdate);
                    internalListener.maybeDispatchUpdates();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.shared.animation.PhysicsAnimator$configureDynamicAnimation$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements DynamicAnimation.OnAnimationEndListener {
        public /* synthetic */ DynamicAnimation $anim;
        public /* synthetic */ FloatPropertyCompat $property;
        public /* synthetic */ PhysicsAnimator this$0;

        @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
        public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
            PhysicsAnimator physicsAnimator = this.this$0;
            ArrayList arrayList = physicsAnimator.internalListeners;
            FloatPropertyCompat floatPropertyCompat = this.$property;
            DynamicAnimation dynamicAnimation2 = this.$anim;
            PhysicsAnimator$configureDynamicAnimation$2$$ExternalSyntheticLambda0 physicsAnimator$configureDynamicAnimation$2$$ExternalSyntheticLambda0 = new PhysicsAnimator$configureDynamicAnimation$2$$ExternalSyntheticLambda0();
            physicsAnimator$configureDynamicAnimation$2$$ExternalSyntheticLambda0.f$0 = floatPropertyCompat;
            physicsAnimator$configureDynamicAnimation$2$$ExternalSyntheticLambda0.f$1 = z;
            physicsAnimator$configureDynamicAnimation$2$$ExternalSyntheticLambda0.f$2 = f;
            physicsAnimator$configureDynamicAnimation$2$$ExternalSyntheticLambda0.f$3 = f2;
            physicsAnimator$configureDynamicAnimation$2$$ExternalSyntheticLambda0.f$4 = dynamicAnimation2;
            VarHandle.storeStoreFence();
            CollectionsKt__MutableCollectionsKt.removeAll(arrayList, physicsAnimator$configureDynamicAnimation$2$$ExternalSyntheticLambda0);
            if (Intrinsics.areEqual(physicsAnimator.springAnimations.get(floatPropertyCompat), dynamicAnimation2)) {
                physicsAnimator.springAnimations.remove(floatPropertyCompat);
            }
            if (Intrinsics.areEqual(physicsAnimator.flingAnimations.get(floatPropertyCompat), dynamicAnimation2)) {
                physicsAnimator.flingAnimations.remove(floatPropertyCompat);
            }
        }
    }

    public final boolean arePropertiesAnimating(Set set) {
        Set set2 = set;
        if ((set2 instanceof Collection) && set2.isEmpty()) {
            return false;
        }
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            if (isPropertyAnimating((FloatPropertyCompat) it.next())) {
                return true;
            }
        }
        return false;
    }

    public final void cancel() {
        Function1 function1 = this.cancelAction;
        if (this.flingAnimations.size() > 0) {
            ((PhysicsAnimator$cancelAction$1) function1).invoke(this.flingAnimations.keySet());
        }
        if (this.springAnimations.size() > 0) {
            ((PhysicsAnimator$cancelAction$1) function1).invoke(this.springAnimations.keySet());
        }
    }

    public final void configureDynamicAnimation(DynamicAnimation dynamicAnimation, FloatPropertyCompat floatPropertyCompat) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$property = floatPropertyCompat;
        VarHandle.storeStoreFence();
        dynamicAnimation.addUpdateListener(anonymousClass1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.$property = floatPropertyCompat;
        anonymousClass2.$anim = dynamicAnimation;
        VarHandle.storeStoreFence();
        dynamicAnimation.addEndListener(anonymousClass2);
    }

    public final void flingThenSpring(FloatPropertyCompat floatPropertyCompat, float f, FlingConfig flingConfig, SpringConfig springConfig, boolean z) {
        float fMin = f;
        Object obj = this.weakTarget.get();
        if (obj == null) {
            Log.w("PhysicsAnimator", "Trying to animate a GC-ed target.");
            return;
        }
        float f2 = flingConfig.friction;
        float f3 = flingConfig.min;
        float f4 = flingConfig.max;
        FlingConfig flingConfig2 = new FlingConfig(f2, f3, f4, flingConfig.startVelocity);
        SpringConfig springConfig2 = new SpringConfig(springConfig.stiffness, springConfig.dampingRatio, springConfig.startVelocity, springConfig.finalPosition);
        if (fMin >= 0.0f) {
            f3 = f4;
        }
        if (!z || f3 >= Float.MAX_VALUE || f3 <= -3.4028235E38f) {
            flingConfig2.startVelocity = fMin;
        } else {
            float f5 = f2 * 4.2f;
            float value = (fMin / f5) + floatPropertyCompat.getValue(obj);
            float f6 = flingConfig.min;
            float f7 = flingConfig.max;
            float f8 = (f6 + f7) / 2;
            if ((fMin < 0.0f && value > f8) || (fMin > 0.0f && value < f8)) {
                if (value >= f8) {
                    f6 = f7;
                }
                if (f6 < Float.MAX_VALUE && f6 > -3.4028235E38f) {
                    spring(floatPropertyCompat, f6, fMin, springConfig);
                    return;
                }
            }
            float value2 = f3 - floatPropertyCompat.getValue(obj);
            float f9 = f5 * value2;
            if (value2 > 0.0f && fMin >= 0.0f) {
                fMin = Math.max(f9, fMin);
            } else if (value2 < 0.0f && fMin <= 0.0f) {
                fMin = Math.min(f9, fMin);
            }
            flingConfig2.startVelocity = fMin;
            springConfig2.finalPosition = f3;
        }
        this.flingConfigs.put(floatPropertyCompat, flingConfig2);
        this.springConfigs.put(floatPropertyCompat, springConfig2);
    }

    public final boolean isPropertyAnimating(FloatPropertyCompat floatPropertyCompat) {
        SpringAnimation springAnimation = (SpringAnimation) this.springAnimations.get(floatPropertyCompat);
        if (springAnimation != null ? springAnimation.mRunning : false) {
            return true;
        }
        FlingAnimation flingAnimation = (FlingAnimation) this.flingAnimations.get(floatPropertyCompat);
        return flingAnimation != null ? flingAnimation.mRunning : false;
    }

    public final boolean isRunning() {
        Set setKeySet = this.springAnimations.keySet();
        Set setKeySet2 = this.flingAnimations.keySet();
        Set mutableSet = CollectionsKt.toMutableSet(setKeySet);
        CollectionsKt__MutableCollectionsKt.addAll(setKeySet2, mutableSet);
        return arePropertiesAnimating(mutableSet);
    }

    public final void spring(DynamicAnimation.ViewProperty viewProperty, float f) {
        spring(viewProperty, f, 0.0f, this.defaultSpring);
    }

    public final void start() {
        ((PhysicsAnimator$startAction$1) this.startAction).invoke();
    }

    public final void withEndActions(Function0... function0Arr) {
        this.endActions.addAll(ArraysKt.filterNotNull(function0Arr));
    }

    public final void withEndOrCancelActions(Runnable... runnableArr) {
        ArrayList arrayList = this.endOrCancelActions;
        List listFilterNotNull = ArraysKt.filterNotNull(runnableArr);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
        Iterator it = listFilterNotNull.iterator();
        while (it.hasNext()) {
            arrayList2.add(new PhysicsAnimator$withEndOrCancelActions$1$1(0, (Runnable) it.next(), Runnable.class, "run", "run()V", 0));
        }
        arrayList.addAll(arrayList2);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SpringConfig {
        public final float dampingRatio;
        public float finalPosition;
        public float startVelocity;
        public final float stiffness;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public SpringConfig(float f, float f2) {
            this(f, f2, 0.0f, -3.4028235E38f);
            WeakHashMap weakHashMap = PhysicsAnimatorKt.animators;
        }

        public final void applyToAnimation$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(SpringAnimation springAnimation) {
            SpringForce springForce = springAnimation.mSpring;
            if (springForce == null) {
                springForce = new SpringForce();
            }
            springForce.setStiffness(this.stiffness);
            springForce.setDampingRatio(this.dampingRatio);
            springForce.mFinalPosition = this.finalPosition;
            springAnimation.mSpring = springForce;
            float f = this.startVelocity;
            if (f == 0.0f) {
                return;
            }
            springAnimation.mVelocity = f;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SpringConfig)) {
                return false;
            }
            SpringConfig springConfig = (SpringConfig) obj;
            return Float.compare(this.stiffness, springConfig.stiffness) == 0 && Float.compare(this.dampingRatio, springConfig.dampingRatio) == 0 && Float.compare(this.startVelocity, springConfig.startVelocity) == 0 && Float.compare(this.finalPosition, springConfig.finalPosition) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.finalPosition) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Float.hashCode(this.stiffness) * 31, this.dampingRatio, 31), this.startVelocity, 31);
        }

        public final String toString() {
            float f = this.startVelocity;
            float f2 = this.finalPosition;
            StringBuilder sbM = CubicBezierEasing$$ExternalSyntheticOutline0.m("SpringConfig(stiffness=", this.stiffness, ", dampingRatio=", this.dampingRatio, ", startVelocity=");
            sbM.append(f);
            sbM.append(", finalPosition=");
            sbM.append(f2);
            sbM.append(")");
            return sbM.toString();
        }

        public SpringConfig(float f, float f2, float f3, float f4) {
            this.stiffness = f;
            this.dampingRatio = f2;
            this.startVelocity = f3;
            this.finalPosition = f4;
        }
    }

    public final void withEndActions(Runnable... runnableArr) {
        ArrayList arrayList = this.endActions;
        List listFilterNotNull = ArraysKt.filterNotNull(runnableArr);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
        Iterator it = listFilterNotNull.iterator();
        while (it.hasNext()) {
            arrayList2.add(new PhysicsAnimator$withEndActions$1$1(0, (Runnable) it.next(), Runnable.class, "run", "run()V", 0));
        }
        arrayList.addAll(arrayList2);
    }

    public final void spring(FloatPropertyCompat floatPropertyCompat, float f, float f2, SpringConfig springConfig) {
        float f3 = springConfig.stiffness;
        float f4 = springConfig.dampingRatio;
        WeakHashMap weakHashMap = PhysicsAnimatorKt.animators;
        this.springConfigs.put(floatPropertyCompat, new SpringConfig(f3, f4, f2, f));
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FlingConfig {
        public final float friction;
        public float max;
        public float min;
        public float startVelocity;

        public FlingConfig(float f, float f2, float f3, float f4) {
            this.friction = f;
            this.min = f2;
            this.max = f3;
            this.startVelocity = f4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FlingConfig)) {
                return false;
            }
            FlingConfig flingConfig = (FlingConfig) obj;
            return Float.compare(this.friction, flingConfig.friction) == 0 && Float.compare(this.min, flingConfig.min) == 0 && Float.compare(this.max, flingConfig.max) == 0 && Float.compare(this.startVelocity, flingConfig.startVelocity) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.startVelocity) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Float.hashCode(this.friction) * 31, this.min, 31), this.max, 31);
        }

        public final String toString() {
            float f = this.min;
            float f2 = this.max;
            float f3 = this.startVelocity;
            StringBuilder sbM = CubicBezierEasing$$ExternalSyntheticOutline0.m("FlingConfig(friction=", this.friction, ", min=", f, ", max=");
            sbM.append(f2);
            sbM.append(", startVelocity=");
            sbM.append(f3);
            sbM.append(")");
            return sbM.toString();
        }

        public FlingConfig(float f, float f2, float f3) {
            this(f, f2, f3, 0.0f);
        }
    }

    public final void cancel(FloatPropertyCompat... floatPropertyCompatArr) {
        ((PhysicsAnimator$cancelAction$1) this.cancelAction).invoke(ArraysKt.toSet(floatPropertyCompatArr));
    }
}
