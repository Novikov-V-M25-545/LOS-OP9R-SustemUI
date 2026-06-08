package com.android.wm.shell.bubbles.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.util.FloatProperty;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.BadgedImageView;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PhysicsAnimationLayout extends FrameLayout {
    public static final /* synthetic */ int $r8$clinit = 0;
    public PhysicsAnimationController mController;
    public HashMap mEndActionForProperty;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AllAnimationsForPropertyFinishedEndListener implements DynamicAnimation.OnAnimationEndListener {
        public DynamicAnimation.ViewProperty mProperty;
        public /* synthetic */ PhysicsAnimationLayout this$0;

        @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
        public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
            Runnable runnable;
            PhysicsAnimationLayout physicsAnimationLayout = this.this$0;
            DynamicAnimation.ViewProperty viewProperty = this.mProperty;
            DynamicAnimation.ViewProperty[] viewPropertyArr = {viewProperty};
            for (int i = 0; i < physicsAnimationLayout.getChildCount(); i++) {
                if (PhysicsAnimationLayout.arePropertiesAnimatingOnView(physicsAnimationLayout.getChildAt(i), viewPropertyArr)) {
                    return;
                }
            }
            if (!physicsAnimationLayout.mEndActionForProperty.containsKey(viewProperty) || (runnable = (Runnable) physicsAnimationLayout.mEndActionForProperty.get(viewProperty)) == null) {
                return;
            }
            runnable.run();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class PhysicsAnimationController {
        public PhysicsAnimationLayout mLayout;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public interface ChildAnimationConfigurator {
            void configureAnimationForChildAtIndex(int i, PhysicsPropertyAnimator physicsPropertyAnimator);
        }

        /* JADX WARN: Type inference failed for: r2v8, types: [com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout$PhysicsPropertyAnimator$1] */
        /* JADX WARN: Type inference failed for: r2v9, types: [com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout$PhysicsPropertyAnimator$1] */
        public final PhysicsPropertyAnimator animationForChild(View view) {
            PhysicsPropertyAnimator physicsPropertyAnimator = (PhysicsPropertyAnimator) view.getTag(R.id.physics_animator_tag);
            if (physicsPropertyAnimator == null) {
                PhysicsAnimationLayout physicsAnimationLayout = this.mLayout;
                Objects.requireNonNull(physicsAnimationLayout);
                physicsPropertyAnimator = new PhysicsPropertyAnimator();
                physicsPropertyAnimator.this$0 = physicsAnimationLayout;
                physicsPropertyAnimator.mStartDelay = 0L;
                physicsPropertyAnimator.mStiffness = -1.0f;
                physicsPropertyAnimator.mEndActionsForProperty = new HashMap();
                physicsPropertyAnimator.mPositionStartVelocities = new HashMap();
                physicsPropertyAnimator.mAnimatedProperties = new HashMap();
                physicsPropertyAnimator.mInitialPropertyValues = new HashMap();
                physicsPropertyAnimator.mCurrentPointOnPath = new PointF();
                physicsPropertyAnimator.mCurrentPointOnPathXProperty = new FloatProperty(0, physicsPropertyAnimator) { // from class: com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsPropertyAnimator.1
                    public final /* synthetic */ int $r8$classId;
                    public final /* synthetic */ PhysicsPropertyAnimator this$1;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("PathX");
                        this.$r8$classId = i;
                        switch (i) {
                            case 1:
                                this.this$1 = physicsPropertyAnimator;
                                super("PathY");
                                break;
                            default:
                                this.this$1 = physicsPropertyAnimator;
                                break;
                        }
                    }

                    @Override // android.util.Property
                    public final Float get(Object obj) {
                        switch (this.$r8$classId) {
                            case 0:
                                return Float.valueOf(this.this$1.mCurrentPointOnPath.x);
                            default:
                                return Float.valueOf(this.this$1.mCurrentPointOnPath.y);
                        }
                    }

                    @Override // android.util.FloatProperty
                    public final void setValue(Object obj, float f) {
                        switch (this.$r8$classId) {
                            case 0:
                                this.this$1.mCurrentPointOnPath.x = f;
                                break;
                            default:
                                this.this$1.mCurrentPointOnPath.y = f;
                                break;
                        }
                    }
                };
                physicsPropertyAnimator.mCurrentPointOnPathYProperty = new FloatProperty(1, physicsPropertyAnimator) { // from class: com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsPropertyAnimator.1
                    public final /* synthetic */ int $r8$classId;
                    public final /* synthetic */ PhysicsPropertyAnimator this$1;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("PathX");
                        this.$r8$classId = i;
                        switch (i) {
                            case 1:
                                this.this$1 = physicsPropertyAnimator;
                                super("PathY");
                                break;
                            default:
                                this.this$1 = physicsPropertyAnimator;
                                break;
                        }
                    }

                    @Override // android.util.Property
                    public final Float get(Object obj) {
                        switch (this.$r8$classId) {
                            case 0:
                                return Float.valueOf(this.this$1.mCurrentPointOnPath.x);
                            default:
                                return Float.valueOf(this.this$1.mCurrentPointOnPath.y);
                        }
                    }

                    @Override // android.util.FloatProperty
                    public final void setValue(Object obj, float f) {
                        switch (this.$r8$classId) {
                            case 0:
                                this.this$1.mCurrentPointOnPath.x = f;
                                break;
                            default:
                                this.this$1.mCurrentPointOnPath.y = f;
                                break;
                        }
                    }
                };
                physicsPropertyAnimator.mView = view;
                VarHandle.storeStoreFence();
                view.setTag(R.id.physics_animator_tag, physicsPropertyAnimator);
            }
            physicsPropertyAnimator.clearAnimator();
            physicsPropertyAnimator.mAssociatedController = this;
            return physicsPropertyAnimator;
        }

        public final PhysicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda0 animationsForChildrenFromIndex(boolean z, ChildAnimationConfigurator childAnimationConfigurator) {
            PhysicsPropertyAnimator physicsPropertyAnimatorAnimationForChild;
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.mLayout.getChildCount(); i++) {
                if (z) {
                    physicsPropertyAnimatorAnimationForChild = animationForChild(this.mLayout.getChildAt(i));
                    physicsPropertyAnimatorAnimationForChild.property(DynamicAnimation.ALPHA, 0.0f, new Runnable[0]);
                } else {
                    physicsPropertyAnimatorAnimationForChild = animationForChild(this.mLayout.getChildAt(i));
                }
                childAnimationConfigurator.configureAnimationForChildAtIndex(i, physicsPropertyAnimatorAnimationForChild);
                hashSet.addAll(physicsPropertyAnimatorAnimationForChild.getAnimatedProperties());
                arrayList.add(physicsPropertyAnimatorAnimationForChild);
            }
            PhysicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda0 physicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda0 = new PhysicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda0();
            physicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda0.f$0 = this;
            physicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda0.f$1 = hashSet;
            physicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda0.f$2 = arrayList;
            VarHandle.storeStoreFence();
            return physicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda0;
        }

        public abstract Set getAnimatedProperties();

        public abstract int getNextAnimationInChain(DynamicAnimation.ViewProperty viewProperty, int i);

        public abstract float getOffsetForChainedPropertyAnimation(DynamicAnimation.ViewProperty viewProperty, int i);

        public abstract SpringForce getSpringForce(View view);

        public final boolean isActiveController() {
            PhysicsAnimationLayout physicsAnimationLayout = this.mLayout;
            return physicsAnimationLayout != null && this == physicsAnimationLayout.mController;
        }

        public abstract void onActiveControllerForLayout(PhysicsAnimationLayout physicsAnimationLayout);

        public abstract void onChildAdded(View view, int i);

        public abstract void onChildRemoved(View view, PhysicsAnimationLayout$$ExternalSyntheticLambda0 physicsAnimationLayout$$ExternalSyntheticLambda0);

        public abstract void onChildReordered();

        public final void setEndActionForMultipleProperties(Runnable runnable, DynamicAnimation.ViewProperty... viewPropertyArr) {
            PhysicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda2 physicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda2 = new PhysicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda2();
            physicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda2.f$0 = this;
            physicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda2.f$1 = viewPropertyArr;
            physicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda2.f$2 = runnable;
            VarHandle.storeStoreFence();
            for (DynamicAnimation.ViewProperty viewProperty : viewPropertyArr) {
                this.mLayout.mEndActionForProperty.put(viewProperty, physicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda2);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PhysicsPropertyAnimator {
        public Map mAnimatedProperties;
        public PhysicsAnimationController mAssociatedController;
        public PointF mCurrentPointOnPath;
        public AnonymousClass1 mCurrentPointOnPathXProperty;
        public AnonymousClass1 mCurrentPointOnPathYProperty;
        public Map mEndActionsForProperty;
        public Map mInitialPropertyValues;
        public ObjectAnimator mPathAnimator;
        public Runnable[] mPositionEndActions;
        public Map mPositionStartVelocities;
        public long mStartDelay;
        public float mStiffness;
        public View mView;
        public /* synthetic */ PhysicsAnimationLayout this$0;

        /* JADX INFO: renamed from: com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout$PhysicsPropertyAnimator$4, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass4 extends OneTimeEndListener {
            public /* synthetic */ Runnable[] val$afterCallbacks;

            @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
                dynamicAnimation.removeEndListener(this);
                for (Runnable runnable : this.val$afterCallbacks) {
                    runnable.run();
                }
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final void animateValueForChild(DynamicAnimation.ViewProperty viewProperty, View view, float f, float f2, long j, float f3, float f4, Runnable... runnableArr) {
            PhysicsAnimationLayout physicsAnimationLayout = this.this$0;
            if (view != null) {
                int i = PhysicsAnimationLayout.$r8$clinit;
                physicsAnimationLayout.getClass();
                SpringAnimation springAnimation = (SpringAnimation) view.getTag(PhysicsAnimationLayout.getTagIdForProperty(viewProperty));
                if (springAnimation == null) {
                    return;
                }
                if (runnableArr != null) {
                    AnonymousClass4 anonymousClass4 = new AnonymousClass4();
                    anonymousClass4.val$afterCallbacks = runnableArr;
                    VarHandle.storeStoreFence();
                    springAnimation.addEndListener(anonymousClass4);
                }
                SpringForce springForce = springAnimation.mSpring;
                if (springForce == null) {
                    return;
                }
                PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda2 physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda2 = new PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda2();
                physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda2.f$0 = springForce;
                physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda2.f$1 = f3;
                physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda2.f$2 = f4;
                physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda2.f$3 = f2;
                physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda2.f$4 = springAnimation;
                physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda2.f$5 = f;
                VarHandle.storeStoreFence();
                if (j > 0) {
                    physicsAnimationLayout.postDelayed(physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda2, j);
                } else {
                    physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda2.run();
                }
            }
        }

        public final void clearAnimator() {
            this.mInitialPropertyValues.clear();
            this.mAnimatedProperties.clear();
            this.mPositionStartVelocities.clear();
            this.mStartDelay = 0L;
            this.mStiffness = -1.0f;
            this.mEndActionsForProperty.clear();
            this.mPathAnimator = null;
            this.mPositionEndActions = null;
        }

        public final Set getAnimatedProperties() {
            HashSet hashSet = new HashSet(this.mAnimatedProperties.keySet());
            if (this.mPathAnimator != null) {
                hashSet.add(DynamicAnimation.TRANSLATION_X);
                hashSet.add(DynamicAnimation.TRANSLATION_Y);
                hashSet.add(DynamicAnimation.TRANSLATION_Z);
            }
            return hashSet;
        }

        public final void property(DynamicAnimation.ViewProperty viewProperty, float f, Runnable... runnableArr) {
            this.mAnimatedProperties.put(viewProperty, Float.valueOf(f));
            this.mEndActionsForProperty.put(viewProperty, runnableArr);
        }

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
        public final void start(Runnable... runnableArr) {
            PhysicsPropertyAnimator physicsPropertyAnimator = this;
            PhysicsAnimationLayout physicsAnimationLayout = physicsPropertyAnimator.this$0;
            if (physicsAnimationLayout.mController != physicsPropertyAnimator.mAssociatedController) {
                Log.w("Bubbs.PAL", "Only the active animation controller is allowed to start animations. Use PhysicsAnimationLayout#setActiveController to set the active animation controller.");
                return;
            }
            Set animatedProperties = physicsPropertyAnimator.getAnimatedProperties();
            boolean z = false;
            if (runnableArr.length > 0) {
                DynamicAnimation.ViewProperty[] viewPropertyArr = (DynamicAnimation.ViewProperty[]) animatedProperties.toArray(new DynamicAnimation.ViewProperty[0]);
                PhysicsAnimationController physicsAnimationController = physicsPropertyAnimator.mAssociatedController;
                PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda0 physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda0 = new PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda0(0);
                physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda0.f$0 = runnableArr;
                VarHandle.storeStoreFence();
                physicsAnimationController.setEndActionForMultipleProperties(physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda0, viewPropertyArr);
            }
            Runnable[] runnableArr2 = physicsPropertyAnimator.mPositionEndActions;
            DynamicAnimation.AnonymousClass1 anonymousClass1 = DynamicAnimation.TRANSLATION_Z;
            DynamicAnimation.AnonymousClass1 anonymousClass12 = DynamicAnimation.TRANSLATION_Y;
            DynamicAnimation.AnonymousClass1 anonymousClass13 = DynamicAnimation.TRANSLATION_X;
            if (runnableArr2 != null) {
                SpringAnimation springAnimationFromView = PhysicsAnimationLayout.getSpringAnimationFromView(anonymousClass13, physicsPropertyAnimator.mView);
                SpringAnimation springAnimationFromView2 = PhysicsAnimationLayout.getSpringAnimationFromView(anonymousClass12, physicsPropertyAnimator.mView);
                SpringAnimation springAnimationFromView3 = PhysicsAnimationLayout.getSpringAnimationFromView(anonymousClass1, physicsPropertyAnimator.mView);
                PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda1 physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda1 = new PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda1();
                physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda1.f$0 = physicsPropertyAnimator;
                physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda1.f$1 = springAnimationFromView;
                physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda1.f$2 = springAnimationFromView2;
                physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda1.f$3 = springAnimationFromView3;
                VarHandle.storeStoreFence();
                physicsPropertyAnimator.mEndActionsForProperty.put(anonymousClass13, new Runnable[]{physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda1});
                physicsPropertyAnimator.mEndActionsForProperty.put(anonymousClass12, new Runnable[]{physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda1});
                physicsPropertyAnimator.mEndActionsForProperty.put(anonymousClass1, new Runnable[]{physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda1});
            }
            if (physicsPropertyAnimator.mPathAnimator != null) {
                final SpringForce springForce = physicsAnimationLayout.mController.getSpringForce(physicsPropertyAnimator.mView);
                final SpringForce springForce2 = physicsAnimationLayout.mController.getSpringForce(physicsPropertyAnimator.mView);
                long j = physicsPropertyAnimator.mStartDelay;
                if (j > 0) {
                    physicsPropertyAnimator.mPathAnimator.setStartDelay(j);
                }
                final PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda0 physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda02 = new PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda0(2);
                physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda02.f$0 = physicsPropertyAnimator;
                VarHandle.storeStoreFence();
                ObjectAnimator objectAnimator = physicsPropertyAnimator.mPathAnimator;
                PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda4 physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda4 = new PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda4();
                physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda4.f$0 = physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda02;
                VarHandle.storeStoreFence();
                objectAnimator.addUpdateListener(physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda4);
                physicsPropertyAnimator.mPathAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsPropertyAnimator.5
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda02.run();
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        PhysicsPropertyAnimator physicsPropertyAnimator2 = PhysicsPropertyAnimator.this;
                        View view = physicsPropertyAnimator2.mView;
                        float f = physicsPropertyAnimator2.mCurrentPointOnPath.x;
                        float f2 = physicsPropertyAnimator2.mStiffness;
                        if (f2 < 0.0f) {
                            double d = springForce.mNaturalFreq;
                            f2 = (float) (d * d);
                        }
                        float f3 = f2;
                        physicsPropertyAnimator2.animateValueForChild(DynamicAnimation.TRANSLATION_X, view, f, -3.4028235E38f, 0L, f3, (float) springForce.mDampingRatio, new Runnable[0]);
                        PhysicsPropertyAnimator physicsPropertyAnimator3 = PhysicsPropertyAnimator.this;
                        View view2 = physicsPropertyAnimator3.mView;
                        float f4 = physicsPropertyAnimator3.mCurrentPointOnPath.y;
                        float f5 = physicsPropertyAnimator3.mStiffness;
                        if (f5 < 0.0f) {
                            double d2 = springForce2.mNaturalFreq;
                            f5 = (float) (d2 * d2);
                        }
                        float f6 = f5;
                        physicsPropertyAnimator3.animateValueForChild(DynamicAnimation.TRANSLATION_Y, view2, f4, -3.4028235E38f, 0L, f6, (float) springForce2.mDampingRatio, new Runnable[0]);
                    }
                });
                View view = physicsPropertyAnimator.mView;
                ObjectAnimator objectAnimator2 = view == null ? null : (ObjectAnimator) view.getTag(R.id.target_animator_tag);
                if (objectAnimator2 != null) {
                    objectAnimator2.cancel();
                }
                physicsPropertyAnimator.mView.setTag(R.id.target_animator_tag, physicsPropertyAnimator.mPathAnimator);
                physicsPropertyAnimator.mPathAnimator.start();
            }
            for (DynamicAnimation.ViewProperty viewProperty : (HashSet) animatedProperties) {
                boolean z2 = (viewProperty.equals(anonymousClass13) || viewProperty.equals(anonymousClass12) || viewProperty.equals(anonymousClass1)) ? true : z;
                if (physicsPropertyAnimator.mPathAnimator != null && z2) {
                    return;
                }
                if (physicsPropertyAnimator.mInitialPropertyValues.containsKey(viewProperty)) {
                    viewProperty.setValue(physicsPropertyAnimator.mView, ((Float) physicsPropertyAnimator.mInitialPropertyValues.get(viewProperty)).floatValue());
                }
                SpringForce springForce3 = physicsAnimationLayout.mController.getSpringForce(physicsPropertyAnimator.mView);
                View view2 = physicsPropertyAnimator.mView;
                float fFloatValue = ((Float) physicsPropertyAnimator.mAnimatedProperties.get(viewProperty)).floatValue();
                float fFloatValue2 = ((Float) ((HashMap) physicsPropertyAnimator.mPositionStartVelocities).getOrDefault(viewProperty, Float.valueOf(-3.4028235E38f))).floatValue();
                long j2 = physicsPropertyAnimator.mStartDelay;
                float f = physicsPropertyAnimator.mStiffness;
                if (f < 0.0f) {
                    double d = springForce3.mNaturalFreq;
                    f = (float) (d * d);
                }
                DynamicAnimation.AnonymousClass1 anonymousClass14 = anonymousClass1;
                physicsPropertyAnimator.animateValueForChild(viewProperty, view2, fFloatValue, fFloatValue2, j2, f, (float) springForce3.mDampingRatio, (Runnable[]) physicsPropertyAnimator.mEndActionsForProperty.get(viewProperty));
                z = false;
                physicsPropertyAnimator = this;
                anonymousClass1 = anonymousClass14;
            }
            clearAnimator();
        }

        public final void translationY(float f, Runnable... runnableArr) {
            this.mPathAnimator = null;
            property(DynamicAnimation.TRANSLATION_Y, f, runnableArr);
        }
    }

    public static boolean arePropertiesAnimatingOnView(View view, DynamicAnimation.ViewProperty... viewPropertyArr) {
        ObjectAnimator objectAnimator = view == null ? null : (ObjectAnimator) view.getTag(R.id.target_animator_tag);
        for (DynamicAnimation.ViewProperty viewProperty : viewPropertyArr) {
            SpringAnimation springAnimationFromView = getSpringAnimationFromView(viewProperty, view);
            if (springAnimationFromView != null && springAnimationFromView.mRunning) {
                return true;
            }
            if ((viewProperty.equals(DynamicAnimation.TRANSLATION_X) || viewProperty.equals(DynamicAnimation.TRANSLATION_Y) || viewProperty.equals(DynamicAnimation.TRANSLATION_Z)) && objectAnimator != null && objectAnimator.isRunning()) {
                return true;
            }
        }
        return false;
    }

    public static String getReadablePropertyName(DynamicAnimation.ViewProperty viewProperty) {
        return viewProperty.equals(DynamicAnimation.TRANSLATION_X) ? "TRANSLATION_X" : viewProperty.equals(DynamicAnimation.TRANSLATION_Y) ? "TRANSLATION_Y" : viewProperty.equals(DynamicAnimation.TRANSLATION_Z) ? "TRANSLATION_Z" : viewProperty.equals(DynamicAnimation.SCALE_X) ? "SCALE_X" : viewProperty.equals(DynamicAnimation.SCALE_Y) ? "SCALE_Y" : viewProperty.equals(DynamicAnimation.ALPHA) ? "ALPHA" : "Unknown animation property.";
    }

    public static SpringAnimation getSpringAnimationFromView(DynamicAnimation.ViewProperty viewProperty, View view) {
        if (view == null) {
            return null;
        }
        return (SpringAnimation) view.getTag(getTagIdForProperty(viewProperty));
    }

    public static int getTagIdForProperty(DynamicAnimation.ViewProperty viewProperty) {
        if (viewProperty.equals(DynamicAnimation.TRANSLATION_X)) {
            return R.id.translation_x_dynamicanimation_tag;
        }
        if (viewProperty.equals(DynamicAnimation.TRANSLATION_Y)) {
            return R.id.translation_y_dynamicanimation_tag;
        }
        if (viewProperty.equals(DynamicAnimation.TRANSLATION_Z)) {
            return R.id.translation_z_dynamicanimation_tag;
        }
        if (viewProperty.equals(DynamicAnimation.SCALE_X)) {
            return R.id.scale_x_dynamicanimation_tag;
        }
        if (viewProperty.equals(DynamicAnimation.SCALE_Y)) {
            return R.id.scale_y_dynamicanimation_tag;
        }
        if (viewProperty.equals(DynamicAnimation.ALPHA)) {
            return R.id.alpha_dynamicanimation_tag;
        }
        return -1;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        addViewInternal(view, i, layoutParams, false);
    }

    public final void addViewInternal(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        super.addView(view, i, layoutParams);
        PhysicsAnimationController physicsAnimationController = this.mController;
        if (physicsAnimationController == null || z) {
            return;
        }
        Iterator it = physicsAnimationController.getAnimatedProperties().iterator();
        while (it.hasNext()) {
            setUpAnimationForChild((DynamicAnimation.ViewProperty) it.next(), view);
        }
        this.mController.onChildAdded(view, i);
    }

    public final void cancelAllAnimationsOfProperties(DynamicAnimation.ViewProperty... viewPropertyArr) {
        if (this.mController == null) {
            return;
        }
        for (int i = 0; i < getChildCount(); i++) {
            for (DynamicAnimation.ViewProperty viewProperty : viewPropertyArr) {
                SpringAnimation springAnimationFromView = getSpringAnimationFromView(viewProperty, getChildAt(i));
                if (springAnimationFromView != null) {
                    springAnimationFromView.cancel();
                }
            }
            View childAt = getChildAt(i);
            ViewPropertyAnimator viewPropertyAnimator = childAt == null ? null : (ViewPropertyAnimator) childAt.getTag(R.id.reorder_animator_tag);
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
        }
    }

    public final void cancelAnimationsOnView(View view) {
        ObjectAnimator objectAnimator = view == null ? null : (ObjectAnimator) view.getTag(R.id.target_animator_tag);
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        Iterator it = this.mController.getAnimatedProperties().iterator();
        while (it.hasNext()) {
            SpringAnimation springAnimationFromView = getSpringAnimationFromView((DynamicAnimation.ViewProperty) it.next(), view);
            if (springAnimationFromView != null) {
                springAnimationFromView.cancel();
            }
        }
    }

    public final boolean isFirstChildXLeftOfCenter(float f) {
        return getChildCount() > 0 && f + ((float) (getChildAt(0).getWidth() / 2)) < ((float) (getWidth() / 2));
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.mController == null) {
            super.removeView(view);
            return;
        }
        int iIndexOfChild = indexOfChild(view);
        super.removeView(view);
        addTransientView(view, iIndexOfChild);
        PhysicsAnimationController physicsAnimationController = this.mController;
        PhysicsAnimationLayout$$ExternalSyntheticLambda0 physicsAnimationLayout$$ExternalSyntheticLambda0 = new PhysicsAnimationLayout$$ExternalSyntheticLambda0();
        physicsAnimationLayout$$ExternalSyntheticLambda0.f$0 = this;
        physicsAnimationLayout$$ExternalSyntheticLambda0.f$1 = view;
        VarHandle.storeStoreFence();
        physicsAnimationController.onChildRemoved(view, physicsAnimationLayout$$ExternalSyntheticLambda0);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        removeView(getChildAt(i));
    }

    public final void removeViewNoAnimation(BadgedImageView badgedImageView) {
        super.removeView(badgedImageView);
        badgedImageView.setTag(R.id.physics_animator_tag, null);
    }

    public final void reorderView(BadgedImageView badgedImageView, int i) {
        if (badgedImageView == null || indexOfChild(badgedImageView) == i) {
            return;
        }
        super.removeView(badgedImageView);
        if (badgedImageView.getParent() != null) {
            removeTransientView(badgedImageView);
        }
        addViewInternal(badgedImageView, i, badgedImageView.getLayoutParams(), true);
        PhysicsAnimationController physicsAnimationController = this.mController;
        if (physicsAnimationController != null) {
            physicsAnimationController.onChildReordered();
        }
    }

    public final void setActiveController(PhysicsAnimationController physicsAnimationController) {
        PhysicsAnimationController physicsAnimationController2 = this.mController;
        if (physicsAnimationController2 != null) {
            cancelAllAnimationsOfProperties((DynamicAnimation.ViewProperty[]) physicsAnimationController2.getAnimatedProperties().toArray(new DynamicAnimation.ViewProperty[0]));
        }
        this.mEndActionForProperty.clear();
        this.mController = physicsAnimationController;
        physicsAnimationController.mLayout = this;
        physicsAnimationController.onActiveControllerForLayout(this);
        for (DynamicAnimation.ViewProperty viewProperty : this.mController.getAnimatedProperties()) {
            for (int i = 0; i < getChildCount(); i++) {
                setUpAnimationForChild(viewProperty, getChildAt(i));
            }
        }
    }

    public final void setUpAnimationForChild(DynamicAnimation.ViewProperty viewProperty, View view) {
        SpringAnimation springAnimation = new SpringAnimation(view, viewProperty);
        PhysicsAnimationLayout$$ExternalSyntheticLambda1 physicsAnimationLayout$$ExternalSyntheticLambda1 = new PhysicsAnimationLayout$$ExternalSyntheticLambda1();
        physicsAnimationLayout$$ExternalSyntheticLambda1.f$0 = this;
        physicsAnimationLayout$$ExternalSyntheticLambda1.f$1 = view;
        physicsAnimationLayout$$ExternalSyntheticLambda1.f$2 = viewProperty;
        VarHandle.storeStoreFence();
        springAnimation.addUpdateListener(physicsAnimationLayout$$ExternalSyntheticLambda1);
        springAnimation.mSpring = this.mController.getSpringForce(view);
        AllAnimationsForPropertyFinishedEndListener allAnimationsForPropertyFinishedEndListener = new AllAnimationsForPropertyFinishedEndListener();
        allAnimationsForPropertyFinishedEndListener.this$0 = this;
        allAnimationsForPropertyFinishedEndListener.mProperty = viewProperty;
        VarHandle.storeStoreFence();
        springAnimation.addEndListener(allAnimationsForPropertyFinishedEndListener);
        view.setTag(getTagIdForProperty(viewProperty), springAnimation);
    }
}
