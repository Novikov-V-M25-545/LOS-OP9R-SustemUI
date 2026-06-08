package com.android.systemui.keyguard.ui.viewmodel;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.scene.shared.model.Scenes;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardJankViewModel {
    public final Flow aodToLockscreenTransition;
    public final Flow goneToAodTransition;
    public final Flow lockscreenToAodTransition;

    public KeyguardJankViewModel(KeyguardTransitionInteractor keyguardTransitionInteractor) {
        Edge.Companion companion = Edge.Companion;
        SceneKey sceneKey = Scenes.Gone;
        KeyguardState keyguardState = KeyguardState.AOD;
        Edge.Companion.create((ContentKey) sceneKey, keyguardState);
        Edge.StateToState stateToState = new Edge.StateToState(KeyguardState.GONE, keyguardState);
        keyguardTransitionInteractor.getClass();
        this.goneToAodTransition = keyguardTransitionInteractor.transition(stateToState);
        SceneKey sceneKey2 = Scenes.Lockscreen;
        Edge.Companion.create((ContentKey) sceneKey2, keyguardState);
        KeyguardState keyguardState2 = KeyguardState.LOCKSCREEN;
        this.lockscreenToAodTransition = keyguardTransitionInteractor.transition(new Edge.StateToState(keyguardState2, keyguardState));
        Edge.Companion.m2319create((ContentKey) sceneKey2, keyguardState);
        this.aodToLockscreenTransition = keyguardTransitionInteractor.transition(new Edge.StateToState(keyguardState, keyguardState2));
    }
}
