package com.android.systemui.scene.shared.model;

import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.TransitionKey;
import java.util.Set;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface SceneDataSource {
    static /* synthetic */ void instantlyTransitionTo$default(SceneDataSource sceneDataSource, SceneKey sceneKey, Set set, int i) {
        if ((i & 1) != 0) {
            sceneKey = null;
        }
        if ((i & 2) != 0) {
            set = null;
        }
        sceneDataSource.instantlyTransitionTo(sceneKey, set);
    }

    void changeScene(SceneKey sceneKey, TransitionKey transitionKey);

    void freezeAndAnimateToCurrentState();

    StateFlow getCurrentOverlays();

    StateFlow getCurrentScene();

    void hideOverlay(OverlayKey overlayKey, TransitionKey transitionKey);

    void instantlyTransitionTo(SceneKey sceneKey, Set set);
}
