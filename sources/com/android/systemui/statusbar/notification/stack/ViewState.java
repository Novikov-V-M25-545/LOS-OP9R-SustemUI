package com.android.systemui.statusbar.notification.stack;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Property;
import android.view.View;
import android.view.animation.Interpolator;
import com.android.app.animation.Interpolators;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import com.android.systemui.Dumpable;
import com.android.systemui.statusbar.notification.AnimatableProperty;
import com.android.systemui.statusbar.notification.PhysicsPropertyAnimator;
import com.android.systemui.statusbar.notification.PhysicsPropertyAnimatorKt$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.PropertyAnimator;
import com.android.systemui.statusbar.notification.PropertyData;
import com.android.systemui.statusbar.notification.headsup.HeadsUpUtil;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class ViewState implements Dumpable {
    public static final AnonymousClass1 NO_NEW_ANIMATIONS;
    public static final AnonymousClass2 SCALE_X_PROPERTY;
    public static final AnonymousClass2 SCALE_Y_PROPERTY;
    public static final int TAG_ANIMATOR_ALPHA;
    public static final int TAG_ANIMATOR_TRANSLATION_X;
    public static final int TAG_ANIMATOR_TRANSLATION_Z;
    public static final int TAG_END_ALPHA;
    public static final int TAG_END_TRANSLATION_X;
    public static final int TAG_END_TRANSLATION_Y;
    public static final int TAG_END_TRANSLATION_Z;
    public static final int TAG_START_ALPHA;
    public static final int TAG_START_TRANSLATION_X;
    public static final int TAG_START_TRANSLATION_Y;
    public static final int TAG_START_TRANSLATION_Z;
    public boolean gone;
    public boolean hidden;
    public float mAlpha;
    public float mScaleX = 1.0f;
    public float mScaleY = 1.0f;
    public boolean mUsePhysicsForMovement;
    public float mXTranslation;
    public float mYTranslation;
    public float mZTranslation;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ViewState$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends AnimationProperties {
        public AnimationFilter mAnimationFilter;

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public final AnimationFilter getAnimationFilter() {
            return this.mAnimationFilter;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ViewState$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ View val$child;

        public /* synthetic */ AnonymousClass5(View view, int i) {
            this.$r8$classId = i;
            this.val$child = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    this.val$child.setTag(ViewState.TAG_ANIMATOR_TRANSLATION_Z, null);
                    this.val$child.setTag(ViewState.TAG_START_TRANSLATION_Z, null);
                    this.val$child.setTag(ViewState.TAG_END_TRANSLATION_Z, null);
                    break;
                default:
                    this.val$child.setTag(ViewState.TAG_ANIMATOR_TRANSLATION_X, null);
                    this.val$child.setTag(ViewState.TAG_START_TRANSLATION_X, null);
                    this.val$child.setTag(ViewState.TAG_END_TRANSLATION_X, null);
                    break;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [com.android.systemui.statusbar.notification.stack.ViewState$2] */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.android.systemui.statusbar.notification.stack.ViewState$2] */
    static {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.mAnimationFilter = new AnimationFilter();
        NO_NEW_ANIMATIONS = anonymousClass1;
        TAG_ANIMATOR_TRANSLATION_X = R.id.translation_x_animator_tag;
        TAG_ANIMATOR_TRANSLATION_Z = R.id.translation_z_animator_tag;
        TAG_ANIMATOR_ALPHA = R.id.alpha_animator_tag;
        TAG_END_TRANSLATION_X = R.id.translation_x_animator_end_value_tag;
        TAG_END_TRANSLATION_Y = R.id.translation_y_animator_end_value_tag;
        TAG_END_TRANSLATION_Z = R.id.translation_z_animator_end_value_tag;
        TAG_END_ALPHA = R.id.alpha_animator_end_value_tag;
        TAG_START_TRANSLATION_X = R.id.translation_x_animator_start_value_tag;
        TAG_START_TRANSLATION_Y = R.id.translation_y_animator_start_value_tag;
        TAG_START_TRANSLATION_Z = R.id.translation_z_animator_start_value_tag;
        TAG_START_ALPHA = R.id.alpha_animator_start_value_tag;
        final int i = 0;
        SCALE_X_PROPERTY = new AnimatableProperty() { // from class: com.android.systemui.statusbar.notification.stack.ViewState.2
            @Override // com.android.systemui.statusbar.notification.AnimatableProperty
            public final int getAnimationEndTag() {
                switch (i) {
                    case 0:
                        return R.id.scale_x_animator_end_value_tag;
                    default:
                        return R.id.scale_y_animator_end_value_tag;
                }
            }

            @Override // com.android.systemui.statusbar.notification.AnimatableProperty
            public final int getAnimationStartTag() {
                switch (i) {
                    case 0:
                        return R.id.scale_x_animator_start_value_tag;
                    default:
                        return R.id.scale_y_animator_start_value_tag;
                }
            }

            @Override // com.android.systemui.statusbar.notification.AnimatableProperty
            public final int getAnimatorTag() {
                switch (i) {
                    case 0:
                        return R.id.scale_x_animator_tag;
                    default:
                        return R.id.scale_y_animator_tag;
                }
            }

            @Override // com.android.systemui.statusbar.notification.AnimatableProperty
            public final Property getProperty() {
                switch (i) {
                    case 0:
                        return View.SCALE_X;
                    default:
                        return View.SCALE_Y;
                }
            }
        };
        final int i2 = 1;
        SCALE_Y_PROPERTY = new AnimatableProperty() { // from class: com.android.systemui.statusbar.notification.stack.ViewState.2
            @Override // com.android.systemui.statusbar.notification.AnimatableProperty
            public final int getAnimationEndTag() {
                switch (i2) {
                    case 0:
                        return R.id.scale_x_animator_end_value_tag;
                    default:
                        return R.id.scale_y_animator_end_value_tag;
                }
            }

            @Override // com.android.systemui.statusbar.notification.AnimatableProperty
            public final int getAnimationStartTag() {
                switch (i2) {
                    case 0:
                        return R.id.scale_x_animator_start_value_tag;
                    default:
                        return R.id.scale_y_animator_start_value_tag;
                }
            }

            @Override // com.android.systemui.statusbar.notification.AnimatableProperty
            public final int getAnimatorTag() {
                switch (i2) {
                    case 0:
                        return R.id.scale_x_animator_tag;
                    default:
                        return R.id.scale_y_animator_tag;
                }
            }

            @Override // com.android.systemui.statusbar.notification.AnimatableProperty
            public final Property getProperty() {
                switch (i2) {
                    case 0:
                        return View.SCALE_X;
                    default:
                        return View.SCALE_Y;
                }
            }
        };
    }

    public ViewState(boolean z) {
        this.mUsePhysicsForMovement = z;
    }

    public static void abortAnimation(View view, int i) {
        PhysicsPropertyAnimatorKt$$ExternalSyntheticLambda0 physicsPropertyAnimatorKt$$ExternalSyntheticLambda0;
        Object tag = view.getTag(i);
        if (tag != null) {
            if (tag instanceof Animator) {
                ((Animator) tag).cancel();
                return;
            }
            if (tag instanceof PropertyData) {
                PropertyData propertyData = (PropertyData) tag;
                view.removeCallbacks(propertyData.delayRunnable);
                SpringAnimation springAnimation = propertyData.animator;
                if (springAnimation != null) {
                    boolean zIsRunning = springAnimation.isRunning();
                    springAnimation.cancel();
                    if (zIsRunning || (physicsPropertyAnimatorKt$$ExternalSyntheticLambda0 = propertyData.endedBeforeStartingCleanupHandler) == null) {
                        return;
                    }
                    physicsPropertyAnimatorKt$$ExternalSyntheticLambda0.invoke(Boolean.TRUE);
                }
            }
        }
    }

    public static long cancelAnimatorAndGetNewDuration(long j, ValueAnimator valueAnimator) {
        if (valueAnimator == null) {
            return j;
        }
        long jMax = Math.max(valueAnimator.getDuration() - valueAnimator.getCurrentPlayTime(), j);
        valueAnimator.cancel();
        return jMax;
    }

    public static boolean isAnimating(View view) {
        if (isAnimating(view, TAG_ANIMATOR_TRANSLATION_X)) {
            return true;
        }
        PhysicsPropertyAnimator.Companion companion = PhysicsPropertyAnimator.Companion;
        return isAnimating(view, R.id.translation_y_animator_tag) || isAnimating(view, TAG_ANIMATOR_TRANSLATION_Z) || isAnimating(view, TAG_ANIMATOR_ALPHA) || isAnimating(view, SCALE_X_PROPERTY) || isAnimating(view, SCALE_Y_PROPERTY);
    }

    public static boolean isValidFloat(String str, float f) {
        if (!Float.isNaN(f)) {
            return true;
        }
        Log.wtf("StackViewState", "Cannot set property " + str + " to NaN");
        return false;
    }

    public static void skipAnimationToEnd(View view, int i) {
        PhysicsPropertyAnimatorKt$$ExternalSyntheticLambda0 physicsPropertyAnimatorKt$$ExternalSyntheticLambda0;
        Object tag = view.getTag(i);
        if (tag != null) {
            if (tag instanceof Animator) {
                ((Animator) tag).end();
                return;
            }
            if (tag instanceof PropertyData) {
                PropertyData propertyData = (PropertyData) tag;
                view.removeCallbacks(propertyData.delayRunnable);
                SpringAnimation springAnimation = propertyData.animator;
                if (springAnimation != null) {
                    boolean zIsRunning = springAnimation.isRunning();
                    springAnimation.skipToEnd();
                    if (zIsRunning || (physicsPropertyAnimatorKt$$ExternalSyntheticLambda0 = propertyData.endedBeforeStartingCleanupHandler) == null) {
                        return;
                    }
                    physicsPropertyAnimatorKt$$ExternalSyntheticLambda0.invoke(Boolean.FALSE);
                }
            }
        }
    }

    public static void startAnimator(Animator animator, AnimatorListenerAdapter animatorListenerAdapter) {
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationStart(animator);
        }
        animator.start();
    }

    public void animateTo(View view, AnimationProperties animationProperties) {
        boolean z = view.getVisibility() == 0;
        float f = this.mAlpha;
        if (!z && ((f != 0.0f || view.getAlpha() != 0.0f) && !this.gone && !this.hidden)) {
            view.setVisibility(0);
        }
        boolean z2 = this.mAlpha != view.getAlpha();
        if (view instanceof ExpandableView) {
            z2 &= !((ExpandableView) view).mWillBeGone;
        }
        if (view.getTranslationX() != this.mXTranslation) {
            startXTranslationAnimation(view, animationProperties);
        } else {
            abortAnimation(view, TAG_ANIMATOR_TRANSLATION_X);
        }
        if (view.getTranslationY() != this.mYTranslation) {
            startYTranslationAnimation(view, animationProperties);
        } else {
            PhysicsPropertyAnimator.Companion companion = PhysicsPropertyAnimator.Companion;
            abortAnimation(view, R.id.translation_y_animator_tag);
        }
        if (view.getTranslationZ() != this.mZTranslation) {
            startZTranslationAnimation(view, animationProperties);
        } else {
            abortAnimation(view, TAG_ANIMATOR_TRANSLATION_Z);
        }
        float scaleX = view.getScaleX();
        float f2 = this.mScaleX;
        AnonymousClass2 anonymousClass2 = SCALE_X_PROPERTY;
        if (scaleX != f2) {
            PropertyAnimator.startAnimation(view, anonymousClass2, f2, animationProperties);
        } else {
            anonymousClass2.getClass();
            abortAnimation(view, R.id.scale_x_animator_tag);
        }
        float scaleY = view.getScaleY();
        float f3 = this.mScaleY;
        AnonymousClass2 anonymousClass22 = SCALE_Y_PROPERTY;
        if (scaleY != f3) {
            PropertyAnimator.startAnimation(view, anonymousClass22, f3, animationProperties);
        } else {
            anonymousClass22.getClass();
            abortAnimation(view, R.id.scale_y_animator_tag);
        }
        if (z2) {
            startAlphaAnimation(view, animationProperties);
        } else {
            abortAnimation(view, TAG_ANIMATOR_ALPHA);
        }
    }

    public void applyToView(View view) {
        View view2;
        if (this.gone) {
            return;
        }
        boolean zIsAnimating = isAnimating(view, TAG_ANIMATOR_TRANSLATION_X);
        AnonymousClass1 anonymousClass1 = NO_NEW_ANIMATIONS;
        if (zIsAnimating) {
            startXTranslationAnimation(view, anonymousClass1);
        } else {
            float translationX = view.getTranslationX();
            float f = this.mXTranslation;
            if (translationX != f) {
                view.setTranslationX(f);
            }
        }
        if (this.mUsePhysicsForMovement) {
            view2 = view;
            PhysicsPropertyAnimator.Companion.setProperty$default(view2, PhysicsPropertyAnimator.Y_TRANSLATION, this.mYTranslation, null, false, null, 120);
        } else {
            view2 = view;
            PhysicsPropertyAnimator.Companion companion = PhysicsPropertyAnimator.Companion;
            if (isAnimating(view2, R.id.translation_y_animator_tag)) {
                startYTranslationAnimation(view2, anonymousClass1);
            } else {
                float translationY = view2.getTranslationY();
                float f2 = this.mYTranslation;
                if (translationY != f2) {
                    view2.setTranslationY(f2);
                }
            }
        }
        if (isAnimating(view2, TAG_ANIMATOR_TRANSLATION_Z)) {
            startZTranslationAnimation(view2, anonymousClass1);
        } else {
            float translationZ = view2.getTranslationZ();
            float f3 = this.mZTranslation;
            if (translationZ != f3) {
                view2.setTranslationZ(f3);
            }
        }
        AnonymousClass2 anonymousClass2 = SCALE_X_PROPERTY;
        if (isAnimating(view2, anonymousClass2)) {
            PropertyAnimator.startAnimation(view2, anonymousClass2, this.mScaleX, anonymousClass1);
        } else {
            float scaleX = view2.getScaleX();
            float f4 = this.mScaleX;
            if (scaleX != f4) {
                view2.setScaleX(f4);
            }
        }
        AnonymousClass2 anonymousClass22 = SCALE_Y_PROPERTY;
        if (isAnimating(view2, anonymousClass22)) {
            PropertyAnimator.startAnimation(view2, anonymousClass22, this.mScaleY, anonymousClass1);
        } else {
            float scaleY = view2.getScaleY();
            float f5 = this.mScaleY;
            if (scaleY != f5) {
                view2.setScaleY(f5);
            }
        }
        int visibility = view2.getVisibility();
        boolean z = this.mAlpha == 0.0f || (this.hidden && !(isAnimating(view2) && visibility == 0));
        if (isAnimating(view2, TAG_ANIMATOR_ALPHA)) {
            startAlphaAnimation(view2, anonymousClass1);
        } else {
            float alpha = view2.getAlpha();
            float f6 = this.mAlpha;
            if (alpha != f6) {
                boolean z2 = (z || ((f6 > 1.0f ? 1 : (f6 == 1.0f ? 0 : -1)) == 0)) ? false : true;
                if (view2 instanceof ExpandableNotificationRow) {
                    ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view2;
                    if (expandableNotificationRow.mIsFaded != z2) {
                        expandableNotificationRow.setNotificationFaded(z2);
                    }
                } else {
                    boolean z3 = z2 && view2.hasOverlappingRendering();
                    int layerType = view2.getLayerType();
                    int i = z3 ? 2 : 0;
                    if (layerType != i) {
                        view2.setLayerType(i, null);
                    }
                }
                view2.setAlpha(this.mAlpha);
            }
        }
        int i2 = z ? 4 : 0;
        if (i2 != visibility) {
            if ((view2 instanceof ExpandableView) && ((ExpandableView) view2).mWillBeGone) {
                return;
            }
            view2.setVisibility(i2);
        }
    }

    public void cancelAnimations(View view) {
        abortAnimation(view, TAG_ANIMATOR_TRANSLATION_X);
        PhysicsPropertyAnimator.Companion companion = PhysicsPropertyAnimator.Companion;
        abortAnimation(view, R.id.translation_y_animator_tag);
        abortAnimation(view, TAG_ANIMATOR_TRANSLATION_Z);
        abortAnimation(view, TAG_ANIMATOR_ALPHA);
    }

    public void copyFrom(ViewState viewState) {
        this.mAlpha = viewState.mAlpha;
        this.mXTranslation = viewState.mXTranslation;
        this.mYTranslation = viewState.mYTranslation;
        this.mZTranslation = viewState.mZTranslation;
        this.gone = viewState.gone;
        this.hidden = viewState.hidden;
        this.mScaleX = viewState.mScaleX;
        this.mScaleY = viewState.mScaleY;
        this.mUsePhysicsForMovement = viewState.mUsePhysicsForMovement;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sb = new StringBuilder();
        sb.append("ViewState { ");
        boolean z = true;
        for (Class<?> superclass = getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            for (Field field : superclass.getDeclaredFields()) {
                int modifiers = field.getModifiers();
                if (!Modifier.isStatic(modifiers) && !field.isSynthetic() && !Modifier.isTransient(modifiers)) {
                    if (!z) {
                        sb.append(", ");
                    }
                    try {
                        sb.append(field.getName());
                        sb.append(": ");
                        field.setAccessible(true);
                        sb.append(field.get(this));
                    } catch (IllegalAccessException unused) {
                    }
                    z = false;
                }
            }
        }
        sb.append(" }");
        printWriter.print(sb);
    }

    public void initFrom(View view) {
        this.mAlpha = view.getAlpha();
        this.mXTranslation = view.getTranslationX();
        this.mYTranslation = view.getTranslationY();
        this.mZTranslation = view.getTranslationZ();
        this.gone = view.getVisibility() == 8;
        this.hidden = view.getVisibility() == 4;
        this.mScaleX = view.getScaleX();
        this.mScaleY = view.getScaleY();
    }

    public void onYTranslationAnimationFinished(View view) {
        if (!this.hidden || this.gone) {
            return;
        }
        view.setVisibility(4);
    }

    public final void setAlpha(float f) {
        if (isValidFloat("alpha", f)) {
            this.mAlpha = f;
        }
    }

    public final void setXTranslation(float f) {
        if (isValidFloat("xTranslation", f)) {
            this.mXTranslation = f;
        }
    }

    public final void setYTranslation(float f) {
        if (isValidFloat("yTranslation", f)) {
            this.mYTranslation = f;
        }
    }

    public final void setZTranslation(float f) {
        if (isValidFloat("zTranslation", f)) {
            this.mZTranslation = f;
        }
    }

    public final void startAlphaAnimation(final View view, AnimationProperties animationProperties) {
        int i = TAG_START_ALPHA;
        Float f = (Float) view.getTag(i);
        int i2 = TAG_END_ALPHA;
        Float f2 = (Float) view.getTag(i2);
        final float f3 = this.mAlpha;
        if (f2 == null || f2.floatValue() != f3) {
            int i3 = TAG_ANIMATOR_ALPHA;
            ObjectAnimator objectAnimator = (ObjectAnimator) view.getTag(i3);
            if (!animationProperties.getAnimationFilter().animateAlpha) {
                if (objectAnimator != null) {
                    PropertyValuesHolder[] values = objectAnimator.getValues();
                    float fFloatValue = f.floatValue() + (f3 - f2.floatValue());
                    values[0].setFloatValues(fFloatValue, f3);
                    view.setTag(i, Float.valueOf(fFloatValue));
                    view.setTag(i2, Float.valueOf(f3));
                    objectAnimator.setCurrentPlayTime(objectAnimator.getCurrentPlayTime());
                    return;
                }
                view.setAlpha(f3);
                if (f3 == 0.0f) {
                    view.setVisibility(4);
                }
            }
            Property property = View.ALPHA;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, view.getAlpha(), f3);
            objectAnimatorOfFloat.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
            view.setLayerType(2, null);
            objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.notification.stack.ViewState.4
                public boolean mWasCancelled;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    this.mWasCancelled = true;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    view.setLayerType(0, null);
                    if (f3 == 0.0f && !this.mWasCancelled) {
                        view.setVisibility(4);
                    }
                    view.setTag(ViewState.TAG_ANIMATOR_ALPHA, null);
                    view.setTag(ViewState.TAG_START_ALPHA, null);
                    view.setTag(ViewState.TAG_END_ALPHA, null);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    this.mWasCancelled = false;
                }
            });
            objectAnimatorOfFloat.setDuration(cancelAnimatorAndGetNewDuration(animationProperties.duration, objectAnimator));
            if (animationProperties.delay > 0 && (objectAnimator == null || objectAnimator.getAnimatedFraction() == 0.0f)) {
                objectAnimatorOfFloat.setStartDelay(animationProperties.delay);
            }
            AnimatorListenerAdapter animationFinishListener = animationProperties.getAnimationFinishListener(property);
            if (animationFinishListener != null) {
                objectAnimatorOfFloat.addListener(animationFinishListener);
            }
            startAnimator(objectAnimatorOfFloat, animationFinishListener);
            view.setTag(i3, objectAnimatorOfFloat);
            view.setTag(i, Float.valueOf(view.getAlpha()));
            view.setTag(i2, Float.valueOf(f3));
        }
    }

    public final void startXTranslationAnimation(View view, AnimationProperties animationProperties) {
        int i = TAG_START_TRANSLATION_X;
        Float f = (Float) view.getTag(i);
        int i2 = TAG_END_TRANSLATION_X;
        Float f2 = (Float) view.getTag(i2);
        float f3 = this.mXTranslation;
        if (f2 == null || f2.floatValue() != f3) {
            int i3 = TAG_ANIMATOR_TRANSLATION_X;
            ObjectAnimator objectAnimator = (ObjectAnimator) view.getTag(i3);
            int i4 = 1;
            if (!animationProperties.getAnimationFilter().animateX) {
                if (objectAnimator == null) {
                    view.setTranslationX(f3);
                    return;
                }
                PropertyValuesHolder[] values = objectAnimator.getValues();
                float fFloatValue = f.floatValue() + (f3 - f2.floatValue());
                values[0].setFloatValues(fFloatValue, f3);
                view.setTag(i, Float.valueOf(fFloatValue));
                view.setTag(i2, Float.valueOf(f3));
                objectAnimator.setCurrentPlayTime(objectAnimator.getCurrentPlayTime());
                return;
            }
            Property property = View.TRANSLATION_X;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, view.getTranslationX(), f3);
            ArrayMap arrayMap = animationProperties.mInterpolatorMap;
            Interpolator interpolator = arrayMap != null ? (Interpolator) arrayMap.get(property) : null;
            if (interpolator == null) {
                interpolator = Interpolators.FAST_OUT_SLOW_IN;
            }
            objectAnimatorOfFloat.setInterpolator(interpolator);
            objectAnimatorOfFloat.setDuration(cancelAnimatorAndGetNewDuration(animationProperties.duration, objectAnimator));
            if (animationProperties.delay > 0 && (objectAnimator == null || objectAnimator.getAnimatedFraction() == 0.0f)) {
                objectAnimatorOfFloat.setStartDelay(animationProperties.delay);
            }
            AnimatorListenerAdapter animationFinishListener = animationProperties.getAnimationFinishListener(property);
            if (animationFinishListener != null) {
                objectAnimatorOfFloat.addListener(animationFinishListener);
            }
            objectAnimatorOfFloat.addListener(new AnonymousClass5(view, i4));
            startAnimator(objectAnimatorOfFloat, animationFinishListener);
            view.setTag(i3, objectAnimatorOfFloat);
            view.setTag(i, Float.valueOf(view.getTranslationX()));
            view.setTag(i2, Float.valueOf(f3));
        }
    }

    public final void startYTranslationAnimation(final View view, AnimationProperties animationProperties) {
        ViewState$$ExternalSyntheticLambda0 viewState$$ExternalSyntheticLambda0 = null;
        if (this.mUsePhysicsForMovement) {
            PhysicsPropertyAnimator.Companion companion = PhysicsPropertyAnimator.Companion;
            if (!isAnimating(view, R.id.translation_y_animator_tag)) {
                viewState$$ExternalSyntheticLambda0 = new ViewState$$ExternalSyntheticLambda0();
                viewState$$ExternalSyntheticLambda0.f$0 = this;
                viewState$$ExternalSyntheticLambda0.f$1 = view;
                VarHandle.storeStoreFence();
            }
            PhysicsPropertyAnimator.Companion.setProperty$default(view, PhysicsPropertyAnimator.Y_TRANSLATION, this.mYTranslation, animationProperties, animationProperties.getAnimationFilter().animateY, viewState$$ExternalSyntheticLambda0, 64);
            return;
        }
        int i = TAG_START_TRANSLATION_Y;
        Float f = (Float) view.getTag(i);
        int i2 = TAG_END_TRANSLATION_Y;
        Float f2 = (Float) view.getTag(i2);
        float f3 = this.mYTranslation;
        if (f2 == null || f2.floatValue() != f3) {
            PhysicsPropertyAnimator.Companion companion2 = PhysicsPropertyAnimator.Companion;
            ObjectAnimator objectAnimator = (ObjectAnimator) view.getTag(R.id.translation_y_animator_tag);
            if (!animationProperties.getAnimationFilter().animateY) {
                if (objectAnimator == null) {
                    view.setTranslationY(f3);
                    return;
                }
                PropertyValuesHolder[] values = objectAnimator.getValues();
                float fFloatValue = f.floatValue() + (f3 - f2.floatValue());
                values[0].setFloatValues(fFloatValue, f3);
                view.setTag(i, Float.valueOf(fFloatValue));
                view.setTag(i2, Float.valueOf(f3));
                objectAnimator.setCurrentPlayTime(objectAnimator.getCurrentPlayTime());
                return;
            }
            Property property = View.TRANSLATION_Y;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, view.getTranslationY(), f3);
            ArrayMap arrayMap = animationProperties.mInterpolatorMap;
            Interpolator interpolator = arrayMap != null ? (Interpolator) arrayMap.get(property) : null;
            if (interpolator == null) {
                interpolator = Interpolators.FAST_OUT_SLOW_IN;
            }
            objectAnimatorOfFloat.setInterpolator(interpolator);
            objectAnimatorOfFloat.setDuration(cancelAnimatorAndGetNewDuration(animationProperties.duration, objectAnimator));
            if (animationProperties.delay > 0 && (objectAnimator == null || objectAnimator.getAnimatedFraction() == 0.0f)) {
                objectAnimatorOfFloat.setStartDelay(animationProperties.delay);
            }
            AnimatorListenerAdapter animationFinishListener = animationProperties.getAnimationFinishListener(property);
            if (animationFinishListener != null) {
                objectAnimatorOfFloat.addListener(animationFinishListener);
            }
            objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.notification.stack.ViewState.7
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    HeadsUpUtil.setNeedsHeadsUpDisappearAnimationAfterClick(view, false);
                    View view2 = view;
                    PhysicsPropertyAnimator.Companion companion3 = PhysicsPropertyAnimator.Companion;
                    view2.setTag(R.id.translation_y_animator_tag, null);
                    view.setTag(ViewState.TAG_START_TRANSLATION_Y, null);
                    view.setTag(ViewState.TAG_END_TRANSLATION_Y, null);
                    ViewState.this.onYTranslationAnimationFinished(view);
                }
            });
            startAnimator(objectAnimatorOfFloat, animationFinishListener);
            view.setTag(R.id.translation_y_animator_tag, objectAnimatorOfFloat);
            view.setTag(i, Float.valueOf(view.getTranslationY()));
            view.setTag(i2, Float.valueOf(f3));
        }
    }

    public final void startZTranslationAnimation(View view, AnimationProperties animationProperties) {
        int i = TAG_START_TRANSLATION_Z;
        Float f = (Float) view.getTag(i);
        int i2 = TAG_END_TRANSLATION_Z;
        Float f2 = (Float) view.getTag(i2);
        float f3 = this.mZTranslation;
        if (f2 == null || f2.floatValue() != f3) {
            int i3 = TAG_ANIMATOR_TRANSLATION_Z;
            ObjectAnimator objectAnimator = (ObjectAnimator) view.getTag(i3);
            int i4 = 0;
            if (!animationProperties.getAnimationFilter().animateZ) {
                if (objectAnimator != null) {
                    PropertyValuesHolder[] values = objectAnimator.getValues();
                    float fFloatValue = f.floatValue() + (f3 - f2.floatValue());
                    values[0].setFloatValues(fFloatValue, f3);
                    view.setTag(i, Float.valueOf(fFloatValue));
                    view.setTag(i2, Float.valueOf(f3));
                    objectAnimator.setCurrentPlayTime(objectAnimator.getCurrentPlayTime());
                    return;
                }
                view.setTranslationZ(f3);
            }
            Property property = View.TRANSLATION_Z;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, view.getTranslationZ(), f3);
            objectAnimatorOfFloat.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
            objectAnimatorOfFloat.setDuration(cancelAnimatorAndGetNewDuration(animationProperties.duration, objectAnimator));
            if (animationProperties.delay > 0 && (objectAnimator == null || objectAnimator.getAnimatedFraction() == 0.0f)) {
                objectAnimatorOfFloat.setStartDelay(animationProperties.delay);
            }
            AnimatorListenerAdapter animationFinishListener = animationProperties.getAnimationFinishListener(property);
            if (animationFinishListener != null) {
                objectAnimatorOfFloat.addListener(animationFinishListener);
            }
            objectAnimatorOfFloat.addListener(new AnonymousClass5(view, i4));
            startAnimator(objectAnimatorOfFloat, animationFinishListener);
            view.setTag(i3, objectAnimatorOfFloat);
            view.setTag(i, Float.valueOf(view.getTranslationZ()));
            view.setTag(i2, Float.valueOf(f3));
        }
    }

    public static boolean isAnimating(View view, AnimatableProperty animatableProperty) {
        Object tag = view.getTag(animatableProperty.getAnimatorTag());
        return tag instanceof PropertyData ? ((PropertyData) tag).animator != null : tag != null;
    }

    public static boolean isAnimating(View view, int i) {
        Object tag = view.getTag(i);
        return tag instanceof PropertyData ? ((PropertyData) tag).animator != null : tag != null;
    }
}
