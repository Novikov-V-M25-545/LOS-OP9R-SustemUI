package com.android.systemui.statusbar.notification;

import android.util.Property;
import android.view.View;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import com.android.internal.dynamicanimation.animation.SpringForce;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.android.systemui.statusbar.notification.stack.StackStateAnimator$1$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.stack.ViewState$$ExternalSyntheticLambda0;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PhysicsPropertyAnimator {
    public static final Companion Companion = null;
    public static final PhysicsProperty Y_TRANSLATION = new PhysicsProperty(R.id.translation_y_animator_tag, View.TRANSLATION_Y);
    public static final String TAG = "PhysicsPropertyAnimator";

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static void setProperty(View view, PhysicsProperty physicsProperty, float f, AnimationProperties animationProperties, boolean z, DynamicAnimation.OnAnimationEndListener onAnimationEndListener, Float f2) {
            Consumer animationStartListener;
            if (!z) {
                physicsProperty.setFinalValue(view, f);
                return;
            }
            Property property = physicsProperty.property;
            PropertyData propertyDataObtainPropertyData = PhysicsPropertyAnimatorKt.obtainPropertyData(view, physicsProperty);
            float f3 = propertyDataObtainPropertyData.finalValue;
            if (f3 == f) {
                return;
            }
            propertyDataObtainPropertyData.finalValue = f;
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            SpringAnimation springAnimation = propertyDataObtainPropertyData.animator;
            ref$ObjectRef.element = springAnimation;
            if (springAnimation == null) {
                SpringAnimation springAnimation2 = new SpringAnimation(view, physicsProperty.offsetProperty);
                ref$ObjectRef.element = springAnimation2;
                propertyDataObtainPropertyData.animator = springAnimation2;
                DynamicAnimation.OnAnimationEndListener animationEndListener = animationProperties != null ? animationProperties.getAnimationEndListener(physicsProperty.property) : null;
                if (animationEndListener != null) {
                    ((SpringAnimation) ref$ObjectRef.element).addEndListener(animationEndListener);
                }
                if (animationProperties != null && (animationStartListener = animationProperties.getAnimationStartListener()) != null) {
                    ((StackStateAnimator$1$$ExternalSyntheticLambda0) animationStartListener).accept(ref$ObjectRef.element);
                }
                SpringAnimation springAnimation3 = (SpringAnimation) ref$ObjectRef.element;
                PhysicsPropertyAnimatorKt$startAnimation$1 physicsPropertyAnimatorKt$startAnimation$1 = new PhysicsPropertyAnimatorKt$startAnimation$1();
                physicsPropertyAnimatorKt$startAnimation$1.$propertyData = propertyDataObtainPropertyData;
                VarHandle.storeStoreFence();
                springAnimation3.addEndListener(physicsPropertyAnimatorKt$startAnimation$1);
            }
            if (propertyDataObtainPropertyData.doubleOvershootAvoidingListener == null) {
                PhysicsPropertyAnimatorKt$startAnimation$2 physicsPropertyAnimatorKt$startAnimation$2 = new PhysicsPropertyAnimatorKt$startAnimation$2();
                physicsPropertyAnimatorKt$startAnimation$2.$propertyData = propertyDataObtainPropertyData;
                physicsPropertyAnimatorKt$startAnimation$2.$animator = ref$ObjectRef;
                VarHandle.storeStoreFence();
                propertyDataObtainPropertyData.doubleOvershootAvoidingListener = physicsPropertyAnimatorKt$startAnimation$2;
                ((SpringAnimation) ref$ObjectRef.element).addUpdateListener(physicsPropertyAnimatorKt$startAnimation$2);
            }
            float f4 = (f3 - f) + propertyDataObtainPropertyData.offset;
            Companion companion = PhysicsPropertyAnimator.Companion;
            SpringForce finalPosition = new SpringForce().setStiffness(380.0f).setDampingRatio(0.68f).setFinalPosition(0.0f);
            if (f2 != null) {
                if (f2.floatValue() <= 0.0f) {
                    f2 = null;
                }
                if (f2 != null) {
                    float fFloatValue = f2.floatValue();
                    finalPosition.getClass();
                    PhysicsPropertyAnimatorKt.limitOvershoot(finalPosition, f4, fFloatValue);
                }
            }
            ((SpringAnimation) ref$ObjectRef.element).setSpring(finalPosition);
            if (onAnimationEndListener != null) {
                ((SpringAnimation) ref$ObjectRef.element).addEndListener(onAnimationEndListener);
            }
            propertyDataObtainPropertyData.offset = f4;
            propertyDataObtainPropertyData.startOffset = f4;
            property.set(view, Float.valueOf(f + f4));
            view.removeCallbacks(propertyDataObtainPropertyData.delayRunnable);
            ((SpringAnimation) ref$ObjectRef.element).setStartValue(f4);
            PhysicsPropertyAnimatorKt$startAnimation$startRunnable$1 physicsPropertyAnimatorKt$startAnimation$startRunnable$1 = new PhysicsPropertyAnimatorKt$startAnimation$startRunnable$1();
            physicsPropertyAnimatorKt$startAnimation$startRunnable$1.$animator = ref$ObjectRef;
            physicsPropertyAnimatorKt$startAnimation$startRunnable$1.$propertyData = propertyDataObtainPropertyData;
            VarHandle.storeStoreFence();
            PhysicsPropertyAnimatorKt$$ExternalSyntheticLambda0 physicsPropertyAnimatorKt$$ExternalSyntheticLambda0 = new PhysicsPropertyAnimatorKt$$ExternalSyntheticLambda0();
            physicsPropertyAnimatorKt$$ExternalSyntheticLambda0.f$0 = animationProperties;
            physicsPropertyAnimatorKt$$ExternalSyntheticLambda0.f$1 = physicsProperty;
            physicsPropertyAnimatorKt$$ExternalSyntheticLambda0.f$2 = propertyDataObtainPropertyData;
            physicsPropertyAnimatorKt$$ExternalSyntheticLambda0.f$3 = onAnimationEndListener;
            physicsPropertyAnimatorKt$$ExternalSyntheticLambda0.f$4 = property;
            physicsPropertyAnimatorKt$$ExternalSyntheticLambda0.f$5 = view;
            VarHandle.storeStoreFence();
            propertyDataObtainPropertyData.endedBeforeStartingCleanupHandler = physicsPropertyAnimatorKt$$ExternalSyntheticLambda0;
            if (animationProperties == null || animationProperties.delay <= 0 || ((SpringAnimation) ref$ObjectRef.element).isRunning()) {
                physicsPropertyAnimatorKt$startAnimation$startRunnable$1.run();
            } else {
                propertyDataObtainPropertyData.delayRunnable = physicsPropertyAnimatorKt$startAnimation$startRunnable$1;
                view.postDelayed(physicsPropertyAnimatorKt$startAnimation$startRunnable$1, animationProperties.delay);
            }
        }

        public static /* synthetic */ void setProperty$default(View view, PhysicsProperty physicsProperty, float f, AnimationProperties animationProperties, boolean z, ViewState$$ExternalSyntheticLambda0 viewState$$ExternalSyntheticLambda0, int i) {
            if ((i & 8) != 0) {
                animationProperties = null;
            }
            if ((i & 16) != 0) {
                z = false;
            }
            if ((i & 32) != 0) {
                viewState$$ExternalSyntheticLambda0 = null;
            }
            setProperty(view, physicsProperty, f, animationProperties, z, viewState$$ExternalSyntheticLambda0, null);
        }
    }
}
