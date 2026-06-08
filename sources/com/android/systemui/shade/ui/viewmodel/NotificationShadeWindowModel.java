package com.android.systemui.shade.ui.viewmodel;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationShadeWindowModel {
    public final Flow isKeyguardOccluded;
    public final Flow isOnOrGoingToDream;

    public NotificationShadeWindowModel(KeyguardTransitionInteractor keyguardTransitionInteractor) {
        SceneKey sceneKey = Scenes.Communal;
        KeyguardState keyguardState = KeyguardState.OCCLUDED;
        MutableSharedFlow transitionValueFlow = keyguardTransitionInteractor.getTransitionValueFlow(keyguardState);
        NotificationShadeWindowModel$special$$inlined$map$1 notificationShadeWindowModel$special$$inlined$map$1 = new NotificationShadeWindowModel$special$$inlined$map$1(0);
        notificationShadeWindowModel$special$$inlined$map$1.$this_unsafeTransform$inlined = transitionValueFlow;
        VarHandle.storeStoreFence();
        KeyguardState keyguardState2 = KeyguardState.DREAMING;
        MutableSharedFlow transitionValueFlow2 = keyguardTransitionInteractor.getTransitionValueFlow(keyguardState2);
        NotificationShadeWindowModel$special$$inlined$map$1 notificationShadeWindowModel$special$$inlined$map$12 = new NotificationShadeWindowModel$special$$inlined$map$1(1);
        notificationShadeWindowModel$special$$inlined$map$12.$this_unsafeTransform$inlined = transitionValueFlow2;
        VarHandle.storeStoreFence();
        SceneKey sceneKey2 = Scenes.Communal;
        KeyguardState keyguardState3 = KeyguardState.GLANCEABLE_HUB;
        MutableSharedFlow transitionValueFlow3 = keyguardTransitionInteractor.getTransitionValueFlow(keyguardState3);
        NotificationShadeWindowModel$special$$inlined$map$1 notificationShadeWindowModel$special$$inlined$map$13 = new NotificationShadeWindowModel$special$$inlined$map$1(2);
        notificationShadeWindowModel$special$$inlined$map$13.$this_unsafeTransform$inlined = transitionValueFlow3;
        VarHandle.storeStoreFence();
        Edge.Companion companion = Edge.Companion;
        Edge.StateToState stateToState = Edge.INVALID;
        this.isKeyguardOccluded = BooleanFlowOperators.any(Arrays.asList(notificationShadeWindowModel$special$$inlined$map$1, notificationShadeWindowModel$special$$inlined$map$12, notificationShadeWindowModel$special$$inlined$map$13, keyguardTransitionInteractor.isInTransition(stateToState, new Edge.StateToState(keyguardState, keyguardState2)), keyguardTransitionInteractor.isInTransition(stateToState, new Edge.StateToState(keyguardState2, keyguardState)), keyguardTransitionInteractor.isInTransition(stateToState, new Edge.StateToState(keyguardState, keyguardState3)), keyguardTransitionInteractor.isInTransition(stateToState, new Edge.StateToState(keyguardState3, keyguardState)), keyguardTransitionInteractor.isInTransition(Edge.Companion.m2319create((ContentKey) sceneKey2, keyguardState2), new Edge.StateToState(keyguardState2, keyguardState3)), keyguardTransitionInteractor.isInTransition(Edge.Companion.create((ContentKey) sceneKey2, keyguardState2), new Edge.StateToState(keyguardState3, keyguardState2))));
        FlowKt.distinctUntilChanged(FlowKt.flow(new NotificationShadeWindowModel$isBouncerShowing$2(2, null)));
        MutableSharedFlow transitionValueFlow4 = keyguardTransitionInteractor.getTransitionValueFlow(keyguardState2);
        NotificationShadeWindowModel$special$$inlined$map$1 notificationShadeWindowModel$special$$inlined$map$14 = new NotificationShadeWindowModel$special$$inlined$map$1(3);
        notificationShadeWindowModel$special$$inlined$map$14.$this_unsafeTransform$inlined = transitionValueFlow4;
        VarHandle.storeStoreFence();
        this.isOnOrGoingToDream = FlowKt.distinctUntilChanged(FlowKt.flowCombine(notificationShadeWindowModel$special$$inlined$map$14, keyguardTransitionInteractor.isInTransition(Edge.Companion.create$default(null, keyguardState2, 1), null), new NotificationShadeWindowModel$isOnOrGoingToDream$2(3, null)));
        FlowKt.distinctUntilChanged(FlowKt.flow(new NotificationShadeWindowModel$doesBouncerRequireIme$5(2, null)));
    }
}
