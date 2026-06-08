package com.android.systemui.scene.data.repository;

import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.TransitionKey;
import com.android.systemui.scene.shared.model.SceneContainerConfig;
import com.android.systemui.scene.shared.model.SceneDataSource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SceneContainerRepository implements SceneDataSource {
    public final StateFlowImpl _isVisible;
    public final StateFlowImpl _transitionState;
    public final StateFlowImpl activeTransitionAnimationCount;
    public final List allContentKeys;
    public final SceneDataSource dataSource;
    public final ObservableTransitionState.Idle defaultTransitionState;
    public final StateFlowImpl isRemoteUserInputOngoing;
    public final StateFlowImpl isSceneContainerUserInputOngoing;
    public final ReadonlyStateFlow isVisible;
    public final ReadonlyStateFlow transitionState;

    public SceneContainerRepository(CoroutineScope coroutineScope, SceneContainerConfig sceneContainerConfig, SceneDataSource sceneDataSource) {
        this.dataSource = sceneDataSource;
        this.allContentKeys = CollectionsKt.plus((Iterable) sceneContainerConfig.overlayKeys, (Collection) sceneContainerConfig.sceneKeys);
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.TRUE);
        this._isVisible = stateFlowImplMutableStateFlow;
        this.isVisible = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        Boolean bool = Boolean.FALSE;
        this.isRemoteUserInputOngoing = StateFlowKt.MutableStateFlow(bool);
        this.isSceneContainerUserInputOngoing = StateFlowKt.MutableStateFlow(bool);
        ObservableTransitionState.Idle idle = new ObservableTransitionState.Idle(sceneContainerConfig.initialSceneKey);
        this.defaultTransitionState = idle;
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._transitionState = stateFlowImplMutableStateFlow2;
        this.transitionState = FlowKt.stateIn(FlowKt.transformLatest(stateFlowImplMutableStateFlow2, new SceneContainerRepository$special$$inlined$flatMapLatest$1(null, this)), coroutineScope, SharingStarted.Companion.Eagerly, idle);
        this.activeTransitionAnimationCount = StateFlowKt.MutableStateFlow(0);
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public final void changeScene(SceneKey sceneKey, TransitionKey transitionKey) {
        this.dataSource.changeScene(sceneKey, transitionKey);
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public final void freezeAndAnimateToCurrentState() {
        this.dataSource.freezeAndAnimateToCurrentState();
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public final StateFlow getCurrentOverlays() {
        return this.dataSource.getCurrentOverlays();
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public final StateFlow getCurrentScene() {
        return this.dataSource.getCurrentScene();
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public final void hideOverlay(OverlayKey overlayKey, TransitionKey transitionKey) {
        this.dataSource.hideOverlay(overlayKey, transitionKey);
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public final void instantlyTransitionTo(SceneKey sceneKey, Set set) {
        this.dataSource.instantlyTransitionTo(sceneKey, set);
    }
}
