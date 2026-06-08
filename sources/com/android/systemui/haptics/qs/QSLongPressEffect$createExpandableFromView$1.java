package com.android.systemui.haptics.qs;

import android.util.Log;
import android.view.ViewGroup;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.GhostedViewTransitionAnimatorController;
import com.android.systemui.animation.ViewDialogTransitionAnimatorController;
import com.android.systemui.qs.tileimpl.QSTileViewImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class QSLongPressEffect$createExpandableFromView$1 implements Expandable {
    public /* synthetic */ QSTileViewImpl $view;
    public /* synthetic */ QSLongPressEffect this$0;

    @Override // com.android.systemui.animation.Expandable
    public final ActivityTransitionAnimator.Controller activityTransitionController(Integer num, ActivityTransitionAnimator.TransitionCookie transitionCookie, Integer num2, boolean z) {
        GhostedViewTransitionAnimatorController ghostedViewTransitionAnimatorController;
        QSTileViewImpl qSTileViewImpl = this.$view;
        if (qSTileViewImpl.getParent() instanceof ViewGroup) {
            ghostedViewTransitionAnimatorController = new GhostedViewTransitionAnimatorController(qSTileViewImpl, num, transitionCookie, num2, z, 192);
        } else {
            Log.e("ActivityTransitionAnimator", "Skipping animation as view " + qSTileViewImpl + " is not attached to a ViewGroup", new Exception());
            ghostedViewTransitionAnimatorController = null;
        }
        if (ghostedViewTransitionAnimatorController != null) {
            return this.this$0.createTransitionControllerDelegate(ghostedViewTransitionAnimatorController);
        }
        return null;
    }

    @Override // com.android.systemui.animation.Expandable
    public final DialogTransitionAnimator.Controller dialogTransitionController(DialogCuj dialogCuj) {
        QSTileViewImpl qSTileViewImpl = this.$view;
        if (!(qSTileViewImpl.getParent() instanceof ViewGroup)) {
            Log.e("DialogTransitionAnimator", "Skipping animation as view " + qSTileViewImpl + " is not attached to a ViewGroup", new Exception());
            return null;
        }
        ViewDialogTransitionAnimatorController viewDialogTransitionAnimatorController = new ViewDialogTransitionAnimatorController();
        viewDialogTransitionAnimatorController.source = qSTileViewImpl;
        viewDialogTransitionAnimatorController.cuj = dialogCuj;
        viewDialogTransitionAnimatorController.sourceIdentity = qSTileViewImpl;
        VarHandle.storeStoreFence();
        return viewDialogTransitionAnimatorController;
    }
}
