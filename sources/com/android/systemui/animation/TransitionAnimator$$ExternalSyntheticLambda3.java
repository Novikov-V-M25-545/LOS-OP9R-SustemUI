package com.android.systemui.animation;

import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroupOverlay;
import android.view.ViewOverlay;
import com.android.systemui.animation.TransitionAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TransitionAnimator$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ TransitionAnimator.Controller f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ ViewGroupOverlay f$2;
    public /* synthetic */ GradientDrawable f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ ViewOverlay f$5;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TransitionAnimator.Controller controller = this.f$0;
        boolean z = this.f$1;
        ViewGroupOverlay viewGroupOverlay = this.f$2;
        GradientDrawable gradientDrawable = this.f$3;
        boolean z2 = this.f$4;
        ViewOverlay viewOverlay = this.f$5;
        controller.onTransitionAnimationEnd(z);
        viewGroupOverlay.remove(gradientDrawable);
        if (z2 && controller.isLaunching() && viewOverlay != null) {
            viewOverlay.remove(gradientDrawable);
        }
        return Unit.INSTANCE;
    }
}
