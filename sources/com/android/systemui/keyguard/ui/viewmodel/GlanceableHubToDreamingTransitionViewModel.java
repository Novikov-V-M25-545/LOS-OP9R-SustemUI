package com.android.systemui.keyguard.ui.viewmodel;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GlanceableHubToDreamingTransitionViewModel implements DeviceEntryIconTransition, GlanceableHubTransition {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long FROM_GLANCEABLE_HUB_DURATION;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 deviceEntryParentViewAlpha;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 dreamOverlayAlpha;
    public final ChannelFlowTransformLatest dreamOverlayTranslationX;
    public final GlanceableHubToDreamingTransitionViewModel$special$$inlined$map$1 showUmo;
    public final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 windowBlurRadius;

    static {
        int i = Duration.$r8$clinit;
        FROM_GLANCEABLE_HUB_DURATION = DurationKt.toDuration(1, DurationUnit.SECONDS);
    }

    public GlanceableHubToDreamingTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, ConfigurationInteractor configurationInteractor, DaggerReferenceGlobalRootComponent.GlanceableHubBlurComponentFactory glanceableHubBlurComponentFactory) {
        Edge.Companion companion = Edge.Companion;
        SceneKey sceneKey = Scenes.Communal;
        KeyguardState keyguardState = KeyguardState.DREAMING;
        Edge.ContentToState contentToStateCreate = Edge.Companion.create((ContentKey) sceneKey, keyguardState);
        long j = FROM_GLANCEABLE_HUB_DURATION;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM = AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticOutline0.m(KeyguardState.GLANCEABLE_HUB, keyguardState, keyguardTransitionAnimationFlow.m2320setupVtjQ1oo(j, contentToStateCreate));
        this.transitionAnimation = flowBuilderM;
        int i = Duration.$r8$clinit;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        this.dreamOverlayAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilderM, DurationKt.toDuration(167, durationUnit), new AodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda0(), DurationKt.toDuration(167, durationUnit), null, null, null, null, "GLANCEABLE_HUB->DREAMING: dreamOverlayAlpha", 120);
        this.dreamOverlayTranslationX = FlowKt.transformLatest(((ConfigurationInteractorImpl) configurationInteractor).directionalDimensionPixelSize(R.dimen.hub_to_dreaming_transition_dream_overlay_translation_x), new GlanceableHubToDreamingTransitionViewModel$special$$inlined$flatMapLatest$1(null, this));
        final int i2 = 0;
        final int i3 = 1;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilderM, j, new AodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda0(), 0L, null, new Function0() { // from class: com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToDreamingTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float f;
                switch (i2) {
                    case 0:
                        int i4 = GlanceableHubToDreamingTransitionViewModel.$r8$clinit;
                        f = 0.0f;
                        break;
                    default:
                        int i5 = GlanceableHubToDreamingTransitionViewModel.$r8$clinit;
                        f = 1.0f;
                        break;
                }
                return Float.valueOf(f);
            }
        }, new Function0() { // from class: com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToDreamingTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float f;
                switch (i3) {
                    case 0:
                        int i4 = GlanceableHubToDreamingTransitionViewModel.$r8$clinit;
                        f = 0.0f;
                        break;
                    default:
                        int i5 = GlanceableHubToDreamingTransitionViewModel.$r8$clinit;
                        f = 1.0f;
                        break;
                }
                return Float.valueOf(f);
            }
        }, null, null, 204);
        GlanceableHubToDreamingTransitionViewModel$special$$inlined$map$1 glanceableHubToDreamingTransitionViewModel$special$$inlined$map$1 = new GlanceableHubToDreamingTransitionViewModel$special$$inlined$map$1();
        glanceableHubToDreamingTransitionViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default;
        VarHandle.storeStoreFence();
        this.showUmo = glanceableHubToDreamingTransitionViewModel$special$$inlined$map$1;
        this.deviceEntryParentViewAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilderM, DurationKt.toDuration(167, durationUnit), new GlanceableHubToDreamingTransitionViewModel$$ExternalSyntheticLambda2(), 0L, null, new Function0() { // from class: com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToDreamingTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float f;
                switch (i2) {
                    case 0:
                        int i4 = GlanceableHubToDreamingTransitionViewModel.$r8$clinit;
                        f = 0.0f;
                        break;
                    default:
                        int i5 = GlanceableHubToDreamingTransitionViewModel.$r8$clinit;
                        f = 1.0f;
                        break;
                }
                return Float.valueOf(f);
            }
        }, new Function0() { // from class: com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToDreamingTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float f;
                switch (i2) {
                    case 0:
                        int i4 = GlanceableHubToDreamingTransitionViewModel.$r8$clinit;
                        f = 0.0f;
                        break;
                    default:
                        int i5 = GlanceableHubToDreamingTransitionViewModel.$r8$clinit;
                        f = 1.0f;
                        break;
                }
                return Float.valueOf(f);
            }
        }, null, null, 204);
        this.windowBlurRadius = ((DaggerReferenceGlobalRootComponent.GlanceableHubBlurComponentImpl) glanceableHubBlurComponentFactory.create(flowBuilderM)).getBlurProvider().exitBlurRadius;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public final Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition
    public final Flow getWindowBlurRadius() {
        return this.windowBlurRadius;
    }
}
