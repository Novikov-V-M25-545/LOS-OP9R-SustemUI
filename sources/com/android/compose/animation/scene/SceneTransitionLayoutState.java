package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface SceneTransitionLayoutState {
    static /* synthetic */ boolean isTransitioning$default(SceneTransitionLayoutState sceneTransitionLayoutState, ContentKey contentKey, int i) {
        if ((i & 1) != 0) {
            contentKey = null;
        }
        return sceneTransitionLayoutState.isTransitioning(contentKey, null);
    }

    default TransitionState.Transition getCurrentTransition() {
        TransitionState transitionState = getTransitionState();
        if (transitionState instanceof TransitionState.Transition) {
            return (TransitionState.Transition) transitionState;
        }
        return null;
    }

    TransitionState getTransitionState();

    boolean isIdle(ContentKey contentKey);

    boolean isTransitioning(ContentKey contentKey, ContentKey contentKey2);
}
