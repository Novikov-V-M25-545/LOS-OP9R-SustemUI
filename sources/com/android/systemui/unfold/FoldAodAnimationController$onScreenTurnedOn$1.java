package com.android.systemui.unfold;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewPropertyAnimator;
import com.android.app.animation.Interpolators;
import com.android.systemui.keyguard.domain.interactor.ToAodFoldTransitionInteractor;
import com.android.systemui.keyguard.domain.interactor.ToAodFoldTransitionInteractor$foldAnimator$1;
import com.android.systemui.keyguard.domain.interactor.ToAodFoldTransitionInteractor$foldAnimator$1$startFoldToAodAnimation$1$1;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.unfold.FoldAodAnimationController$onScreenTurnedOn$1;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FoldAodAnimationController$onScreenTurnedOn$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FoldAodAnimationController this$0;

    public /* synthetic */ FoldAodAnimationController$onScreenTurnedOn$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                FoldAodAnimationController foldAodAnimationController = this.this$0;
                if (foldAodAnimationController.shouldPlayAnimation) {
                    ExecutorImpl.ExecutionToken executionToken = foldAodAnimationController.cancelAnimation;
                    if (executionToken != null) {
                        executionToken.run();
                    }
                    FoldAodAnimationController foldAodAnimationController2 = this.this$0;
                    foldAodAnimationController2.cancelAnimation = foldAodAnimationController2.mainExecutor.executeDelayed(foldAodAnimationController2.startAnimationRunnable, 0L);
                    this.this$0.shouldPlayAnimation = false;
                }
                break;
            case 1:
                this.this$0.foldToAodLatencyTracker.this$0.latencyTracker.onActionEnd(18);
                break;
            case 2:
                this.this$0.setAnimationState(false);
                break;
            case 3:
                this.this$0.setAnimationState(false);
                break;
            default:
                ToAodFoldTransitionInteractor$foldAnimator$1 toAodFoldTransitionInteractor$foldAnimator$1 = ((ToAodFoldTransitionInteractor) this.this$0.foldTransitionInteractor.get()).foldAnimator;
                FoldAodAnimationController foldAodAnimationController3 = this.this$0;
                FoldAodAnimationController$onScreenTurnedOn$1 foldAodAnimationController$onScreenTurnedOn$1 = new FoldAodAnimationController$onScreenTurnedOn$1(1);
                foldAodAnimationController$onScreenTurnedOn$1.this$0 = foldAodAnimationController3;
                VarHandle.storeStoreFence();
                final FoldAodAnimationController$onScreenTurnedOn$1 foldAodAnimationController$onScreenTurnedOn$12 = new FoldAodAnimationController$onScreenTurnedOn$1(2);
                foldAodAnimationController$onScreenTurnedOn$12.this$0 = foldAodAnimationController3;
                VarHandle.storeStoreFence();
                final FoldAodAnimationController$onScreenTurnedOn$1 foldAodAnimationController$onScreenTurnedOn$13 = new FoldAodAnimationController$onScreenTurnedOn$1(3);
                foldAodAnimationController$onScreenTurnedOn$13.this$0 = foldAodAnimationController3;
                VarHandle.storeStoreFence();
                ToAodFoldTransitionInteractor toAodFoldTransitionInteractor = toAodFoldTransitionInteractor$foldAnimator$1.this$0;
                NotificationPanelViewController.ShadeFoldAnimatorImpl shadeFoldAnimatorImpl = toAodFoldTransitionInteractor.parentAnimator;
                if (shadeFoldAnimatorImpl != null) {
                    final ViewPropertyAnimator viewPropertyAnimatorAnimate = shadeFoldAnimatorImpl.this$0.mView.animate();
                    viewPropertyAnimatorAnimate.cancel();
                    ViewPropertyAnimator listener = viewPropertyAnimatorAnimate.translationX(0.0f).alpha(1.0f).setDuration(600L).setInterpolator(Interpolators.EMPHASIZED_DECELERATE).setListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.shade.NotificationPanelViewController.ShadeFoldAnimatorImpl.1
                        public final /* synthetic */ FoldAodAnimationController$onScreenTurnedOn$1 val$cancelAction;
                        public final /* synthetic */ FoldAodAnimationController$onScreenTurnedOn$1 val$endAction;
                        public final /* synthetic */ ViewPropertyAnimator val$viewAnimator;

                        public AnonymousClass1(final FoldAodAnimationController$onScreenTurnedOn$1 foldAodAnimationController$onScreenTurnedOn$132, final FoldAodAnimationController$onScreenTurnedOn$1 foldAodAnimationController$onScreenTurnedOn$122, final ViewPropertyAnimator viewPropertyAnimatorAnimate2) {
                            foldAodAnimationController$onScreenTurnedOn$1 = foldAodAnimationController$onScreenTurnedOn$132;
                            foldAodAnimationController$onScreenTurnedOn$1 = foldAodAnimationController$onScreenTurnedOn$122;
                            viewPropertyAnimator = viewPropertyAnimatorAnimate2;
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            foldAodAnimationController$onScreenTurnedOn$1.run();
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            foldAodAnimationController$onScreenTurnedOn$1.run();
                            viewPropertyAnimator.setListener(null);
                            viewPropertyAnimator.setUpdateListener(null);
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            this.val$startAction.run();
                        }
                    });
                    ToAodFoldTransitionInteractor$foldAnimator$1$startFoldToAodAnimation$1$1 toAodFoldTransitionInteractor$foldAnimator$1$startFoldToAodAnimation$1$1 = new ToAodFoldTransitionInteractor$foldAnimator$1$startFoldToAodAnimation$1$1();
                    toAodFoldTransitionInteractor$foldAnimator$1$startFoldToAodAnimation$1$1.this$0 = toAodFoldTransitionInteractor;
                    VarHandle.storeStoreFence();
                    listener.setUpdateListener(toAodFoldTransitionInteractor$foldAnimator$1$startFoldToAodAnimation$1$1).start();
                }
                break;
        }
    }
}
