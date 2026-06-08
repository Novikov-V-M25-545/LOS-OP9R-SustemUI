package com.android.compose.animation.scene;

import androidx.compose.runtime.SnapshotStateKt;
import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.compose.animation.scene.content.state.TransitionState;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ObservableTransitionStateKt$$ExternalSyntheticLambda6 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ObservableTransitionStateKt$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object obj;
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return ((TransitionState.Transition.ShowOrHideOverlay) obj2).getCurrentOverlays();
            case 1:
                return Boolean.valueOf(((TransitionState.Transition.ShowOrHideOverlay) obj2).isInPreviewStage$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout());
            case 2:
                return Float.valueOf(((TransitionState.Transition.ShowOrHideOverlay) obj2).getProgress());
            case 3:
                return Boolean.valueOf(((TransitionState.Transition.ShowOrHideOverlay) obj2).isUserInputOngoing());
            case 4:
                return Float.valueOf(((TransitionState.Transition.ShowOrHideOverlay) obj2).getPreviewProgress$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout());
            default:
                TransitionState transitionState = ((SceneTransitionLayoutState) obj2).getTransitionState();
                if (transitionState instanceof TransitionState.Idle) {
                    TransitionState.Idle idle = (TransitionState.Idle) transitionState;
                    return new ObservableTransitionState.Idle(idle.currentScene, idle.currentOverlays);
                }
                int i2 = 4;
                int i3 = 3;
                int i4 = 2;
                int i5 = 1;
                int i6 = 0;
                if (transitionState instanceof TransitionState.Transition.ChangeScene) {
                    TransitionState.Transition.ChangeScene changeScene = (TransitionState.Transition.ChangeScene) transitionState;
                    SceneKey sceneKey = changeScene.fromScene;
                    SceneKey sceneKey2 = changeScene.toScene;
                    ObservableTransitionStateKt$$ExternalSyntheticLambda1 observableTransitionStateKt$$ExternalSyntheticLambda1 = new ObservableTransitionStateKt$$ExternalSyntheticLambda1(0);
                    observableTransitionStateKt$$ExternalSyntheticLambda1.f$0 = changeScene;
                    VarHandle.storeStoreFence();
                    SafeFlow safeFlowSnapshotFlow = SnapshotStateKt.snapshotFlow(observableTransitionStateKt$$ExternalSyntheticLambda1);
                    Set set = changeScene.currentOverlaysWhenTransitionStarted;
                    Set set2 = set != null ? set : null;
                    ObservableTransitionStateKt$$ExternalSyntheticLambda1 observableTransitionStateKt$$ExternalSyntheticLambda12 = new ObservableTransitionStateKt$$ExternalSyntheticLambda1(1);
                    observableTransitionStateKt$$ExternalSyntheticLambda12.f$0 = changeScene;
                    VarHandle.storeStoreFence();
                    SafeFlow safeFlowSnapshotFlow2 = SnapshotStateKt.snapshotFlow(observableTransitionStateKt$$ExternalSyntheticLambda12);
                    boolean zIsInitiatedByUserInput = changeScene.isInitiatedByUserInput();
                    ObservableTransitionStateKt$$ExternalSyntheticLambda1 observableTransitionStateKt$$ExternalSyntheticLambda13 = new ObservableTransitionStateKt$$ExternalSyntheticLambda1(2);
                    observableTransitionStateKt$$ExternalSyntheticLambda13.f$0 = changeScene;
                    VarHandle.storeStoreFence();
                    SafeFlow safeFlowSnapshotFlow3 = SnapshotStateKt.snapshotFlow(observableTransitionStateKt$$ExternalSyntheticLambda13);
                    ObservableTransitionStateKt$$ExternalSyntheticLambda1 observableTransitionStateKt$$ExternalSyntheticLambda14 = new ObservableTransitionStateKt$$ExternalSyntheticLambda1(3);
                    observableTransitionStateKt$$ExternalSyntheticLambda14.f$0 = changeScene;
                    VarHandle.storeStoreFence();
                    SnapshotStateKt.snapshotFlow(observableTransitionStateKt$$ExternalSyntheticLambda14);
                    ObservableTransitionStateKt$$ExternalSyntheticLambda1 observableTransitionStateKt$$ExternalSyntheticLambda15 = new ObservableTransitionStateKt$$ExternalSyntheticLambda1(4);
                    observableTransitionStateKt$$ExternalSyntheticLambda15.f$0 = changeScene;
                    VarHandle.storeStoreFence();
                    ObservableTransitionState.Transition.ChangeScene changeScene2 = new ObservableTransitionState.Transition.ChangeScene(sceneKey, sceneKey2, safeFlowSnapshotFlow2, zIsInitiatedByUserInput, safeFlowSnapshotFlow3, SnapshotStateKt.snapshotFlow(observableTransitionStateKt$$ExternalSyntheticLambda15));
                    changeScene2.fromScene = sceneKey;
                    changeScene2.toScene = sceneKey2;
                    changeScene2.currentScene = safeFlowSnapshotFlow;
                    changeScene2.currentOverlays = set2;
                    VarHandle.storeStoreFence();
                    obj = changeScene2;
                } else {
                    if (!(transitionState instanceof TransitionState.Transition.ShowOrHideOverlay)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    TransitionState.Transition.ShowOrHideOverlay showOrHideOverlay = (TransitionState.Transition.ShowOrHideOverlay) transitionState;
                    SceneKey sceneKey3 = showOrHideOverlay.fromOrToScene;
                    SceneKey sceneKey4 = showOrHideOverlay.currentSceneWhenTransitionStarted;
                    if (sceneKey4 == null) {
                        sceneKey4 = null;
                    }
                    if (!Intrinsics.areEqual(sceneKey3, sceneKey4)) {
                        throw new IllegalStateException("Check failed.");
                    }
                    ContentKey contentKey = showOrHideOverlay.fromContent;
                    ContentKey contentKey2 = showOrHideOverlay.toContent;
                    SceneKey sceneKey5 = showOrHideOverlay.currentSceneWhenTransitionStarted;
                    SceneKey sceneKey6 = sceneKey5 != null ? sceneKey5 : null;
                    ObservableTransitionStateKt$$ExternalSyntheticLambda6 observableTransitionStateKt$$ExternalSyntheticLambda6 = new ObservableTransitionStateKt$$ExternalSyntheticLambda6(i6);
                    observableTransitionStateKt$$ExternalSyntheticLambda6.f$0 = showOrHideOverlay;
                    VarHandle.storeStoreFence();
                    SafeFlow safeFlowSnapshotFlow4 = SnapshotStateKt.snapshotFlow(observableTransitionStateKt$$ExternalSyntheticLambda6);
                    ObservableTransitionStateKt$$ExternalSyntheticLambda6 observableTransitionStateKt$$ExternalSyntheticLambda62 = new ObservableTransitionStateKt$$ExternalSyntheticLambda6(i4);
                    observableTransitionStateKt$$ExternalSyntheticLambda62.f$0 = showOrHideOverlay;
                    VarHandle.storeStoreFence();
                    SafeFlow safeFlowSnapshotFlow5 = SnapshotStateKt.snapshotFlow(observableTransitionStateKt$$ExternalSyntheticLambda62);
                    boolean zIsInitiatedByUserInput2 = showOrHideOverlay.isInitiatedByUserInput();
                    ObservableTransitionStateKt$$ExternalSyntheticLambda6 observableTransitionStateKt$$ExternalSyntheticLambda63 = new ObservableTransitionStateKt$$ExternalSyntheticLambda6(i3);
                    observableTransitionStateKt$$ExternalSyntheticLambda63.f$0 = showOrHideOverlay;
                    VarHandle.storeStoreFence();
                    SafeFlow safeFlowSnapshotFlow6 = SnapshotStateKt.snapshotFlow(observableTransitionStateKt$$ExternalSyntheticLambda63);
                    ObservableTransitionStateKt$$ExternalSyntheticLambda6 observableTransitionStateKt$$ExternalSyntheticLambda64 = new ObservableTransitionStateKt$$ExternalSyntheticLambda6(i2);
                    observableTransitionStateKt$$ExternalSyntheticLambda64.f$0 = showOrHideOverlay;
                    VarHandle.storeStoreFence();
                    SnapshotStateKt.snapshotFlow(observableTransitionStateKt$$ExternalSyntheticLambda64);
                    ObservableTransitionStateKt$$ExternalSyntheticLambda6 observableTransitionStateKt$$ExternalSyntheticLambda65 = new ObservableTransitionStateKt$$ExternalSyntheticLambda6(i5);
                    observableTransitionStateKt$$ExternalSyntheticLambda65.f$0 = showOrHideOverlay;
                    VarHandle.storeStoreFence();
                    ObservableTransitionState.Transition.ShowOrHideOverlay showOrHideOverlay2 = new ObservableTransitionState.Transition.ShowOrHideOverlay(contentKey, contentKey2, safeFlowSnapshotFlow5, zIsInitiatedByUserInput2, safeFlowSnapshotFlow6, SnapshotStateKt.snapshotFlow(observableTransitionStateKt$$ExternalSyntheticLambda65));
                    showOrHideOverlay2.currentScene = sceneKey6;
                    showOrHideOverlay2.currentOverlays = safeFlowSnapshotFlow4;
                    VarHandle.storeStoreFence();
                    obj = showOrHideOverlay2;
                }
                return obj;
        }
    }
}
