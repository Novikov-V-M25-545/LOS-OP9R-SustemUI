package com.android.systemui.animation;

import android.util.Log;
import android.view.GhostView;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.window.WindowAnimationState;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ViewDialogTransitionAnimatorController implements DialogTransitionAnimator.Controller {
    public DialogCuj cuj;
    public View source;
    public Object sourceIdentity;

    /* JADX INFO: renamed from: com.android.systemui.animation.ViewDialogTransitionAnimatorController$createTransitionController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements TransitionAnimator.Controller {
        public /* synthetic */ GhostedViewTransitionAnimatorController $$delegate_0;
        public /* synthetic */ GhostedViewTransitionAnimatorController $delegate;
        public /* synthetic */ ViewDialogTransitionAnimatorController this$0;

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final TransitionAnimator.State createAnimatorState() {
            return this.$$delegate_0.createAnimatorState();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final View getOpeningWindowSyncView() {
            this.$$delegate_0.getClass();
            return null;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final ViewGroup getTransitionContainer() {
            return this.$$delegate_0.getTransitionContainer();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final WindowAnimationState getWindowAnimatorState() {
            this.$$delegate_0.getClass();
            return null;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isLaunching() {
            return this.$$delegate_0.isLaunching;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationEnd(boolean z) {
            this.$delegate.onTransitionAnimationEnd(z);
            ViewDialogTransitionAnimatorController viewDialogTransitionAnimatorController = this.this$0;
            View view = viewDialogTransitionAnimatorController.source;
            if (!(view instanceof LaunchableView)) {
                view.setVisibility(4);
            } else {
                ((LaunchableView) view).setShouldBlockVisibilityChanges(true);
                viewDialogTransitionAnimatorController.source.setTransitionVisibility(4);
            }
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
            this.$$delegate_0.onTransitionAnimationProgress(state, f, f2);
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationStart(boolean z) {
            GhostView.removeGhost(this.this$0.source);
            this.$delegate.onTransitionAnimationStart(z);
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void setTransitionContainer(ViewGroup viewGroup) {
            this.$$delegate_0.getClass();
        }
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final TransitionAnimator.Controller createExitController() {
        return new GhostedViewTransitionAnimatorController(this.source, null, null, null, false, 254);
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final TransitionAnimator.Controller createTransitionController() {
        GhostedViewTransitionAnimatorController ghostedViewTransitionAnimatorController = new GhostedViewTransitionAnimatorController(this.source, null, null, null, false, 254);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$delegate = ghostedViewTransitionAnimatorController;
        anonymousClass1.this$0 = this;
        anonymousClass1.$$delegate_0 = ghostedViewTransitionAnimatorController;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final DialogCuj getCuj() {
        return this.cuj;
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final Object getSourceIdentity() {
        return this.sourceIdentity;
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final ViewRootImpl getViewRoot() {
        return this.source.getViewRootImpl();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final void onExitAnimationCancelled() {
        View view = this.source;
        if (view instanceof LaunchableView) {
            ((LaunchableView) view).setShouldBlockVisibilityChanges(false);
        } else if (view.getVisibility() == 4) {
            this.source.setVisibility(0);
        }
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final boolean shouldAnimateExit() {
        if (this.source.getVisibility() == 4 && this.source.isAttachedToWindow()) {
            Object parent = this.source.getParent();
            View view = parent instanceof View ? (View) parent : null;
            if (view != null ? view.isShown() : true) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final void startDrawingInOverlayOf(ViewGroup viewGroup) {
        KeyEvent.Callback callback = this.source;
        LaunchableView launchableView = callback instanceof LaunchableView ? (LaunchableView) callback : null;
        if (launchableView != null) {
            launchableView.setShouldBlockVisibilityChanges(true);
        }
        if (!(this.source.getParent() instanceof ViewGroup)) {
            Log.w("ViewDialogTransitionAnimatorController", "source was detached right before drawing was moved to overlay");
            return;
        }
        try {
            GhostView.addGhost(this.source, viewGroup);
        } catch (Exception e) {
            Log.e("ViewDialogTransitionAnimatorController", "Failed to create ghostView", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final void stopDrawingInOverlay() {
        View view = this.source;
        if (view instanceof LaunchableView) {
            ((LaunchableView) view).setShouldBlockVisibilityChanges(false);
        } else {
            view.setVisibility(0);
        }
    }
}
