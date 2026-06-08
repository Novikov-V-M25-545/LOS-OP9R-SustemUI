package com.android.systemui.haptics.msdl.qs;

import android.view.ViewGroup;
import android.view.ViewRootImpl;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.haptics.msdl.qs.TileHapticsViewModel;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StateAwareExpandableKt$withStateAwareness$2 implements DialogTransitionAnimator.Controller {
    public /* synthetic */ DialogTransitionAnimator.Controller $$delegate_0;
    public /* synthetic */ DialogTransitionAnimator.Controller $delegate;
    public /* synthetic */ Function0 $onDialogDrawingEnd;
    public /* synthetic */ Function0 $onDialogDrawingStart;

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
        return this.$$delegate_0.getCuj();
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final Object getSourceIdentity() {
        return this.$$delegate_0.getSourceIdentity();
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final ViewRootImpl getViewRoot() {
        return this.$$delegate_0.getViewRoot();
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final void onExitAnimationCancelled() {
        this.$$delegate_0.onExitAnimationCancelled();
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final boolean shouldAnimateExit() {
        return this.$$delegate_0.shouldAnimateExit();
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final void startDrawingInOverlayOf(ViewGroup viewGroup) {
        ((TileHapticsViewModel.AnonymousClass1) this.$onDialogDrawingStart).invoke();
        this.$delegate.startDrawingInOverlayOf(viewGroup);
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final void stopDrawingInOverlay() {
        ((TileHapticsViewModel.AnonymousClass2) this.$onDialogDrawingEnd).invoke();
        this.$delegate.stopDrawingInOverlay();
    }
}
