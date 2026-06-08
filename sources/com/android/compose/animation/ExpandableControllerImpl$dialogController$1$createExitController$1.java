package com.android.compose.animation;

import android.view.View;
import android.view.ViewGroup;
import android.window.WindowAnimationState;
import com.android.compose.animation.ExpandableControllerImpl;
import com.android.systemui.animation.TransitionAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ExpandableControllerImpl$dialogController$1$createExitController$1 implements TransitionAnimator.Controller {
    public /* synthetic */ ExpandableControllerImpl.AnonymousClass1 $$delegate_0;
    public /* synthetic */ ExpandableControllerImpl.AnonymousClass1 $delegate;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExpandableControllerImpl this$0;

    public /* synthetic */ ExpandableControllerImpl$dialogController$1$createExitController$1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final TransitionAnimator.State createAnimatorState() {
        switch (this.$r8$classId) {
        }
        return this.$$delegate_0.createAnimatorState();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final View getOpeningWindowSyncView() {
        switch (this.$r8$classId) {
        }
        return null;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final ViewGroup getTransitionContainer() {
        int i = this.$r8$classId;
        ExpandableControllerImpl.AnonymousClass1 anonymousClass1 = this.$$delegate_0;
        switch (i) {
        }
        return anonymousClass1.transitionContainer;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final WindowAnimationState getWindowAnimatorState() {
        switch (this.$r8$classId) {
        }
        return null;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isLaunching() {
        int i = this.$r8$classId;
        ExpandableControllerImpl.AnonymousClass1 anonymousClass1 = this.$$delegate_0;
        switch (i) {
        }
        return anonymousClass1.isLaunching;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationEnd(boolean z) {
        switch (this.$r8$classId) {
            case 0:
                this.$delegate.onTransitionAnimationEnd(z);
                this.this$0.isDialogShowing$delegate.setValue(Boolean.FALSE);
                break;
            default:
                this.$delegate.onTransitionAnimationEnd(z);
                this.this$0.isDialogShowing$delegate.setValue(Boolean.TRUE);
                break;
        }
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
        switch (this.$r8$classId) {
            case 0:
                this.$$delegate_0.onTransitionAnimationProgress(state, f, f2);
                break;
            default:
                this.$$delegate_0.onTransitionAnimationProgress(state, f, f2);
                break;
        }
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationStart(boolean z) {
        int i = this.$r8$classId;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void setTransitionContainer(ViewGroup viewGroup) {
        int i = this.$r8$classId;
        ExpandableControllerImpl.AnonymousClass1 anonymousClass1 = this.$$delegate_0;
        switch (i) {
            case 0:
                anonymousClass1.transitionContainer = viewGroup;
                break;
            default:
                anonymousClass1.transitionContainer = viewGroup;
                break;
        }
    }

    private final void onTransitionAnimationStart$com$android$compose$animation$ExpandableControllerImpl$dialogController$1$createExitController$1(boolean z) {
    }

    private final void onTransitionAnimationStart$com$android$compose$animation$ExpandableControllerImpl$dialogController$1$createTransitionController$1(boolean z) {
    }
}
