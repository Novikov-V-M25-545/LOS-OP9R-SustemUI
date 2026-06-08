package com.android.systemui.unfold;

import com.android.systemui.unfold.UnfoldLightRevealOverlayAnimation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class UnfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ UnfoldLightRevealOverlayAnimation f$0;

    public /* synthetic */ UnfoldLightRevealOverlayAnimation$TransitionListener$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        UnfoldLightRevealOverlayAnimation unfoldLightRevealOverlayAnimation = this.f$0;
        switch (i) {
            case 0:
                unfoldLightRevealOverlayAnimation.overlayAddReason = UnfoldLightRevealOverlayAnimation.AddOverlayReason.FOLD;
                FullscreenLightRevealAnimationController fullscreenLightRevealAnimationController = unfoldLightRevealOverlayAnimation.controller;
                if (fullscreenLightRevealAnimationController == null) {
                    fullscreenLightRevealAnimationController = null;
                }
                fullscreenLightRevealAnimationController.addOverlay(unfoldLightRevealOverlayAnimation.calculateRevealAmount(null), null);
                break;
            default:
                FullscreenLightRevealAnimationController fullscreenLightRevealAnimationController2 = unfoldLightRevealOverlayAnimation.controller;
                if (fullscreenLightRevealAnimationController2 == null) {
                    fullscreenLightRevealAnimationController2 = null;
                }
                fullscreenLightRevealAnimationController2.ensureOverlayRemoved();
                break;
        }
        return Unit.INSTANCE;
    }
}
