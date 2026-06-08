package com.android.systemui.animation;

import android.view.ViewGroup;
import android.view.Window;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.animation.AnimatedDialog;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.animation.view.LaunchableFrameLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AnimatedDialog$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ AnimatedDialog$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                Window window = ((AnimatedDialog) obj).dialog.getWindow();
                window.getClass();
                return (ViewGroup) window.getDecorView();
            case 1:
                AnimatedDialog animatedDialog = (AnimatedDialog) obj;
                animatedDialog.isSourceDrawnInDialog = true;
                animatedDialog.maybeStartLaunchAnimation();
                return Unit.INSTANCE;
            case 2:
                AnimatedDialog animatedDialog2 = (AnimatedDialog) obj;
                animatedDialog2.isLaunching = false;
                AnimatedDialog.AnimatedBoundsLayoutListener animatedBoundsLayoutListener = animatedDialog2.backgroundLayoutListener;
                if (animatedDialog2.dismissRequested) {
                    animatedDialog2.dialog.dismiss();
                }
                if (animatedBoundsLayoutListener != null) {
                    ViewGroup viewGroup = animatedDialog2.dialogContentWithBackground;
                    viewGroup.getClass();
                    viewGroup.addOnLayoutChangeListener(animatedBoundsLayoutListener);
                }
                if (animatedDialog2.hasInstrumentedJank) {
                    InteractionJankMonitor interactionJankMonitor = animatedDialog2.interactionJankMonitor;
                    DialogCuj cuj = animatedDialog2.controller.getCuj();
                    cuj.getClass();
                    interactionJankMonitor.end(cuj.cujType);
                }
                LaunchableFrameLayout launchableFrameLayout = animatedDialog2.dialogTouchInterceptorView;
                if (launchableFrameLayout != null) {
                    launchableFrameLayout.setVisibility(8);
                }
                return Unit.INSTANCE;
            case 3:
                AnimatedDialog animatedDialog3 = (AnimatedDialog) obj;
                Window window2 = animatedDialog3.dialog.getWindow();
                if (window2 != null) {
                    window2.clearFlags(2);
                }
                Window window3 = animatedDialog3.dialog.getWindow();
                if (window3 != null) {
                    window3.addFlags(16);
                }
                return Unit.INSTANCE;
            default:
                return ((TransitionAnimator.Controller) obj).createAnimatorState();
        }
    }
}
