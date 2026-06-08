package com.android.compose.animation;

import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
import android.view.ViewRootImpl;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.android.compose.animation.ExpandableControllerImpl;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ExpandableControllerImpl$dialogController$1 implements DialogTransitionAnimator.Controller {
    public DialogCuj cuj;
    public ExpandableControllerImpl sourceIdentity;
    public /* synthetic */ ExpandableControllerImpl this$0;
    public ViewRootImpl viewRoot;

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final TransitionAnimator.Controller createExitController() {
        ExpandableControllerImpl expandableControllerImpl = this.this$0;
        ExpandableControllerImpl.AnonymousClass1 anonymousClass1TransitionController = expandableControllerImpl.transitionController();
        ExpandableControllerImpl$dialogController$1$createExitController$1 expandableControllerImpl$dialogController$1$createExitController$1 = new ExpandableControllerImpl$dialogController$1$createExitController$1(0);
        expandableControllerImpl$dialogController$1$createExitController$1.$delegate = anonymousClass1TransitionController;
        expandableControllerImpl$dialogController$1$createExitController$1.this$0 = expandableControllerImpl;
        expandableControllerImpl$dialogController$1$createExitController$1.$$delegate_0 = anonymousClass1TransitionController;
        VarHandle.storeStoreFence();
        return expandableControllerImpl$dialogController$1$createExitController$1;
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final TransitionAnimator.Controller createTransitionController() {
        ExpandableControllerImpl expandableControllerImpl = this.this$0;
        ExpandableControllerImpl.AnonymousClass1 anonymousClass1TransitionController = expandableControllerImpl.transitionController();
        ExpandableControllerImpl$dialogController$1$createExitController$1 expandableControllerImpl$dialogController$1$createExitController$1 = new ExpandableControllerImpl$dialogController$1$createExitController$1(1);
        expandableControllerImpl$dialogController$1$createExitController$1.$delegate = anonymousClass1TransitionController;
        expandableControllerImpl$dialogController$1$createExitController$1.this$0 = expandableControllerImpl;
        expandableControllerImpl$dialogController$1$createExitController$1.$$delegate_0 = anonymousClass1TransitionController;
        VarHandle.storeStoreFence();
        return expandableControllerImpl$dialogController$1$createExitController$1;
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
        return this.viewRoot;
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final void onExitAnimationCancelled() {
        this.this$0.isDialogShowing$delegate.setValue(Boolean.FALSE);
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final boolean shouldAnimateExit() {
        ExpandableControllerImpl expandableControllerImpl = this.this$0;
        return ((Boolean) expandableControllerImpl.isComposed.invoke()).booleanValue() && expandableControllerImpl.composeViewRoot.isAttachedToWindow() && expandableControllerImpl.composeViewRoot.isShown();
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final void startDrawingInOverlayOf(ViewGroup viewGroup) {
        ViewGroupOverlay overlay = viewGroup.getOverlay();
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.this$0.overlay$delegate;
        if (Intrinsics.areEqual(overlay, (ViewGroupOverlay) parcelableSnapshotMutableState.getValue())) {
            return;
        }
        parcelableSnapshotMutableState.setValue(overlay);
    }

    @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
    public final void stopDrawingInOverlay() {
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.this$0.overlay$delegate;
        if (((ViewGroupOverlay) parcelableSnapshotMutableState.getValue()) != null) {
            parcelableSnapshotMutableState.setValue(null);
        }
    }
}
