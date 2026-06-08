package com.android.systemui.unfold;

import android.os.Trace;
import android.view.SurfaceControlViewHost;
import com.android.systemui.statusbar.LightRevealScrim;
import com.android.systemui.unfold.UnfoldLightRevealOverlayAnimation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class UnfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ UnfoldLightRevealOverlayAnimation f$0;
    public /* synthetic */ float f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        UnfoldLightRevealOverlayAnimation unfoldLightRevealOverlayAnimation = this.f$0;
        float f = this.f$1;
        FullscreenLightRevealAnimationController fullscreenLightRevealAnimationController = unfoldLightRevealOverlayAnimation.controller;
        if (fullscreenLightRevealAnimationController == null) {
            fullscreenLightRevealAnimationController = null;
        }
        float fCalculateRevealAmount = unfoldLightRevealOverlayAnimation.calculateRevealAmount(Float.valueOf(f));
        LightRevealScrim lightRevealScrim = fullscreenLightRevealAnimationController.scrimView;
        if (lightRevealScrim != null) {
            lightRevealScrim.setRevealAmount(fCalculateRevealAmount);
        }
        FullscreenLightRevealAnimationController fullscreenLightRevealAnimationController2 = unfoldLightRevealOverlayAnimation.controller;
        FullscreenLightRevealAnimationController fullscreenLightRevealAnimationController3 = fullscreenLightRevealAnimationController2 != null ? fullscreenLightRevealAnimationController2 : null;
        boolean z = unfoldLightRevealOverlayAnimation.overlayAddReason == UnfoldLightRevealOverlayAnimation.AddOverlayReason.FOLD || f < 0.8f;
        if (z != fullscreenLightRevealAnimationController3.isTouchBlocked) {
            boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
            if (zIsTagEnabled) {
                Trace.traceBegin(4096L, "FullscreenLightRevealAnimation#relayoutToUpdateTouch");
            }
            try {
                SurfaceControlViewHost surfaceControlViewHost = fullscreenLightRevealAnimationController3.root;
                if (surfaceControlViewHost != null) {
                    surfaceControlViewHost.relayout(fullscreenLightRevealAnimationController3.getLayoutParams());
                }
                fullscreenLightRevealAnimationController3.isTouchBlocked = z;
            } finally {
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
