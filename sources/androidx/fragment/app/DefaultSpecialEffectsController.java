package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.BackEventCompat;
import androidx.fragment.app.DefaultSpecialEffectsController;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentAnim;
import androidx.fragment.app.SpecialEffectsController$Operation$State;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultSpecialEffectsController {
    public ViewGroup container;
    public boolean isContainerPostponed;
    public boolean operationDirectionIsPop;
    public List pendingOperations;
    public boolean runningNonSeekableTransition;
    public List runningOperations;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnimationEffect extends SpecialEffectsController$Effect {
        public AnimationInfo animationInfo;

        @Override // androidx.fragment.app.SpecialEffectsController$Effect
        public final void onCancel(ViewGroup viewGroup) {
            AnimationInfo animationInfo = this.animationInfo;
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = animationInfo.operation;
            View view = specialEffectsController$FragmentStateManagerOperation.fragment.mView;
            view.clearAnimation();
            viewGroup.endViewTransition(view);
            animationInfo.operation.completeEffect(this);
            if (FragmentManagerImpl.isLoggingEnabled(2)) {
                specialEffectsController$FragmentStateManagerOperation.toString();
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController$Effect
        public final void onCommit(ViewGroup viewGroup) {
            AnimationInfo animationInfo = this.animationInfo;
            if (animationInfo.isVisibilityUnchanged()) {
                animationInfo.operation.completeEffect(this);
                return;
            }
            Context context = viewGroup.getContext();
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = animationInfo.operation;
            View view = specialEffectsController$FragmentStateManagerOperation.fragment.mView;
            context.getClass();
            FragmentAnim.AnimationOrAnimator animation = animationInfo.getAnimation(context);
            if (animation == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Animation animation2 = animation.animation;
            if (animation2 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (specialEffectsController$FragmentStateManagerOperation.finalState != SpecialEffectsController$Operation$State.REMOVED) {
                view.startAnimation(animation2);
                animationInfo.operation.completeEffect(this);
                return;
            }
            viewGroup.startViewTransition(view);
            FragmentAnim.EndViewTransitionAnimation endViewTransitionAnimation = new FragmentAnim.EndViewTransitionAnimation(false);
            endViewTransitionAnimation.mAnimating = true;
            endViewTransitionAnimation.mParent = viewGroup;
            endViewTransitionAnimation.mChild = view;
            endViewTransitionAnimation.addAnimation(animation2);
            viewGroup.post(endViewTransitionAnimation);
            VarHandle.storeStoreFence();
            DefaultSpecialEffectsController$AnimationEffect$onCommit$1 defaultSpecialEffectsController$AnimationEffect$onCommit$1 = new DefaultSpecialEffectsController$AnimationEffect$onCommit$1();
            defaultSpecialEffectsController$AnimationEffect$onCommit$1.$operation = specialEffectsController$FragmentStateManagerOperation;
            defaultSpecialEffectsController$AnimationEffect$onCommit$1.$container = viewGroup;
            defaultSpecialEffectsController$AnimationEffect$onCommit$1.$viewToAnimate = view;
            defaultSpecialEffectsController$AnimationEffect$onCommit$1.this$0 = this;
            VarHandle.storeStoreFence();
            endViewTransitionAnimation.setAnimationListener(defaultSpecialEffectsController$AnimationEffect$onCommit$1);
            view.startAnimation(endViewTransitionAnimation);
            if (FragmentManagerImpl.isLoggingEnabled(2)) {
                specialEffectsController$FragmentStateManagerOperation.toString();
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnimationInfo extends SpecialEffectsInfo {
        public FragmentAnim.AnimationOrAnimator animation;
        public boolean isAnimLoaded;
        public boolean isPop;

        /* JADX WARN: Removed duplicated region for block: B:17:0x0026  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x00e4 A[Catch: RuntimeException -> 0x00f9, TRY_LEAVE, TryCatch #2 {RuntimeException -> 0x00f9, blocks: (B:77:0x00de, B:79:0x00e4), top: B:90:0x00de }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final androidx.fragment.app.FragmentAnim.AnimationOrAnimator getAnimation(android.content.Context r9) {
            /*
                Method dump skipped, instruction units count: 270
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.DefaultSpecialEffectsController.AnimationInfo.getAnimation(android.content.Context):androidx.fragment.app.FragmentAnim$AnimationOrAnimator");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnimatorEffect extends SpecialEffectsController$Effect {
        public AnimatorSet animator;
        public AnimationInfo animatorInfo;

        @Override // androidx.fragment.app.SpecialEffectsController$Effect
        public final void onCancel(ViewGroup viewGroup) {
            AnimationInfo animationInfo = this.animatorInfo;
            AnimatorSet animatorSet = this.animator;
            if (animatorSet == null) {
                animationInfo.operation.completeEffect(this);
                return;
            }
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = animationInfo.operation;
            if (specialEffectsController$FragmentStateManagerOperation.isSeeking) {
                animatorSet.reverse();
            } else {
                animatorSet.end();
            }
            if (FragmentManagerImpl.isLoggingEnabled(2)) {
                specialEffectsController$FragmentStateManagerOperation.toString();
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController$Effect
        public final void onCommit(ViewGroup viewGroup) {
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = this.animatorInfo.operation;
            AnimatorSet animatorSet = this.animator;
            if (animatorSet == null) {
                specialEffectsController$FragmentStateManagerOperation.completeEffect(this);
                return;
            }
            animatorSet.start();
            if (FragmentManagerImpl.isLoggingEnabled(2)) {
                Objects.toString(specialEffectsController$FragmentStateManagerOperation);
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController$Effect
        public final void onProgress(BackEventCompat backEventCompat) {
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = this.animatorInfo.operation;
            AnimatorSet animatorSet = this.animator;
            if (animatorSet == null) {
                specialEffectsController$FragmentStateManagerOperation.completeEffect(this);
                return;
            }
            if (specialEffectsController$FragmentStateManagerOperation.fragment.mTransitioning) {
                if (FragmentManagerImpl.isLoggingEnabled(2)) {
                    specialEffectsController$FragmentStateManagerOperation.toString();
                }
                long totalDuration = animatorSet.getTotalDuration();
                long j = (long) (backEventCompat.progress * totalDuration);
                if (j == 0) {
                    j = 1;
                }
                if (j == totalDuration) {
                    j = totalDuration - 1;
                }
                if (FragmentManagerImpl.isLoggingEnabled(2)) {
                    animatorSet.toString();
                    specialEffectsController$FragmentStateManagerOperation.toString();
                }
                animatorSet.setCurrentPlayTime(j);
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController$Effect
        public final void onStart(final ViewGroup viewGroup) {
            final AnimatorEffect animatorEffect;
            AnimationInfo animationInfo = this.animatorInfo;
            if (animationInfo.isVisibilityUnchanged()) {
                return;
            }
            Context context = viewGroup.getContext();
            context.getClass();
            FragmentAnim.AnimationOrAnimator animation = animationInfo.getAnimation(context);
            this.animator = animation != null ? animation.animator : null;
            final SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = animationInfo.operation;
            Fragment fragment = specialEffectsController$FragmentStateManagerOperation.fragment;
            final boolean z = specialEffectsController$FragmentStateManagerOperation.finalState == SpecialEffectsController$Operation$State.GONE;
            final View view = fragment.mView;
            viewGroup.startViewTransition(view);
            AnimatorSet animatorSet = this.animator;
            if (animatorSet != null) {
                animatorEffect = this;
                animatorSet.addListener(new AnimatorListenerAdapter() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$AnimatorEffect$onStart$1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        viewGroup.endViewTransition(view);
                        if (z || specialEffectsController$FragmentStateManagerOperation.finalState == SpecialEffectsController$Operation$State.GONE) {
                            SpecialEffectsController$Operation$State specialEffectsController$Operation$State = specialEffectsController$FragmentStateManagerOperation.finalState;
                            View view2 = view;
                            view2.getClass();
                            specialEffectsController$Operation$State.applyState(view2, viewGroup);
                        }
                        DefaultSpecialEffectsController.AnimatorEffect animatorEffect2 = animatorEffect;
                        animatorEffect2.animatorInfo.operation.completeEffect(animatorEffect2);
                        if (FragmentManagerImpl.isLoggingEnabled(2)) {
                            Objects.toString(specialEffectsController$FragmentStateManagerOperation);
                        }
                    }
                });
            } else {
                animatorEffect = this;
            }
            AnimatorSet animatorSet2 = animatorEffect.animator;
            if (animatorSet2 != null) {
                animatorSet2.setTarget(view);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class SpecialEffectsInfo {
        public final SpecialEffectsController$FragmentStateManagerOperation operation;

        public SpecialEffectsInfo(SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation) {
            this.operation = specialEffectsController$FragmentStateManagerOperation;
        }

        public final boolean isVisibilityUnchanged() {
            SpecialEffectsController$Operation$State specialEffectsController$Operation$StateAsOperationState;
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = this.operation;
            View view = specialEffectsController$FragmentStateManagerOperation.fragment.mView;
            if (view != null) {
                SpecialEffectsController$Operation$State.Companion.getClass();
                specialEffectsController$Operation$StateAsOperationState = SpecialEffectsController$Operation$State.Companion.asOperationState(view);
            } else {
                specialEffectsController$Operation$StateAsOperationState = null;
            }
            SpecialEffectsController$Operation$State specialEffectsController$Operation$State = specialEffectsController$FragmentStateManagerOperation.finalState;
            if (specialEffectsController$Operation$StateAsOperationState == specialEffectsController$Operation$State) {
                return true;
            }
            SpecialEffectsController$Operation$State specialEffectsController$Operation$State2 = SpecialEffectsController$Operation$State.VISIBLE;
            return (specialEffectsController$Operation$StateAsOperationState == specialEffectsController$Operation$State2 || specialEffectsController$Operation$State == specialEffectsController$Operation$State2) ? false : true;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TransitionInfo extends SpecialEffectsInfo {
    }

    public static boolean isOperationSeekable(List list) {
        boolean z;
        Iterator it = list.iterator();
        loop0: while (true) {
            z = true;
            while (it.hasNext()) {
                SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = (SpecialEffectsController$FragmentStateManagerOperation) it.next();
                if (!specialEffectsController$FragmentStateManagerOperation.effects.isEmpty()) {
                    List<SpecialEffectsController$Effect> list2 = specialEffectsController$FragmentStateManagerOperation.effects;
                    if (list2 == null || !list2.isEmpty()) {
                        for (SpecialEffectsController$Effect specialEffectsController$Effect : list2) {
                            specialEffectsController$Effect.getClass();
                            if (!(specialEffectsController$Effect instanceof AnimatorEffect)) {
                                break;
                            }
                        }
                    }
                }
                z = false;
            }
            break loop0;
        }
        if (z) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(((SpecialEffectsController$FragmentStateManagerOperation) it2.next()).effects, arrayList);
            }
            if (!arrayList.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public final void applyContainerChangesToOperation$fragment_release(SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation) {
        if (specialEffectsController$FragmentStateManagerOperation.isAwaitingContainerChanges) {
            specialEffectsController$FragmentStateManagerOperation.finalState.applyState(specialEffectsController$FragmentStateManagerOperation.fragment.requireView(), this.container);
            specialEffectsController$FragmentStateManagerOperation.isAwaitingContainerChanges = false;
        }
    }

    public final void collectEffects(List list, boolean z) {
        Object obj;
        Object next;
        int i;
        Iterator it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = (SpecialEffectsController$FragmentStateManagerOperation) next;
            SpecialEffectsController$Operation$State.Companion companion = SpecialEffectsController$Operation$State.Companion;
            View view = specialEffectsController$FragmentStateManagerOperation.fragment.mView;
            companion.getClass();
            SpecialEffectsController$Operation$State specialEffectsController$Operation$StateAsOperationState = SpecialEffectsController$Operation$State.Companion.asOperationState(view);
            SpecialEffectsController$Operation$State specialEffectsController$Operation$State = SpecialEffectsController$Operation$State.VISIBLE;
            if (specialEffectsController$Operation$StateAsOperationState == specialEffectsController$Operation$State && specialEffectsController$FragmentStateManagerOperation.finalState != specialEffectsController$Operation$State) {
                break;
            }
        }
        SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation2 = (SpecialEffectsController$FragmentStateManagerOperation) next;
        ListIterator listIterator = list.listIterator(((ArrayList) list).size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            Object objPrevious = listIterator.previous();
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation3 = (SpecialEffectsController$FragmentStateManagerOperation) objPrevious;
            SpecialEffectsController$Operation$State.Companion companion2 = SpecialEffectsController$Operation$State.Companion;
            View view2 = specialEffectsController$FragmentStateManagerOperation3.fragment.mView;
            companion2.getClass();
            SpecialEffectsController$Operation$State specialEffectsController$Operation$StateAsOperationState2 = SpecialEffectsController$Operation$State.Companion.asOperationState(view2);
            SpecialEffectsController$Operation$State specialEffectsController$Operation$State2 = SpecialEffectsController$Operation$State.VISIBLE;
            if (specialEffectsController$Operation$StateAsOperationState2 != specialEffectsController$Operation$State2 && specialEffectsController$FragmentStateManagerOperation3.finalState == specialEffectsController$Operation$State2) {
                obj = objPrevious;
                break;
            }
        }
        SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation4 = (SpecialEffectsController$FragmentStateManagerOperation) obj;
        if (FragmentManagerImpl.isLoggingEnabled(2)) {
            Objects.toString(specialEffectsController$FragmentStateManagerOperation2);
            Objects.toString(specialEffectsController$FragmentStateManagerOperation4);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Fragment fragment = ((SpecialEffectsController$FragmentStateManagerOperation) CollectionsKt.last(list)).fragment;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Fragment.AnimationInfo animationInfo = ((SpecialEffectsController$FragmentStateManagerOperation) it2.next()).fragment.mAnimationInfo;
            Fragment.AnimationInfo animationInfo2 = fragment.mAnimationInfo;
            animationInfo.mEnterAnim = animationInfo2.mEnterAnim;
            animationInfo.mExitAnim = animationInfo2.mExitAnim;
            animationInfo.mPopEnterAnim = animationInfo2.mPopEnterAnim;
            animationInfo.mPopExitAnim = animationInfo2.mPopExitAnim;
        }
        Iterator it3 = list.iterator();
        while (true) {
            i = 0;
            if (!it3.hasNext()) {
                break;
            }
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation5 = (SpecialEffectsController$FragmentStateManagerOperation) it3.next();
            AnimationInfo animationInfo3 = new AnimationInfo(specialEffectsController$FragmentStateManagerOperation5);
            animationInfo3.isPop = z;
            VarHandle.storeStoreFence();
            arrayList.add(animationInfo3);
            if (!z ? specialEffectsController$FragmentStateManagerOperation5 == specialEffectsController$FragmentStateManagerOperation4 : specialEffectsController$FragmentStateManagerOperation5 == specialEffectsController$FragmentStateManagerOperation2) {
                i = 1;
            }
            TransitionInfo transitionInfo = new TransitionInfo(specialEffectsController$FragmentStateManagerOperation5);
            SpecialEffectsController$Operation$State specialEffectsController$Operation$State3 = specialEffectsController$FragmentStateManagerOperation5.finalState;
            Fragment fragment2 = specialEffectsController$FragmentStateManagerOperation5.fragment;
            SpecialEffectsController$Operation$State specialEffectsController$Operation$State4 = SpecialEffectsController$Operation$State.VISIBLE;
            if (specialEffectsController$Operation$State3 == specialEffectsController$Operation$State4) {
                if (z) {
                    Fragment.AnimationInfo animationInfo4 = fragment2.mAnimationInfo;
                } else {
                    fragment2.getClass();
                }
            } else if (z) {
                Fragment.AnimationInfo animationInfo5 = fragment2.mAnimationInfo;
            } else {
                fragment2.getClass();
            }
            if (specialEffectsController$FragmentStateManagerOperation5.finalState == specialEffectsController$Operation$State4) {
                if (z) {
                    Fragment.AnimationInfo animationInfo6 = fragment2.mAnimationInfo;
                } else {
                    Fragment.AnimationInfo animationInfo7 = fragment2.mAnimationInfo;
                }
            }
            if (i != 0) {
                if (z) {
                    Fragment.AnimationInfo animationInfo8 = fragment2.mAnimationInfo;
                } else {
                    fragment2.getClass();
                }
            }
            VarHandle.storeStoreFence();
            arrayList2.add(transitionInfo);
            DefaultSpecialEffectsController$$ExternalSyntheticLambda0 defaultSpecialEffectsController$$ExternalSyntheticLambda0 = new DefaultSpecialEffectsController$$ExternalSyntheticLambda0();
            defaultSpecialEffectsController$$ExternalSyntheticLambda0.f$0 = this;
            defaultSpecialEffectsController$$ExternalSyntheticLambda0.f$1 = specialEffectsController$FragmentStateManagerOperation5;
            VarHandle.storeStoreFence();
            specialEffectsController$FragmentStateManagerOperation5.completionListeners.add(defaultSpecialEffectsController$$ExternalSyntheticLambda0);
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            if (!((TransitionInfo) obj2).isVisibilityUnchanged()) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj3 = arrayList3.get(i3);
            i3++;
            ((TransitionInfo) obj3).getClass();
        }
        int size3 = arrayList4.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj4 = arrayList4.get(i4);
            i4++;
            ((TransitionInfo) obj4).getClass();
        }
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        int size4 = arrayList.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj5 = arrayList.get(i5);
            i5++;
            CollectionsKt__MutableCollectionsKt.addAll(((AnimationInfo) obj5).operation.effects, arrayList6);
        }
        boolean zIsEmpty = arrayList6.isEmpty();
        int size5 = arrayList.size();
        boolean z2 = false;
        int i6 = 0;
        while (i6 < size5) {
            Object obj6 = arrayList.get(i6);
            i6++;
            AnimationInfo animationInfo9 = (AnimationInfo) obj6;
            Context context = this.container.getContext();
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation6 = animationInfo9.operation;
            context.getClass();
            FragmentAnim.AnimationOrAnimator animation = animationInfo9.getAnimation(context);
            if (animation != null) {
                if (animation.animator == null) {
                    arrayList5.add(animationInfo9);
                } else {
                    Fragment fragment3 = specialEffectsController$FragmentStateManagerOperation6.fragment;
                    if (specialEffectsController$FragmentStateManagerOperation6.effects.isEmpty()) {
                        if (specialEffectsController$FragmentStateManagerOperation6.finalState == SpecialEffectsController$Operation$State.GONE) {
                            specialEffectsController$FragmentStateManagerOperation6.isAwaitingContainerChanges = false;
                        }
                        AnimatorEffect animatorEffect = new AnimatorEffect();
                        animatorEffect.animatorInfo = animationInfo9;
                        VarHandle.storeStoreFence();
                        specialEffectsController$FragmentStateManagerOperation6._effects.add(animatorEffect);
                        z2 = true;
                    } else if (FragmentManagerImpl.isLoggingEnabled(2)) {
                        Objects.toString(fragment3);
                    }
                }
            }
        }
        int size6 = arrayList5.size();
        while (i < size6) {
            Object obj7 = arrayList5.get(i);
            i++;
            AnimationInfo animationInfo10 = (AnimationInfo) obj7;
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation7 = animationInfo10.operation;
            Fragment fragment4 = specialEffectsController$FragmentStateManagerOperation7.fragment;
            if (zIsEmpty) {
                if (!z2) {
                    AnimationEffect animationEffect = new AnimationEffect();
                    animationEffect.animationInfo = animationInfo10;
                    VarHandle.storeStoreFence();
                    specialEffectsController$FragmentStateManagerOperation7._effects.add(animationEffect);
                } else if (FragmentManagerImpl.isLoggingEnabled(2)) {
                    Objects.toString(fragment4);
                }
            } else if (FragmentManagerImpl.isLoggingEnabled(2)) {
                Objects.toString(fragment4);
            }
        }
    }

    public final void commitEffects$fragment_release(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(((SpecialEffectsController$FragmentStateManagerOperation) it.next()).effects, arrayList);
        }
        List list2 = CollectionsKt.toList(CollectionsKt.toSet(arrayList));
        int size = list2.size();
        for (int i = 0; i < size; i++) {
            ((SpecialEffectsController$Effect) list2.get(i)).onCommit(this.container);
        }
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            applyContainerChangesToOperation$fragment_release((SpecialEffectsController$FragmentStateManagerOperation) list.get(i2));
        }
        List list3 = CollectionsKt.toList(list);
        int size3 = list3.size();
        for (int i3 = 0; i3 < size3; i3++) {
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = (SpecialEffectsController$FragmentStateManagerOperation) list3.get(i3);
            if (specialEffectsController$FragmentStateManagerOperation.effects.isEmpty()) {
                specialEffectsController$FragmentStateManagerOperation.complete$fragment_release();
            }
        }
    }

    public final void enqueue(SpecialEffectsController$Operation$State specialEffectsController$Operation$State, SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact, FragmentStateManager fragmentStateManager) {
        synchronized (this.pendingOperations) {
            try {
                SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperationFindPendingOperation = findPendingOperation(fragmentStateManager.mFragment);
                if (specialEffectsController$FragmentStateManagerOperationFindPendingOperation == null) {
                    Fragment fragment = fragmentStateManager.mFragment;
                    specialEffectsController$FragmentStateManagerOperationFindPendingOperation = (fragment.mTransitioning || fragment.mRemoving) ? findRunningOperation(fragment) : null;
                }
                if (specialEffectsController$FragmentStateManagerOperationFindPendingOperation != null) {
                    specialEffectsController$FragmentStateManagerOperationFindPendingOperation.mergeWith(specialEffectsController$Operation$State, specialEffectsController$Operation$LifecycleImpact);
                    return;
                }
                SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = new SpecialEffectsController$FragmentStateManagerOperation(specialEffectsController$Operation$State, specialEffectsController$Operation$LifecycleImpact, fragmentStateManager);
                this.pendingOperations.add(specialEffectsController$FragmentStateManagerOperation);
                SpecialEffectsController$$ExternalSyntheticLambda0 specialEffectsController$$ExternalSyntheticLambda0 = new SpecialEffectsController$$ExternalSyntheticLambda0(0);
                specialEffectsController$$ExternalSyntheticLambda0.f$0 = this;
                specialEffectsController$$ExternalSyntheticLambda0.f$1 = specialEffectsController$FragmentStateManagerOperation;
                VarHandle.storeStoreFence();
                specialEffectsController$FragmentStateManagerOperation.completionListeners.add(specialEffectsController$$ExternalSyntheticLambda0);
                SpecialEffectsController$$ExternalSyntheticLambda0 specialEffectsController$$ExternalSyntheticLambda02 = new SpecialEffectsController$$ExternalSyntheticLambda0(1);
                specialEffectsController$$ExternalSyntheticLambda02.f$0 = this;
                specialEffectsController$$ExternalSyntheticLambda02.f$1 = specialEffectsController$FragmentStateManagerOperation;
                VarHandle.storeStoreFence();
                specialEffectsController$FragmentStateManagerOperation.completionListeners.add(specialEffectsController$$ExternalSyntheticLambda02);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void executePendingOperations() {
        boolean z;
        if (this.isContainerPostponed) {
            return;
        }
        if (!this.container.isAttachedToWindow()) {
            forceCompleteAllOperations();
            this.operationDirectionIsPop = false;
            return;
        }
        synchronized (this.pendingOperations) {
            try {
                ArrayList arrayList = new ArrayList(this.runningOperations);
                this.runningOperations.clear();
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    z = true;
                    if (i >= size) {
                        break;
                    }
                    Object obj = arrayList.get(i);
                    i++;
                    SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = (SpecialEffectsController$FragmentStateManagerOperation) obj;
                    if (this.pendingOperations.isEmpty() || !specialEffectsController$FragmentStateManagerOperation.fragment.mTransitioning) {
                        z = false;
                    }
                    specialEffectsController$FragmentStateManagerOperation.isSeeking = z;
                }
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation2 = (SpecialEffectsController$FragmentStateManagerOperation) obj2;
                    if (this.runningNonSeekableTransition) {
                        if (FragmentManagerImpl.isLoggingEnabled(2)) {
                            Objects.toString(specialEffectsController$FragmentStateManagerOperation2);
                        }
                        specialEffectsController$FragmentStateManagerOperation2.complete$fragment_release();
                    } else {
                        if (FragmentManagerImpl.isLoggingEnabled(2)) {
                            Objects.toString(specialEffectsController$FragmentStateManagerOperation2);
                        }
                        specialEffectsController$FragmentStateManagerOperation2.cancel(this.container);
                    }
                    this.runningNonSeekableTransition = false;
                    if (!specialEffectsController$FragmentStateManagerOperation2.isComplete) {
                        this.runningOperations.add(specialEffectsController$FragmentStateManagerOperation2);
                    }
                }
                if (!this.pendingOperations.isEmpty()) {
                    updateFinalState();
                    ArrayList arrayList2 = new ArrayList(this.pendingOperations);
                    if (arrayList2.isEmpty()) {
                        return;
                    }
                    this.pendingOperations.clear();
                    this.runningOperations.addAll(arrayList2);
                    collectEffects(arrayList2, this.operationDirectionIsPop);
                    boolean zIsOperationSeekable = isOperationSeekable(arrayList2);
                    int size3 = arrayList2.size();
                    int i3 = 0;
                    boolean z2 = true;
                    while (i3 < size3) {
                        Object obj3 = arrayList2.get(i3);
                        i3++;
                        if (!((SpecialEffectsController$FragmentStateManagerOperation) obj3).fragment.mTransitioning) {
                            z2 = false;
                        }
                    }
                    if (!z2 || zIsOperationSeekable) {
                        z = false;
                    }
                    this.runningNonSeekableTransition = z;
                    if (!z2) {
                        processStart(arrayList2);
                        commitEffects$fragment_release(arrayList2);
                    } else if (zIsOperationSeekable) {
                        processStart(arrayList2);
                        int size4 = arrayList2.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            applyContainerChangesToOperation$fragment_release((SpecialEffectsController$FragmentStateManagerOperation) arrayList2.get(i4));
                        }
                    }
                    this.operationDirectionIsPop = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final SpecialEffectsController$FragmentStateManagerOperation findPendingOperation(Fragment fragment) {
        Object next;
        Iterator it = this.pendingOperations.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = (SpecialEffectsController$FragmentStateManagerOperation) next;
            if (Intrinsics.areEqual(specialEffectsController$FragmentStateManagerOperation.fragment, fragment) && !specialEffectsController$FragmentStateManagerOperation.isCanceled) {
                break;
            }
        }
        return (SpecialEffectsController$FragmentStateManagerOperation) next;
    }

    public final SpecialEffectsController$FragmentStateManagerOperation findRunningOperation(Fragment fragment) {
        Object next;
        Iterator it = this.runningOperations.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = (SpecialEffectsController$FragmentStateManagerOperation) next;
            if (Intrinsics.areEqual(specialEffectsController$FragmentStateManagerOperation.fragment, fragment) && !specialEffectsController$FragmentStateManagerOperation.isCanceled) {
                break;
            }
        }
        return (SpecialEffectsController$FragmentStateManagerOperation) next;
    }

    public final void forceCompleteAllOperations() {
        boolean zIsAttachedToWindow = this.container.isAttachedToWindow();
        synchronized (this.pendingOperations) {
            try {
                updateFinalState();
                processStart(this.pendingOperations);
                ArrayList arrayList = new ArrayList(this.runningOperations);
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((SpecialEffectsController$FragmentStateManagerOperation) obj).isSeeking = false;
                }
                int size2 = arrayList.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = (SpecialEffectsController$FragmentStateManagerOperation) obj2;
                    if (FragmentManagerImpl.isLoggingEnabled(2)) {
                        if (!zIsAttachedToWindow) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("Container ");
                            sb.append(this.container);
                            sb.append(" is not attached to window. ");
                        }
                        Objects.toString(specialEffectsController$FragmentStateManagerOperation);
                    }
                    specialEffectsController$FragmentStateManagerOperation.cancel(this.container);
                }
                ArrayList arrayList2 = new ArrayList(this.pendingOperations);
                int size3 = arrayList2.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj3 = arrayList2.get(i4);
                    i4++;
                    ((SpecialEffectsController$FragmentStateManagerOperation) obj3).isSeeking = false;
                }
                int size4 = arrayList2.size();
                while (i < size4) {
                    Object obj4 = arrayList2.get(i);
                    i++;
                    SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation2 = (SpecialEffectsController$FragmentStateManagerOperation) obj4;
                    if (FragmentManagerImpl.isLoggingEnabled(2)) {
                        if (!zIsAttachedToWindow) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Container ");
                            sb2.append(this.container);
                            sb2.append(" is not attached to window. ");
                        }
                        Objects.toString(specialEffectsController$FragmentStateManagerOperation2);
                    }
                    specialEffectsController$FragmentStateManagerOperation2.cancel(this.container);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void processStart(List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = (SpecialEffectsController$FragmentStateManagerOperation) list.get(i);
            FragmentStateManager fragmentStateManager = specialEffectsController$FragmentStateManagerOperation.fragmentStateManager;
            if (!specialEffectsController$FragmentStateManagerOperation.isStarted) {
                specialEffectsController$FragmentStateManagerOperation.isStarted = true;
                SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact = specialEffectsController$FragmentStateManagerOperation.lifecycleImpact;
                if (specialEffectsController$Operation$LifecycleImpact == SpecialEffectsController$Operation$LifecycleImpact.ADDING) {
                    Fragment fragment = fragmentStateManager.mFragment;
                    View viewFindFocus = fragment.mView.findFocus();
                    if (viewFindFocus != null) {
                        fragment.ensureAnimationInfo().mFocusedView = viewFindFocus;
                        if (FragmentManagerImpl.isLoggingEnabled(2)) {
                            viewFindFocus.toString();
                            fragment.toString();
                        }
                    }
                    View viewRequireView = specialEffectsController$FragmentStateManagerOperation.fragment.requireView();
                    if (viewRequireView.getParent() == null) {
                        if (FragmentManagerImpl.isLoggingEnabled(2)) {
                            fragment.toString();
                            viewRequireView.toString();
                        }
                        fragmentStateManager.addViewToContainer();
                        viewRequireView.setAlpha(0.0f);
                    }
                    if (viewRequireView.getAlpha() == 0.0f && viewRequireView.getVisibility() == 0) {
                        if (FragmentManagerImpl.isLoggingEnabled(2)) {
                            viewRequireView.toString();
                        }
                        viewRequireView.setVisibility(4);
                    }
                    Fragment.AnimationInfo animationInfo = fragment.mAnimationInfo;
                    viewRequireView.setAlpha(animationInfo == null ? 1.0f : animationInfo.mPostOnViewCreatedAlpha);
                    FragmentManagerImpl.isLoggingEnabled(2);
                } else if (specialEffectsController$Operation$LifecycleImpact == SpecialEffectsController$Operation$LifecycleImpact.REMOVING) {
                    Fragment fragment2 = fragmentStateManager.mFragment;
                    View viewRequireView2 = fragment2.requireView();
                    if (FragmentManagerImpl.isLoggingEnabled(2)) {
                        Objects.toString(viewRequireView2.findFocus());
                        viewRequireView2.toString();
                        fragment2.toString();
                    }
                    viewRequireView2.clearFocus();
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(((SpecialEffectsController$FragmentStateManagerOperation) it.next()).effects, arrayList);
        }
        List list2 = CollectionsKt.toList(CollectionsKt.toSet(arrayList));
        int size2 = list2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            SpecialEffectsController$Effect specialEffectsController$Effect = (SpecialEffectsController$Effect) list2.get(i2);
            ViewGroup viewGroup = this.container;
            if (!specialEffectsController$Effect.isStarted) {
                specialEffectsController$Effect.onStart(viewGroup);
            }
            specialEffectsController$Effect.isStarted = true;
        }
    }

    public final void updateFinalState() {
        for (SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation : this.pendingOperations) {
            if (specialEffectsController$FragmentStateManagerOperation.lifecycleImpact == SpecialEffectsController$Operation$LifecycleImpact.ADDING) {
                View viewRequireView = specialEffectsController$FragmentStateManagerOperation.fragment.requireView();
                SpecialEffectsController$Operation$State.Companion companion = SpecialEffectsController$Operation$State.Companion;
                int visibility = viewRequireView.getVisibility();
                companion.getClass();
                specialEffectsController$FragmentStateManagerOperation.mergeWith(SpecialEffectsController$Operation$State.Companion.from(visibility), SpecialEffectsController$Operation$LifecycleImpact.NONE);
            }
        }
    }
}
