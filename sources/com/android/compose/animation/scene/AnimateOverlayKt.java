package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AnimateOverlayKt {
    public static final void showOrHideOverlay(CoroutineScope coroutineScope, MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl, OverlayKey overlayKey, SceneKey sceneKey, boolean z, TransitionKey transitionKey, TransitionState.Transition.ShowOrHideOverlay showOrHideOverlay, boolean z2) {
        float f = z2 ? 0.0f : 1.0f;
        Pair pair = z2 ^ z ? new Pair(sceneKey, overlayKey) : new Pair(overlayKey, sceneKey);
        ContentKey contentKey = (ContentKey) pair.component1();
        ContentKey contentKey2 = (ContentKey) pair.component2();
        OneOffAnimation oneOffAnimation = new OneOffAnimation();
        OneOffShowOrHideOverlayTransition oneOffShowOrHideOverlayTransition = new OneOffShowOrHideOverlayTransition(overlayKey, sceneKey, contentKey, contentKey2, showOrHideOverlay);
        oneOffShowOrHideOverlayTransition.isEffectivelyShown = z;
        oneOffShowOrHideOverlayTransition.key = transitionKey;
        oneOffShowOrHideOverlayTransition.oneOffAnimation = oneOffAnimation;
        VarHandle.storeStoreFence();
        oneOffAnimation.onRun = new AnimateContentKt$animateContent$1(oneOffShowOrHideOverlayTransition, mutableSceneTransitionLayoutStateImpl, f, oneOffAnimation, null);
        mutableSceneTransitionLayoutStateImpl.startTransitionImmediately(coroutineScope, oneOffShowOrHideOverlayTransition, true);
    }
}
