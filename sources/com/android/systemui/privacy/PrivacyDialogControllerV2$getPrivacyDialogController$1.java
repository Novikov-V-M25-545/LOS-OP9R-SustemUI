package com.android.systemui.privacy;

import android.view.ViewGroup;
import android.view.ViewRootImpl;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.animation.ViewDialogTransitionAnimatorController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyDialogControllerV2$getPrivacyDialogController$1 implements DialogTransitionAnimator.Controller {
    public /* synthetic */ ViewDialogTransitionAnimatorController $$delegate_0;
    public /* synthetic */ OngoingPrivacyChip $source;

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final TransitionAnimator.Controller createExitController() {
        return this.$$delegate_0.createExitController();
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final TransitionAnimator.Controller createTransitionController() {
        return this.$$delegate_0.createTransitionController();
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final DialogCuj getCuj() {
        return this.$$delegate_0.cuj;
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final Object getSourceIdentity() {
        return this.$$delegate_0.sourceIdentity;
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final ViewRootImpl getViewRoot() {
        return this.$$delegate_0.source.getViewRootImpl();
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final void onExitAnimationCancelled() {
        this.$$delegate_0.onExitAnimationCancelled();
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final boolean shouldAnimateExit() {
        return this.$source.getVisibility() == 0;
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final void startDrawingInOverlayOf(ViewGroup viewGroup) {
        this.$$delegate_0.startDrawingInOverlayOf(viewGroup);
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final void stopDrawingInOverlay() {
        this.$$delegate_0.stopDrawingInOverlay();
    }
}
