package com.android.compose.animation.scene.content.state;

import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TransitionState$Transition$OverlayTransition$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TransitionState.Transition.ShowOrHideOverlay f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TransitionState.Transition.ShowOrHideOverlay showOrHideOverlay = this.f$0;
        OverlayKey overlayKey = showOrHideOverlay.overlay;
        if (showOrHideOverlay.isEffectivelyShown()) {
            Set set = showOrHideOverlay.currentOverlaysWhenTransitionStarted;
            return SetsKt.plus(set != null ? set : null, overlayKey);
        }
        Set set2 = showOrHideOverlay.currentOverlaysWhenTransitionStarted;
        return SetsKt.minus(set2 != null ? set2 : null, overlayKey);
    }
}
