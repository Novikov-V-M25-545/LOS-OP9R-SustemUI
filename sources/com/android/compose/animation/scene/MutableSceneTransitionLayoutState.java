package com.android.compose.animation.scene;

import kotlin.Pair;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface MutableSceneTransitionLayoutState extends SceneTransitionLayoutState {
    static Pair setTargetScene$default(MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState, SceneKey sceneKey, CoroutineScope coroutineScope) {
        MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl = (MutableSceneTransitionLayoutStateImpl) mutableSceneTransitionLayoutState;
        mutableSceneTransitionLayoutStateImpl.checkThread$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        return AnimateToSceneKt.animateToScene(coroutineScope, mutableSceneTransitionLayoutStateImpl, sceneKey, null);
    }
}
