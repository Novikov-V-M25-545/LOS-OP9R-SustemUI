package com.android.compose.animation;

import android.content.ComponentName;
import android.view.View;
import android.view.ViewGroup;
import android.window.WindowAnimationState;
import com.android.compose.animation.ExpandableControllerImpl;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ExpandableControllerImpl$activityController$1 implements ActivityTransitionAnimator.Controller, TransitionAnimator.Controller {
    public /* synthetic */ ExpandableControllerImpl.AnonymousClass1 $$delegate_0;
    public /* synthetic */ ExpandableControllerImpl.AnonymousClass1 $delegate;
    public /* synthetic */ Integer $launchCujType;
    public /* synthetic */ Integer $returnCujType;
    public /* synthetic */ ExpandableControllerImpl this$0;
    public ActivityTransitionAnimator.TransitionCookie transitionCookie;

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final TransitionAnimator.State createAnimatorState() {
        return this.$$delegate_0.createAnimatorState();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final ComponentName getComponent() {
        return null;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final View getOpeningWindowSyncView() {
        return null;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final ViewGroup getTransitionContainer() {
        return this.$$delegate_0.transitionContainer;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final ActivityTransitionAnimator.TransitionCookie getTransitionCookie() {
        return this.transitionCookie;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final WindowAnimationState getWindowAnimatorState() {
        return null;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isLaunching() {
        return this.$$delegate_0.isLaunching;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationEnd(boolean z) {
        Integer num = this.$$delegate_0.isLaunching ? this.$launchCujType : this.$returnCujType;
        if (num != null) {
            InteractionJankMonitor.getInstance().end(num.intValue());
        }
        this.$delegate.onTransitionAnimationEnd(z);
        this.this$0.overlay$delegate.setValue(null);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
        this.$$delegate_0.onTransitionAnimationProgress(state, f, f2);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationStart(boolean z) {
        ExpandableControllerImpl expandableControllerImpl = this.this$0;
        ExpandableControllerImpl.AnonymousClass1 anonymousClass1 = this.$$delegate_0;
        expandableControllerImpl.overlay$delegate.setValue(anonymousClass1.transitionContainer.getOverlay());
        Integer num = anonymousClass1.isLaunching ? this.$launchCujType : this.$returnCujType;
        if (num != null) {
            InteractionJankMonitor.getInstance().begin(expandableControllerImpl.composeViewRoot, num.intValue());
        }
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void setTransitionContainer(ViewGroup viewGroup) {
        this.$$delegate_0.transitionContainer = viewGroup;
    }
}
