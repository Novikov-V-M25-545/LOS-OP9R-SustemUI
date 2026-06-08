package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__LimitKt$drop$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GlanceableHubToEditModeTransitionViewModel implements GlanceableHubTransition {
    public final FlowKt__LimitKt$drop$$inlined$unsafeFlow$1 windowBlurRadius;

    public GlanceableHubToEditModeTransitionViewModel(BlurConfig blurConfig, CommunalSceneInteractor communalSceneInteractor) {
        ReadonlyStateFlow readonlyStateFlow = communalSceneInteractor.editModeState;
        GlanceableHubToEditModeTransitionViewModel$special$$inlined$map$1 glanceableHubToEditModeTransitionViewModel$special$$inlined$map$1 = new GlanceableHubToEditModeTransitionViewModel$special$$inlined$map$1();
        glanceableHubToEditModeTransitionViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        glanceableHubToEditModeTransitionViewModel$special$$inlined$map$1.$blurConfig$inlined = blurConfig;
        VarHandle.storeStoreFence();
        this.windowBlurRadius = FlowKt.drop(FlowKt.distinctUntilChanged(glanceableHubToEditModeTransitionViewModel$special$$inlined$map$1));
    }

    @Override // com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition
    public final Flow getWindowBlurRadius() {
        return this.windowBlurRadius;
    }
}
