package com.android.systemui.keyguard.ui.viewmodel;

import com.android.compose.animation.scene.ContentKey;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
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
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DreamingToGlanceableHubTransitionViewModel implements DeviceEntryIconTransition, GlanceableHubTransition {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long TO_GLANCEABLE_HUB_DURATION;
    public final CommunalSettingsInteractor communalSettingsInteractor;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 deviceEntryParentViewAlpha;
    public final Lazy dreamAlpha$delegate;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 dreamOverlayAlpha;
    public final ChannelFlowTransformLatest dreamOverlayTranslationX;
    public final DreamingToGlanceableHubTransitionViewModel$special$$inlined$map$1 showUmo;
    public final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 windowBlurRadius;

    static {
        int i = Duration.$r8$clinit;
        TO_GLANCEABLE_HUB_DURATION = DurationKt.toDuration(1, DurationUnit.SECONDS);
    }

    public DreamingToGlanceableHubTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, ConfigurationInteractor configurationInteractor, DaggerReferenceGlobalRootComponent.GlanceableHubBlurComponentFactory glanceableHubBlurComponentFactory, CommunalSettingsInteractor communalSettingsInteractor) {
        this.communalSettingsInteractor = communalSettingsInteractor;
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.DREAMING;
        Edge.StateToContent stateToContentM2319create = Edge.Companion.m2319create((ContentKey) Scenes.Communal, keyguardState);
        long j = TO_GLANCEABLE_HUB_DURATION;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM = AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticOutline0.m(keyguardState, KeyguardState.GLANCEABLE_HUB, keyguardTransitionAnimationFlow.m2320setupVtjQ1oo(j, stateToContentM2319create));
        this.transitionAnimation = flowBuilderM;
        this.dreamOverlayTranslationX = FlowKt.transformLatest(((ConfigurationInteractorImpl) configurationInteractor).directionalDimensionPixelSize(R.dimen.dreaming_to_hub_transition_dream_overlay_translation_x), new DreamingToGlanceableHubTransitionViewModel$special$$inlined$flatMapLatest$1(null, this));
        DreamingToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda0 dreamingToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda0 = new DreamingToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda0();
        dreamingToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.dreamAlpha$delegate = LazyKt__LazyJVMKt.lazy(dreamingToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda0);
        int i = Duration.$r8$clinit;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        final int i2 = 0;
        this.dreamOverlayAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilderM, DurationKt.toDuration(167, durationUnit), new DreamingToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda1(0), 0L, null, null, null, null, "DREAMING->GLANCEABLE_HUB: dreamOverlayAlpha", 124);
        final int i3 = 1;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilderM, j, new AodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda0(), 0L, null, new Function0() { // from class: com.android.systemui.keyguard.ui.viewmodel.DreamingToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float f;
                switch (i2) {
                    case 0:
                        int i4 = DreamingToGlanceableHubTransitionViewModel.$r8$clinit;
                        f = 0.0f;
                        break;
                    default:
                        int i5 = DreamingToGlanceableHubTransitionViewModel.$r8$clinit;
                        f = 1.0f;
                        break;
                }
                return Float.valueOf(f);
            }
        }, new Function0() { // from class: com.android.systemui.keyguard.ui.viewmodel.DreamingToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float f;
                switch (i3) {
                    case 0:
                        int i4 = DreamingToGlanceableHubTransitionViewModel.$r8$clinit;
                        f = 0.0f;
                        break;
                    default:
                        int i5 = DreamingToGlanceableHubTransitionViewModel.$r8$clinit;
                        f = 1.0f;
                        break;
                }
                return Float.valueOf(f);
            }
        }, null, null, 204);
        DreamingToGlanceableHubTransitionViewModel$special$$inlined$map$1 dreamingToGlanceableHubTransitionViewModel$special$$inlined$map$1 = new DreamingToGlanceableHubTransitionViewModel$special$$inlined$map$1();
        dreamingToGlanceableHubTransitionViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default;
        VarHandle.storeStoreFence();
        this.showUmo = dreamingToGlanceableHubTransitionViewModel$special$$inlined$map$1;
        this.deviceEntryParentViewAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilderM, DurationKt.toDuration(167, durationUnit), new AodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda0(), DurationKt.toDuration(167, durationUnit), null, new Function0() { // from class: com.android.systemui.keyguard.ui.viewmodel.DreamingToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float f;
                switch (i3) {
                    case 0:
                        int i4 = DreamingToGlanceableHubTransitionViewModel.$r8$clinit;
                        f = 0.0f;
                        break;
                    default:
                        int i5 = DreamingToGlanceableHubTransitionViewModel.$r8$clinit;
                        f = 1.0f;
                        break;
                }
                return Float.valueOf(f);
            }
        }, new Function0() { // from class: com.android.systemui.keyguard.ui.viewmodel.DreamingToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float f;
                switch (i3) {
                    case 0:
                        int i4 = DreamingToGlanceableHubTransitionViewModel.$r8$clinit;
                        f = 0.0f;
                        break;
                    default:
                        int i5 = DreamingToGlanceableHubTransitionViewModel.$r8$clinit;
                        f = 1.0f;
                        break;
                }
                return Float.valueOf(f);
            }
        }, null, null, 200);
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
}
