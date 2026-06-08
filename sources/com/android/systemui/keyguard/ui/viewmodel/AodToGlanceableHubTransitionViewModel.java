package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda3;
import com.android.compose.animation.scene.ContentKey;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.keyguard.domain.interactor.FromAodTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition;
import com.android.systemui.scene.shared.model.Scenes;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AodToGlanceableHubTransitionViewModel implements DeviceEntryIconTransition, GlanceableHubTransition {
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 deviceEntryParentViewAlpha;
    public final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 windowBlurRadius;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 zoomOut;

    public AodToGlanceableHubTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, DaggerReferenceGlobalRootComponent.GlanceableHubBlurComponentFactory glanceableHubBlurComponentFactory) {
        long j = FromAodTransitionInteractor.TO_GLANCEABLE_HUB_DURATION;
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.AOD;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM = AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticOutline0.m(keyguardState, KeyguardState.GLANCEABLE_HUB, keyguardTransitionAnimationFlow.m2320setupVtjQ1oo(j, Edge.Companion.m2319create((ContentKey) Scenes.Communal, keyguardState)));
        this.transitionAnimation = flowBuilderM;
        this.deviceEntryParentViewAlpha = flowBuilderM.immediatelyTransitionTo(1.0f);
        this.zoomOut = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilderM, 0L, new AodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda0(), 0L, null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda3(), null, "AOD->GLANCEABLE_HUB: zoomOut", 77);
        this.windowBlurRadius = ((DaggerReferenceGlobalRootComponent.GlanceableHubBlurComponentImpl) glanceableHubBlurComponentFactory.create(flowBuilderM)).getBlurProvider().enterBlurRadius;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public final Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition
    public final Flow getWindowBlurRadius() {
        return this.windowBlurRadius;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition
    public final Flow getZoomOut() {
        return this.zoomOut;
    }

    public final Flow lockscreenAlpha(ViewStateAccessor viewStateAccessor) {
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        int i = Duration.$r8$clinit;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        long duration = DurationKt.toDuration(250, durationUnit);
        long duration2 = DurationKt.toDuration(100, durationUnit);
        AodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda1 aodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda1 = new AodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda1();
        aodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda1.f$0 = ref$FloatRef;
        VarHandle.storeStoreFence();
        AodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda2 aodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda2 = new AodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda2();
        aodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda2.f$0 = ref$FloatRef;
        aodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda2.f$1 = viewStateAccessor;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(this.transitionAnimation, duration, aodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda1, duration2, aodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda2, null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, 208);
    }
}
