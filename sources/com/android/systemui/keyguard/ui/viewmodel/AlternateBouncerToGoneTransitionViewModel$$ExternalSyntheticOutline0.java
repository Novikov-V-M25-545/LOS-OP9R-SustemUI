package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticOutline0 {
    public static KeyguardTransitionAnimationFlow.FlowBuilder m(KeyguardState keyguardState, KeyguardState keyguardState2, KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder) {
        return flowBuilder.setupWithoutSceneContainer(new Edge.StateToState(keyguardState, keyguardState2));
    }
}
