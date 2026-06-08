package com.android.compose.animation.scene;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SceneTransitionLayoutImpl$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ SceneTransitionLayoutImpl f$0;
    public /* synthetic */ OverlayKey f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.f$0;
        OverlayKey overlayKey = this.f$1;
        MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl = sceneTransitionLayoutImpl.state;
        if (((Boolean) mutableSceneTransitionLayoutStateImpl.canHideOverlay.invoke(overlayKey)).booleanValue()) {
            mutableSceneTransitionLayoutStateImpl.hideOverlay(overlayKey, sceneTransitionLayoutImpl.animationScope, null);
        }
        return Unit.INSTANCE;
    }
}
