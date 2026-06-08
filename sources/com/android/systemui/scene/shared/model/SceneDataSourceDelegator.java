package com.android.systemui.scene.shared.model;

import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.TransitionKey;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SceneDataSourceDelegator implements SceneDataSource {
    public final ReadonlyStateFlow currentOverlays;
    public final ReadonlyStateFlow currentScene;
    public final StateFlowImpl delegateMutable;
    public final NoOpSceneDataSource noOpDelegate;

    public SceneDataSourceDelegator(CoroutineScope coroutineScope, SceneContainerConfig sceneContainerConfig) {
        SceneKey sceneKey = sceneContainerConfig.initialSceneKey;
        NoOpSceneDataSource noOpSceneDataSource = new NoOpSceneDataSource();
        noOpSceneDataSource.currentScene = new ReadonlyStateFlow(StateFlowKt.MutableStateFlow(sceneKey));
        EmptySet emptySet = EmptySet.INSTANCE;
        noOpSceneDataSource.currentOverlays = new ReadonlyStateFlow(StateFlowKt.MutableStateFlow(emptySet));
        VarHandle.storeStoreFence();
        this.noOpDelegate = noOpSceneDataSource;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(noOpSceneDataSource);
        this.delegateMutable = stateFlowImplMutableStateFlow;
        this.currentScene = FlowKt.stateIn(FlowKt.transformLatest(stateFlowImplMutableStateFlow, new SceneDataSourceDelegator$special$$inlined$flatMapLatest$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), sceneContainerConfig.initialSceneKey);
        this.currentOverlays = FlowKt.stateIn(FlowKt.transformLatest(stateFlowImplMutableStateFlow, new SceneDataSourceDelegator$special$$inlined$flatMapLatest$2(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), emptySet);
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public final void changeScene(SceneKey sceneKey, TransitionKey transitionKey) {
        ((SceneDataSource) this.delegateMutable.getValue()).changeScene(sceneKey, transitionKey);
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public final void freezeAndAnimateToCurrentState() {
        ((SceneDataSource) this.delegateMutable.getValue()).freezeAndAnimateToCurrentState();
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
        ((SceneDataSource) this.delegateMutable.getValue()).hideOverlay(overlayKey, transitionKey);
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public final void instantlyTransitionTo(SceneKey sceneKey, Set set) {
        ((SceneDataSource) this.delegateMutable.getValue()).instantlyTransitionTo(sceneKey, set);
    }

    public final void setDelegate(SceneDataSource sceneDataSource) {
        if (sceneDataSource == null) {
            sceneDataSource = this.noOpDelegate;
        }
        this.delegateMutable.setValue(sceneDataSource);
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
