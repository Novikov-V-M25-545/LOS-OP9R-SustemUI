package com.android.systemui.animation;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DialogTransitionAnimator;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Expandable$Companion$fromView$1 implements Expandable {
    public /* synthetic */ View $view;

    @Override // com.android.systemui.animation.Expandable
    public final ActivityTransitionAnimator.Controller activityTransitionController(Integer num, ActivityTransitionAnimator.TransitionCookie transitionCookie, Integer num2, boolean z) {
        View view = this.$view;
        if (!(view instanceof LaunchableView)) {
            throw new IllegalArgumentException("An ActivityTransitionAnimator.Controller was created from a View that does not implement LaunchableView. This can lead to subtle bugs where the visibility of the View we are launching from is not what we expected.");
        }
        if (view.getParent() instanceof ViewGroup) {
            return new GhostedViewTransitionAnimatorController(view, num, transitionCookie, num2, z, 192);
        }
        Log.e("ActivityTransitionAnimator", "Skipping animation as view " + view + " is not attached to a ViewGroup", new Exception());
        return null;
    }

    @Override // com.android.systemui.animation.Expandable
    public final DialogTransitionAnimator.Controller dialogTransitionController(DialogCuj dialogCuj) {
        View view = this.$view;
        if (!(view instanceof LaunchableView)) {
            throw new IllegalArgumentException("A DialogTransitionAnimator.Controller was created from a View that does not implement LaunchableView. This can lead to subtle bugs where the visibility of the View we are launching from is not what we expected.");
        }
        if (!(view.getParent() instanceof ViewGroup)) {
            Log.e("DialogTransitionAnimator", "Skipping animation as view " + view + " is not attached to a ViewGroup", new Exception());
            return null;
        }
        ViewDialogTransitionAnimatorController viewDialogTransitionAnimatorController = new ViewDialogTransitionAnimatorController();
        viewDialogTransitionAnimatorController.source = view;
        viewDialogTransitionAnimatorController.cuj = dialogCuj;
        viewDialogTransitionAnimatorController.sourceIdentity = view;
        VarHandle.storeStoreFence();
        return viewDialogTransitionAnimatorController;
    }
}
