package com.android.systemui.communal.data.repository;

import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.TransitionKey;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.scene.shared.model.SceneDataSource;
import com.android.systemui.scene.shared.model.SceneDataSourceDelegator;
import java.util.Set;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalSceneRepositoryImpl implements SceneDataSource {
    public final StateFlowImpl _communalContainerOrientation;
    public final StateFlowImpl _transitionState;
    public final ReadonlyStateFlow communalContainerOrientation;
    public final ObservableTransitionState.Idle defaultTransitionState;
    public final SceneDataSourceDelegator delegator;
    public final SceneDataSource sceneDataSource;
    public final ReadonlyStateFlow transitionState;

    public CommunalSceneRepositoryImpl(CoroutineScope coroutineScope, SceneDataSource sceneDataSource, SceneDataSourceDelegator sceneDataSourceDelegator) {
        this.sceneDataSource = sceneDataSource;
        this.delegator = sceneDataSourceDelegator;
        ObservableTransitionState.Idle idle = new ObservableTransitionState.Idle(CommunalScenes.Default);
        this.defaultTransitionState = idle;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._transitionState = stateFlowImplMutableStateFlow;
        this.transitionState = FlowKt.stateIn(FlowKt.transformLatest(stateFlowImplMutableStateFlow, new CommunalSceneRepositoryImpl$special$$inlined$flatMapLatest$1(null, this)), coroutineScope, SharingStarted.Companion.Lazily, idle);
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(0);
        this._communalContainerOrientation = stateFlowImplMutableStateFlow2;
        this.communalContainerOrientation = new ReadonlyStateFlow(stateFlowImplMutableStateFlow2);
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public final void changeScene(SceneKey sceneKey, TransitionKey transitionKey) {
        this.sceneDataSource.changeScene(sceneKey, transitionKey);
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public final void freezeAndAnimateToCurrentState() {
        this.sceneDataSource.freezeAndAnimateToCurrentState();
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public final StateFlow getCurrentOverlays() {
        return this.sceneDataSource.getCurrentOverlays();
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public final StateFlow getCurrentScene() {
        return this.sceneDataSource.getCurrentScene();
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public final void hideOverlay(OverlayKey overlayKey, TransitionKey transitionKey) {
        this.sceneDataSource.hideOverlay(overlayKey, transitionKey);
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public final void instantlyTransitionTo(SceneKey sceneKey, Set set) {
        this.sceneDataSource.instantlyTransitionTo(sceneKey, set);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NoOpSceneDataSource implements SceneDataSource {
        public ReadonlyStateFlow currentOverlays;
        public ReadonlyStateFlow currentScene;

        @Override // com.android.systemui.scene.shared.model.SceneDataSource
        public final StateFlow getCurrentOverlays() {
            return this.currentOverlays;
        }

        @Override // com.android.systemui.scene.shared.model.SceneDataSource
        public final StateFlow getCurrentScene() {
            return this.currentScene;
        }

        @Override // com.android.systemui.scene.shared.model.SceneDataSource
        public final void freezeAndAnimateToCurrentState() {
        }

        @Override // com.android.systemui.scene.shared.model.SceneDataSource
        public final void changeScene(SceneKey sceneKey, TransitionKey transitionKey) {
        }

        @Override // com.android.systemui.scene.shared.model.SceneDataSource
        public final void hideOverlay(OverlayKey overlayKey, TransitionKey transitionKey) {
        }

        @Override // com.android.systemui.scene.shared.model.SceneDataSource
        public final void instantlyTransitionTo(SceneKey sceneKey, Set set) {
        }
    }
}
