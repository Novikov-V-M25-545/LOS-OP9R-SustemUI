package com.android.systemui.scene.ui.composable;

import androidx.compose.runtime.SnapshotStateKt;
import com.android.compose.animation.scene.AnimateToSceneKt;
import com.android.compose.animation.scene.MutableSceneTransitionLayoutState;
import com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl;
import com.android.compose.animation.scene.ObservableTransitionStateKt;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.TransitionKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.systemui.scene.shared.model.SceneDataSource;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SceneTransitionLayoutDataSource implements SceneDataSource {
    public final CoroutineScope coroutineScope;
    public final ReadonlyStateFlow currentOverlays;
    public final ReadonlyStateFlow currentScene;
    public final MutableSceneTransitionLayoutState state;

    public SceneTransitionLayoutDataSource(MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl, CoroutineScope coroutineScope) {
        this.state = mutableSceneTransitionLayoutStateImpl;
        this.coroutineScope = coroutineScope;
        this.currentScene = FlowKt.stateIn(FlowKt.transformLatest(ObservableTransitionStateKt.observableTransitionState(mutableSceneTransitionLayoutStateImpl), new SceneTransitionLayoutDataSource$special$$inlined$flatMapLatest$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), mutableSceneTransitionLayoutStateImpl.getTransitionState().getCurrentScene());
        SceneTransitionLayoutDataSource$$ExternalSyntheticLambda0 sceneTransitionLayoutDataSource$$ExternalSyntheticLambda0 = new SceneTransitionLayoutDataSource$$ExternalSyntheticLambda0();
        sceneTransitionLayoutDataSource$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.currentOverlays = FlowKt.stateIn(SnapshotStateKt.snapshotFlow(sceneTransitionLayoutDataSource$$ExternalSyntheticLambda0), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), EmptySet.INSTANCE);
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public final void changeScene(SceneKey sceneKey, TransitionKey transitionKey) {
        MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl = (MutableSceneTransitionLayoutStateImpl) this.state;
        mutableSceneTransitionLayoutStateImpl.checkThread$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        AnimateToSceneKt.animateToScene(this.coroutineScope, mutableSceneTransitionLayoutStateImpl, sceneKey, transitionKey);
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public final void freezeAndAnimateToCurrentState() {
        TransitionState.Transition currentTransition = this.state.getCurrentTransition();
        if (currentTransition != null) {
            currentTransition.freezeAndAnimateToCurrentState();
        }
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public final StateFlow getCurrentOverlays() {
        return this.currentOverlays;
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public final StateFlow getCurrentScene() {
        return this.currentScene;
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public final void hideOverlay(OverlayKey overlayKey, TransitionKey transitionKey) {
        ((MutableSceneTransitionLayoutStateImpl) this.state).hideOverlay(overlayKey, this.coroutineScope, transitionKey);
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public final void instantlyTransitionTo(SceneKey sceneKey, Set set) {
        MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState = this.state;
        if (sceneKey == null) {
            sceneKey = ((MutableSceneTransitionLayoutStateImpl) mutableSceneTransitionLayoutState).getTransitionState().getCurrentScene();
        }
        if (set == null) {
            set = ((MutableSceneTransitionLayoutStateImpl) mutableSceneTransitionLayoutState).getTransitionState().getCurrentOverlays();
        }
        ((MutableSceneTransitionLayoutStateImpl) mutableSceneTransitionLayoutState).snapTo(sceneKey, set);
    }
}
