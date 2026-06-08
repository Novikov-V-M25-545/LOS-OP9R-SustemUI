package com.android.systemui.unfold;

import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.ToAodFoldTransitionInteractor;
import com.android.systemui.shade.NotificationPanelView;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.util.concurrency.PendingTasksContainer;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FoldAodAnimationController$onScreenTurningOn$1 implements Runnable {
    public /* synthetic */ PendingTasksContainer.AnonymousClass1 $onReady;
    public /* synthetic */ FoldAodAnimationController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        FoldAodAnimationController foldAodAnimationController = this.this$0;
        if (foldAodAnimationController.shouldPlayAnimation) {
            if (foldAodAnimationController.isScrimOpaque) {
                this.$onReady.run();
            } else {
                foldAodAnimationController.pendingScrimReadyCallback = this.$onReady;
            }
        } else if (foldAodAnimationController.isFolded && !foldAodAnimationController.isFoldHandled && foldAodAnimationController.alwaysOnEnabled && ((Boolean) ((KeyguardInteractor) foldAodAnimationController.keyguardInteractor.get()).isDozing.$$delegate_0.getValue()).booleanValue()) {
            this.this$0.setAnimationState(true);
            NotificationPanelViewController.ShadeFoldAnimatorImpl shadeFoldAnimatorImpl = ((ToAodFoldTransitionInteractor) this.this$0.foldTransitionInteractor.get()).foldAnimator.this$0.parentAnimator;
            if (shadeFoldAnimatorImpl != null) {
                NotificationPanelViewController notificationPanelViewController = shadeFoldAnimatorImpl.this$0;
                NotificationPanelView notificationPanelView = notificationPanelViewController.mView;
                notificationPanelViewController.setDozing(true, false);
                notificationPanelView.setTranslationX(-notificationPanelView.getResources().getDimensionPixelSize(R.dimen.below_clock_padding_start));
                notificationPanelView.setAlpha(0.0f);
            }
            this.$onReady.run();
        } else {
            this.$onReady.run();
        }
        FoldAodAnimationController foldAodAnimationController2 = this.this$0;
        if (foldAodAnimationController2.isFolded) {
            foldAodAnimationController2.isFoldHandled = true;
        }
    }
}
