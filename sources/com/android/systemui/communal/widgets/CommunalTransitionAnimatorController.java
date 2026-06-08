package com.android.systemui.communal.widgets;

import com.android.systemui.animation.DelegateTransitionAnimatorController;
import com.android.systemui.animation.GhostedViewTransitionAnimatorController;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.shared.model.CommunalScenes;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalTransitionAnimatorController extends DelegateTransitionAnimatorController {
    public final CommunalSceneInteractor communalSceneInteractor;

    public CommunalTransitionAnimatorController(GhostedViewTransitionAnimatorController ghostedViewTransitionAnimatorController, CommunalSceneInteractor communalSceneInteractor) {
        super(ghostedViewTransitionAnimatorController);
        this.communalSceneInteractor = communalSceneInteractor;
    }

    @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void onIntentStarted(boolean z) {
        if (!z) {
            this.communalSceneInteractor.setIsLaunchingWidget(false);
        }
        this.delegate.onIntentStarted(z);
    }

    @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void onTransitionAnimationCancelled() {
        this.communalSceneInteractor.setIsLaunchingWidget(false);
        this.delegate.onTransitionAnimationCancelled();
    }

    @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationEnd(boolean z) {
        CommunalSceneInteractor communalSceneInteractor = this.communalSceneInteractor;
        communalSceneInteractor.setIsLaunchingWidget(false);
        this.delegate.onTransitionAnimationEnd(z);
        CommunalSceneInteractor.snapToScene$default(communalSceneInteractor, CommunalScenes.Blank, "CommunalTransitionAnimatorController", null, 12);
    }

    @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationStart(boolean z) {
        this.delegate.onTransitionAnimationStart(z);
    }
}
