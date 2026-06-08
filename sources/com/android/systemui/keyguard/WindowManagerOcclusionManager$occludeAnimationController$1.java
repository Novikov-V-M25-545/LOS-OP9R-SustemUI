package com.android.systemui.keyguard;

import android.view.ViewGroup;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WindowManagerOcclusionManager$occludeAnimationController$1 implements ActivityTransitionAnimator.Controller {
    public /* synthetic */ WindowManagerOcclusionManager this$0;

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final TransitionAnimator.State createAnimatorState() {
        int width = getTransitionContainer().getWidth();
        int height = getTransitionContainer().getHeight();
        WindowManagerOcclusionManager windowManagerOcclusionManager = this.this$0;
        if (((Boolean) windowManagerOcclusionManager.keyguardOcclusionInteractor.showWhenLockedActivityLaunchedFromPowerGesture.$$delegate_0.getValue()).booleanValue()) {
            float f = width;
            float f2 = windowManagerOcclusionManager.powerButtonY;
            float f3 = (height / 3.0f) / 2.0f;
            float f4 = windowManagerOcclusionManager.windowCornerRadius;
            return new TransitionAnimator.State((int) (f2 - f3), (int) (f2 + f3), (int) (f - (f / 3.0f)), width, f4, f4);
        }
        float f5 = height;
        float f6 = f5 / 2.0f;
        float f7 = width;
        float f8 = f7 / 2.0f;
        float f9 = f5 - f6;
        float f10 = 2;
        float f11 = f7 - f8;
        float f12 = windowManagerOcclusionManager.windowCornerRadius;
        return new TransitionAnimator.State(((int) f9) / 2, (int) ((f9 / f10) + f6), ((int) f11) / 2, (int) ((f11 / f10) + f8), f12, f12);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final ViewGroup getTransitionContainer() {
        return (ViewGroup) ((StatusBarKeyguardViewManager) this.this$0.keyguardViewController.get()).getViewRootImpl().getView();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isLaunching() {
        return true;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void setTransitionContainer(ViewGroup viewGroup) {
    }
}
