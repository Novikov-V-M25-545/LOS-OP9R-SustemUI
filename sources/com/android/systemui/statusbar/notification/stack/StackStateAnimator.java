package com.android.systemui.statusbar.notification.stack;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.Property;
import android.view.View;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.systemui.statusbar.NotificationShelf;
import com.android.systemui.statusbar.notification.headsup.HeadsUpAnimator;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Stack;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StackStateAnimator {
    public Stack mAnimationEndPool;
    public AnimationFilter mAnimationFilter;
    public Stack mAnimationListenerPool;
    public AnonymousClass1 mAnimationProperties;
    public HashSet mAnimatorSet;
    public ValueAnimator mBottomOverScrollAnimator;
    public long mCurrentAdditionalDelay;
    public long mCurrentLength;
    int mGoToFullShadeAppearingTranslation;
    public HeadsUpAnimator mHeadsUpAnimator;
    public HashSet mHeadsUpAppearChildren;
    float mHeadsUpAppearStartAboveScreen;
    public float mHeadsUpCyclingPadding;
    public HashSet mHeadsUpDisappearChildren;
    public NotificationStackScrollLayout mHostLayout;
    public StackStateLogger mLogger;
    public ArrayList mNewAddChildren;
    public ArrayList mNewEvents;
    public boolean mShadeExpanded;
    public NotificationShelf mShelf;
    public ExpandableViewState mTmpState;
    public ValueAnimator mTopOverScrollAnimator;
    public ArrayList mTransientViewsToRemove;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.StackStateAnimator$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends AnimationProperties {
        public StackStateAnimator$1$$ExternalSyntheticLambda0 mDynamicAnimationConsumer;
        public /* synthetic */ StackStateAnimator this$0;

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public final DynamicAnimation.OnAnimationEndListener getAnimationEndListener(Property property) {
            StackStateAnimator stackStateAnimator = this.this$0;
            if (!stackStateAnimator.mAnimationEndPool.empty()) {
                return (DynamicAnimation.OnAnimationEndListener) stackStateAnimator.mAnimationEndPool.pop();
            }
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.this$0 = stackStateAnimator;
            VarHandle.storeStoreFence();
            return anonymousClass3;
        }

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public final AnimationFilter getAnimationFilter() {
            return this.this$0.mAnimationFilter;
        }

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public final AnimatorListenerAdapter getAnimationFinishListener(Property property) {
            return this.this$0.getGlobalAnimationFinishedListener();
        }

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public final Consumer getAnimationStartListener() {
            return this.mDynamicAnimationConsumer;
        }

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public final boolean wasAdded(View view) {
            return this.this$0.mNewAddChildren.contains(view);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.StackStateAnimator$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId = 0;
        public boolean mWasCancelled;

        public AnonymousClass2() {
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
            switch (this.$r8$classId) {
                case 0:
                    StackStateAnimator.this.mAnimatorSet.remove(animator);
                    if (StackStateAnimator.this.mAnimatorSet.isEmpty() && !this.mWasCancelled) {
                        StackStateAnimator.this.onAnimationFinished();
                    }
                    StackStateAnimator.this.mAnimationListenerPool.push(this);
                    break;
                default:
                    if (!this.mWasCancelled) {
                        StackStateAnimator.this.mBottomOverScrollAnimator = null;
                    } else {
                        StackStateAnimator.this.mTopOverScrollAnimator = null;
                    }
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    this.mWasCancelled = false;
                    StackStateAnimator.this.mAnimatorSet.add(animator);
                    break;
                default:
                    super.onAnimationStart(animator);
                    break;
            }
        }

        public AnonymousClass2(boolean z) {
            this.mWasCancelled = z;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.StackStateAnimator$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements DynamicAnimation.OnAnimationEndListener {
        public /* synthetic */ StackStateAnimator this$0;

        public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
            this.this$0.mAnimatorSet.remove(dynamicAnimation);
            if (this.this$0.mAnimatorSet.isEmpty()) {
                this.this$0.onAnimationFinished();
            }
            this.this$0.mAnimationEndPool.push(this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.StackStateAnimator$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ StackStateAnimator this$0;
        public /* synthetic */ boolean val$isRubberbanded;
        public /* synthetic */ boolean val$onTop;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.this$0.mHostLayout.setOverScrollAmount(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.val$onTop, false, false, this.val$isRubberbanded);
        }
    }

    public final AnimatorListenerAdapter getGlobalAnimationFinishedListener() {
        return !this.mAnimationListenerPool.empty() ? (AnimatorListenerAdapter) this.mAnimationListenerPool.pop() : new AnonymousClass2();
    }

    public final void initView(Context context) {
        this.mGoToFullShadeAppearingTranslation = context.getResources().getDimensionPixelSize(R.dimen.go_to_full_shade_appearing_translation);
        this.mHeadsUpAppearStartAboveScreen = context.getResources().getDimensionPixelSize(R.dimen.heads_up_appear_y_above_screen);
        this.mHeadsUpCyclingPadding = context.getResources().getDimensionPixelSize(R.dimen.heads_up_cycling_padding);
    }

    public final void onAnimationFinished() {
        NotificationStackScrollLayout notificationStackScrollLayout = this.mHostLayout;
        int i = 0;
        notificationStackScrollLayout.setAnimationRunning(false);
        notificationStackScrollLayout.requestChildrenUpdate();
        Iterator it = notificationStackScrollLayout.mAnimationFinishedRunnables.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        notificationStackScrollLayout.mAnimationFinishedRunnables.clear();
        Iterator it2 = notificationStackScrollLayout.mClearTransientViewsWhenFinished.iterator();
        while (it2.hasNext()) {
            ((ExpandableView) it2.next()).removeFromTransientContainer();
        }
        notificationStackScrollLayout.mClearTransientViewsWhenFinished.clear();
        for (int i2 = 0; i2 < notificationStackScrollLayout.getChildCount(); i2++) {
            View childAt = notificationStackScrollLayout.getChildAt(i2);
            if (childAt instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) childAt;
                expandableNotificationRow.setHeadsUpAnimatingAway(false);
                if (expandableNotificationRow.mIsSummaryWithChildren) {
                    Iterator it3 = expandableNotificationRow.getAttachedChildren().iterator();
                    while (it3.hasNext()) {
                        ((ExpandableNotificationRow) it3.next()).setHeadsUpAnimatingAway(false);
                    }
                }
            }
        }
        notificationStackScrollLayout.finalizeClearAllAnimation();
        ArrayList arrayList = this.mTransientViewsToRemove;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ExpandableView) obj).removeFromTransientContainer();
        }
        this.mTransientViewsToRemove.clear();
    }
}
