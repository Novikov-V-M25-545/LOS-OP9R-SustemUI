package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class NestedSceneTransitionLayoutState implements SceneTransitionLayoutState {
    public List ancestors;
    public SceneTransitionLayoutState delegate;

    @Override // com.android.compose.animation.scene.SceneTransitionLayoutState
    public final TransitionState.Transition getCurrentTransition() {
        return this.delegate.getCurrentTransition();
    }

    @Override // com.android.compose.animation.scene.SceneTransitionLayoutState
    public final TransitionState getTransitionState() {
        return this.delegate.getTransitionState();
    }

    @Override // com.android.compose.animation.scene.SceneTransitionLayoutState
    public final boolean isIdle(ContentKey contentKey) {
        boolean z = contentKey == null;
        SceneTransitionLayoutState sceneTransitionLayoutState = this.delegate;
        if (sceneTransitionLayoutState.isIdle(null)) {
            boolean z2 = z || sceneTransitionLayoutState.isIdle(contentKey);
            ArrayList arrayList = (ArrayList) this.ancestors;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                SceneTransitionLayoutState sceneTransitionLayoutState2 = (SceneTransitionLayoutState) arrayList.get(i);
                if (sceneTransitionLayoutState2.isIdle(null)) {
                    z2 = z2 || sceneTransitionLayoutState2.isIdle(contentKey);
                }
            }
            return z2;
        }
        return false;
    }

    @Override // com.android.compose.animation.scene.SceneTransitionLayoutState
    public final boolean isTransitioning(ContentKey contentKey, ContentKey contentKey2) {
        if (this.delegate.isTransitioning(contentKey, contentKey2)) {
            return true;
        }
        List list = this.ancestors;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((SceneTransitionLayoutState) list.get(i)).isTransitioning(contentKey, contentKey2)) {
                return true;
            }
        }
        return false;
    }
}
