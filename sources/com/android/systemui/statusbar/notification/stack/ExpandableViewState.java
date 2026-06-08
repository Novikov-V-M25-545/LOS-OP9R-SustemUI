package com.android.systemui.statusbar.notification.stack;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.View;
import com.android.app.animation.Interpolators;
import com.android.systemui.statusbar.notification.PhysicsProperty;
import com.android.systemui.statusbar.notification.PhysicsPropertyAnimator;
import com.android.systemui.statusbar.notification.PropertyData;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class ExpandableViewState extends ViewState {
    public static final /* synthetic */ int $r8$clinit = 0;
    public int clipBottomAmount;
    public int clipTopAmount;
    public boolean headsUpIsVisible;
    public int height;
    public boolean hideSensitive;
    public boolean inShelf;
    public int location;
    public int notGoneIndex;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ExpandableViewState$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ ExpandableView val$child;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.val$child.setActualHeight(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ExpandableViewState$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId = 0;
        public boolean mWasCancelled;
        public final /* synthetic */ ExpandableView val$child;

        public AnonymousClass2(ExpandableView expandableView) {
            this.val$child = expandableView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    this.mWasCancelled = true;
                    break;
                default:
                    super.onAnimationCancel(animator);
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            int i;
            switch (this.$r8$classId) {
                case 0:
                    ExpandableView expandableView = this.val$child;
                    PhysicsProperty physicsProperty = ExpandableView.HEIGHT_PROPERTY;
                    expandableView.setTag(R.id.height_animator_tag, null);
                    ExpandableView expandableView2 = this.val$child;
                    int i2 = ExpandableViewState.$r8$clinit;
                    expandableView2.setTag(R.id.height_animator_start_value_tag, null);
                    this.val$child.setTag(R.id.height_animator_end_value_tag, null);
                    this.val$child.setActualHeightAnimating(false);
                    if (!this.mWasCancelled) {
                        ExpandableView expandableView3 = this.val$child;
                        if (expandableView3 instanceof ExpandableNotificationRow) {
                            ((ExpandableNotificationRow) expandableView3).mGroupExpansionChanging = false;
                        }
                    }
                    break;
                default:
                    ExpandableView expandableView4 = this.val$child;
                    if (this.mWasCancelled) {
                        int i3 = ExpandableViewState.$r8$clinit;
                        i = R.id.top_inset_animator_tag;
                    } else {
                        int i4 = ExpandableViewState.$r8$clinit;
                        i = R.id.bottom_inset_animator_tag;
                    }
                    expandableView4.setTag(i, null);
                    this.val$child.setTag(this.mWasCancelled ? R.id.top_inset_animator_start_value_tag : R.id.bottom_inset_animator_start_value_tag, null);
                    this.val$child.setTag(this.mWasCancelled ? R.id.top_inset_animator_end_value_tag : R.id.bottom_inset_animator_end_value_tag, null);
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    this.mWasCancelled = false;
                    break;
                default:
                    super.onAnimationStart(animator);
                    break;
            }
        }

        public AnonymousClass2(ExpandableView expandableView, boolean z) {
            this.val$child = expandableView;
            this.mWasCancelled = z;
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.ViewState
    public void animateTo(View view, AnimationProperties animationProperties) {
        AnimationProperties animationProperties2;
        boolean z;
        super.animateTo(view, animationProperties);
        if (view instanceof ExpandableView) {
            ExpandableView expandableView = (ExpandableView) view;
            AnimationFilter animationFilter = animationProperties.getAnimationFilter();
            if (this.height != expandableView.mActualHeight) {
                if (this.mUsePhysicsForMovement) {
                    boolean z2 = animationProperties.getAnimationFilter().animateHeight;
                    if (z2) {
                        expandableView.setActualHeightAnimating(true);
                    }
                    ExpandableViewState$$ExternalSyntheticLambda0 expandableViewState$$ExternalSyntheticLambda0 = null;
                    PhysicsProperty physicsProperty = ExpandableView.HEIGHT_PROPERTY;
                    Object tag = expandableView.getTag(physicsProperty.tag);
                    float f = Float.POSITIVE_INFINITY;
                    if (!(tag instanceof PropertyData) ? tag == null : ((PropertyData) tag).animator == null) {
                        ExpandableViewState$$ExternalSyntheticLambda0 expandableViewState$$ExternalSyntheticLambda02 = new ExpandableViewState$$ExternalSyntheticLambda0();
                        expandableViewState$$ExternalSyntheticLambda02.f$0 = expandableView;
                        expandableViewState$$ExternalSyntheticLambda02.f$1 = view;
                        VarHandle.storeStoreFence();
                        float f2 = this.height;
                        if (f2 < expandableView.mActualHeight && f2 > 0.0f) {
                            f = f2 / 4.0f;
                        }
                        expandableViewState$$ExternalSyntheticLambda0 = expandableViewState$$ExternalSyntheticLambda02;
                    }
                    float f3 = this.height;
                    Float fValueOf = Float.valueOf(f);
                    PhysicsPropertyAnimator.Companion companion = PhysicsPropertyAnimator.Companion;
                    PhysicsPropertyAnimator.Companion.setProperty(view, physicsProperty, f3, animationProperties, z2, expandableViewState$$ExternalSyntheticLambda0, fValueOf);
                    animationProperties2 = animationProperties;
                } else {
                    animationProperties2 = animationProperties;
                    Integer num = (Integer) expandableView.getTag(R.id.height_animator_start_value_tag);
                    Integer num2 = (Integer) expandableView.getTag(R.id.height_animator_end_value_tag);
                    int i = this.height;
                    if (num2 == null || num2.intValue() != i) {
                        PhysicsProperty physicsProperty2 = ExpandableView.HEIGHT_PROPERTY;
                        ValueAnimator valueAnimator = (ValueAnimator) expandableView.getTag(R.id.height_animator_tag);
                        if (animationProperties2.getAnimationFilter().animateHeight) {
                            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(expandableView.mActualHeight, i);
                            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                            anonymousClass1.val$child = expandableView;
                            VarHandle.storeStoreFence();
                            valueAnimatorOfInt.addUpdateListener(anonymousClass1);
                            valueAnimatorOfInt.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
                            valueAnimatorOfInt.setDuration(ViewState.cancelAnimatorAndGetNewDuration(animationProperties2.duration, valueAnimator));
                            if (animationProperties2.delay > 0 && (valueAnimator == null || valueAnimator.getAnimatedFraction() == 0.0f)) {
                                valueAnimatorOfInt.setStartDelay(animationProperties2.delay);
                            }
                            AnimatorListenerAdapter animationFinishListener = animationProperties2.getAnimationFinishListener(null);
                            if (animationFinishListener != null) {
                                valueAnimatorOfInt.addListener(animationFinishListener);
                            }
                            valueAnimatorOfInt.addListener(new AnonymousClass2(expandableView));
                            ViewState.startAnimator(valueAnimatorOfInt, animationFinishListener);
                            expandableView.setTag(R.id.height_animator_tag, valueAnimatorOfInt);
                            expandableView.setTag(R.id.height_animator_start_value_tag, Integer.valueOf(expandableView.mActualHeight));
                            expandableView.setTag(R.id.height_animator_end_value_tag, Integer.valueOf(i));
                            z = true;
                            expandableView.setActualHeightAnimating(true);
                        } else if (valueAnimator != null) {
                            PropertyValuesHolder[] values = valueAnimator.getValues();
                            int iIntValue = num.intValue() + (i - num2.intValue());
                            values[0].setIntValues(iIntValue, i);
                            expandableView.setTag(R.id.height_animator_start_value_tag, Integer.valueOf(iIntValue));
                            expandableView.setTag(R.id.height_animator_end_value_tag, Integer.valueOf(i));
                            valueAnimator.setCurrentPlayTime(valueAnimator.getCurrentPlayTime());
                        } else {
                            expandableView.setActualHeight(i, false);
                        }
                    }
                }
                z = true;
            } else {
                animationProperties2 = animationProperties;
                z = true;
                PhysicsProperty physicsProperty3 = ExpandableView.HEIGHT_PROPERTY;
                ViewState.abortAnimation(view, R.id.height_animator_tag);
            }
            if (this.clipTopAmount != expandableView.mClipTopAmount) {
                startClipAnimation(expandableView, animationProperties2, z);
            } else {
                ViewState.abortAnimation(view, R.id.top_inset_animator_tag);
            }
            if (this.clipBottomAmount != expandableView.mClipBottomAmount) {
                startClipAnimation(expandableView, animationProperties2, false);
            } else {
                ViewState.abortAnimation(view, R.id.bottom_inset_animator_tag);
            }
            expandableView.setHideSensitive(this.hideSensitive, animationFilter.animateHideSensitive, animationProperties2.delay, animationProperties2.duration);
            if (animationProperties2.wasAdded(view) && !this.hidden) {
                expandableView.performAddAnimation(animationProperties2.delay, animationProperties2.duration);
            }
            if (!expandableView.mInShelf && this.inShelf) {
                expandableView.mTransformingInShelf = true;
            }
            expandableView.mInShelf = this.inShelf;
            if (this.headsUpIsVisible) {
                expandableView.markHeadsUpSeen();
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.ViewState
    public void applyToView(View view) {
        super.applyToView(view);
        if (view instanceof ExpandableView) {
            ExpandableView expandableView = (ExpandableView) view;
            int i = expandableView.mActualHeight;
            int i2 = this.height;
            if (i != i2) {
                expandableView.setFinalActualHeight(i2);
            }
            expandableView.setHideSensitive(this.hideSensitive, false, 0L, 0L);
            float f = expandableView.mClipTopAmount;
            int i3 = this.clipTopAmount;
            if (f != i3) {
                expandableView.setClipTopAmount(i3);
            }
            float f2 = expandableView.mClipBottomAmount;
            int i4 = this.clipBottomAmount;
            if (f2 != i4) {
                expandableView.setClipBottomAmount(i4);
            }
            expandableView.mTransformingInShelf = false;
            expandableView.mInShelf = this.inShelf;
            if (this.headsUpIsVisible) {
                expandableView.markHeadsUpSeen();
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.ViewState
    public final void cancelAnimations(View view) {
        super.cancelAnimations(view);
        PhysicsProperty physicsProperty = ExpandableView.HEIGHT_PROPERTY;
        ViewState.abortAnimation(view, R.id.height_animator_tag);
        ViewState.abortAnimation(view, R.id.top_inset_animator_tag);
    }

    @Override // com.android.systemui.statusbar.notification.stack.ViewState
    public void copyFrom(ViewState viewState) {
        super.copyFrom(viewState);
        if (viewState instanceof ExpandableViewState) {
            ExpandableViewState expandableViewState = (ExpandableViewState) viewState;
            this.height = expandableViewState.height;
            this.hideSensitive = expandableViewState.hideSensitive;
            this.clipTopAmount = expandableViewState.clipTopAmount;
            this.notGoneIndex = expandableViewState.notGoneIndex;
            this.location = expandableViewState.location;
            this.headsUpIsVisible = expandableViewState.headsUpIsVisible;
        }
    }

    public final void startClipAnimation(ExpandableView expandableView, AnimationProperties animationProperties, boolean z) {
        int i = R.id.bottom_inset_animator_start_value_tag;
        Integer num = (Integer) expandableView.getTag(z ? R.id.top_inset_animator_start_value_tag : R.id.bottom_inset_animator_start_value_tag);
        int i2 = R.id.bottom_inset_animator_end_value_tag;
        Integer num2 = (Integer) expandableView.getTag(z ? R.id.top_inset_animator_end_value_tag : R.id.bottom_inset_animator_end_value_tag);
        int i3 = z ? this.clipTopAmount : this.clipBottomAmount;
        if (num2 == null || num2.intValue() != i3) {
            int i4 = R.id.bottom_inset_animator_tag;
            ValueAnimator valueAnimator = (ValueAnimator) expandableView.getTag(z ? R.id.top_inset_animator_tag : R.id.bottom_inset_animator_tag);
            AnimationFilter animationFilter = animationProperties.getAnimationFilter();
            if ((z && !animationFilter.animateTopInset) || !z) {
                if (valueAnimator == null) {
                    if (z) {
                        expandableView.setClipTopAmount(i3);
                        return;
                    } else {
                        expandableView.setClipBottomAmount(i3);
                        return;
                    }
                }
                PropertyValuesHolder[] values = valueAnimator.getValues();
                int iIntValue = num.intValue() + (i3 - num2.intValue());
                values[0].setIntValues(iIntValue, i3);
                if (z) {
                    i = R.id.top_inset_animator_start_value_tag;
                }
                expandableView.setTag(i, Integer.valueOf(iIntValue));
                if (z) {
                    i2 = R.id.top_inset_animator_end_value_tag;
                }
                expandableView.setTag(i2, Integer.valueOf(i3));
                valueAnimator.setCurrentPlayTime(valueAnimator.getCurrentPlayTime());
                return;
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(z ? expandableView.mClipTopAmount : expandableView.mClipBottomAmount, i3);
            ExpandableViewState$$ExternalSyntheticLambda1 expandableViewState$$ExternalSyntheticLambda1 = new ExpandableViewState$$ExternalSyntheticLambda1();
            expandableViewState$$ExternalSyntheticLambda1.f$0 = z;
            expandableViewState$$ExternalSyntheticLambda1.f$1 = expandableView;
            VarHandle.storeStoreFence();
            valueAnimatorOfInt.addUpdateListener(expandableViewState$$ExternalSyntheticLambda1);
            valueAnimatorOfInt.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
            valueAnimatorOfInt.setDuration(ViewState.cancelAnimatorAndGetNewDuration(animationProperties.duration, valueAnimator));
            if (animationProperties.delay > 0 && (valueAnimator == null || valueAnimator.getAnimatedFraction() == 0.0f)) {
                valueAnimatorOfInt.setStartDelay(animationProperties.delay);
            }
            AnimatorListenerAdapter animationFinishListener = animationProperties.getAnimationFinishListener(null);
            if (animationFinishListener != null) {
                valueAnimatorOfInt.addListener(animationFinishListener);
            }
            valueAnimatorOfInt.addListener(new AnonymousClass2(expandableView, z));
            ViewState.startAnimator(valueAnimatorOfInt, animationFinishListener);
            if (z) {
                i4 = R.id.top_inset_animator_tag;
            }
            expandableView.setTag(i4, valueAnimatorOfInt);
            if (z) {
                i = R.id.top_inset_animator_start_value_tag;
            }
            expandableView.setTag(i, Integer.valueOf(z ? expandableView.mClipTopAmount : expandableView.mClipBottomAmount));
            if (z) {
                i2 = R.id.top_inset_animator_end_value_tag;
            }
            expandableView.setTag(i2, Integer.valueOf(i3));
        }
    }
}
