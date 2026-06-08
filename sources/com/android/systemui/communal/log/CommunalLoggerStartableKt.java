package com.android.systemui.communal.log;

import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.systemui.communal.shared.model.CommunalScenes;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CommunalLoggerStartableKt {
    public static final boolean access$isNotOnCommunal(ObservableTransitionState observableTransitionState) {
        return (observableTransitionState instanceof ObservableTransitionState.Idle) && !Intrinsics.areEqual(((ObservableTransitionState.Idle) observableTransitionState).currentScene, CommunalScenes.Communal);
    }

    public static final boolean access$isOnCommunal(ObservableTransitionState observableTransitionState) {
        return (observableTransitionState instanceof ObservableTransitionState.Idle) && Intrinsics.areEqual(((ObservableTransitionState.Idle) observableTransitionState).currentScene, CommunalScenes.Communal);
    }

    public static final boolean access$isSwipingFromCommunal(ObservableTransitionState observableTransitionState) {
        if (!(observableTransitionState instanceof ObservableTransitionState.Transition)) {
            return false;
        }
        ObservableTransitionState.Transition transition = (ObservableTransitionState.Transition) observableTransitionState;
        return Intrinsics.areEqual(transition.fromContent, CommunalScenes.Communal) && transition.isInitiatedByUserInput;
    }

    public static final boolean access$isSwipingToCommunal(ObservableTransitionState observableTransitionState) {
        if (!(observableTransitionState instanceof ObservableTransitionState.Transition)) {
            return false;
        }
        ObservableTransitionState.Transition transition = (ObservableTransitionState.Transition) observableTransitionState;
        return Intrinsics.areEqual(transition.toContent, CommunalScenes.Communal) && transition.isInitiatedByUserInput;
    }
}
