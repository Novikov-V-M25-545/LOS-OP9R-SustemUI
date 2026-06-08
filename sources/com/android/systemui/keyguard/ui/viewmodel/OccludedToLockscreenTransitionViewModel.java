package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda3;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.keyguard.domain.interactor.FromOccludedTransitionInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class OccludedToLockscreenTransitionViewModel implements DeviceEntryIconTransition {
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 deviceEntryBackgroundViewAlpha;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 deviceEntryParentViewAlpha;
    public final ChannelLimitedFlowMerge lockscreenAlpha;
    public final ChannelFlowTransformLatest lockscreenTranslationY;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 shortcutsAlpha;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 statusBarAlpha;
    public final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    public OccludedToLockscreenTransitionViewModel(ConfigurationInteractor configurationInteractor, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, KeyguardInteractor keyguardInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor) {
        long j = FromOccludedTransitionInteractor.TO_LOCKSCREEN_DURATION;
        Edge.Companion companion = Edge.Companion;
        SceneKey sceneKey = Scenes.Occluded;
        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM = AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticOutline0.m(KeyguardState.OCCLUDED, keyguardState, keyguardTransitionAnimationFlow.m2320setupVtjQ1oo(j, Edge.Companion.create((ContentKey) sceneKey, keyguardState)));
        this.transitionAnimation = flowBuilderM;
        this.lockscreenTranslationY = FlowKt.transformLatest(((ConfigurationInteractorImpl) configurationInteractor).dimensionPixelSize(R.dimen.occluded_to_lockscreen_transition_lockscreen_translation_y), new OccludedToLockscreenTransitionViewModel$special$$inlined$flatMapLatest$1(null, this));
        int i = Duration.$r8$clinit;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        this.shortcutsAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilderM, DurationKt.toDuration(250, durationUnit), new AodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda0(), 0L, null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, null, 236);
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilderM, DurationKt.toDuration(250, durationUnit), new AodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda0(), DurationKt.toDuration(233, durationUnit), null, null, null, null, null, 248);
        SafeFlow safeFlowPairwise = com.android.systemui.util.kotlin.FlowKt.pairwise(keyguardInteractor.isKeyguardOccluded);
        OccludedToLockscreenTransitionViewModel$special$$inlined$filter$1 occludedToLockscreenTransitionViewModel$special$$inlined$filter$1 = new OccludedToLockscreenTransitionViewModel$special$$inlined$filter$1();
        occludedToLockscreenTransitionViewModel$special$$inlined$filter$1.$this_unsafeTransform$inlined = safeFlowPairwise;
        occludedToLockscreenTransitionViewModel$special$$inlined$filter$1.$keyguardTransitionInteractor$inlined = keyguardTransitionInteractor;
        VarHandle.storeStoreFence();
        OccludedToLockscreenTransitionViewModel$special$$inlined$map$1 occludedToLockscreenTransitionViewModel$special$$inlined$map$1 = new OccludedToLockscreenTransitionViewModel$special$$inlined$map$1();
        occludedToLockscreenTransitionViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = occludedToLockscreenTransitionViewModel$special$$inlined$filter$1;
        VarHandle.storeStoreFence();
        this.lockscreenAlpha = FlowKt.merge(keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default, occludedToLockscreenTransitionViewModel$special$$inlined$map$1);
        this.statusBarAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilderM, j, new DozingToGoneTransitionViewModel$$ExternalSyntheticLambda0(), 0L, null, new OccludedToLockscreenTransitionViewModel$$ExternalSyntheticLambda0(), new OccludedToLockscreenTransitionViewModel$$ExternalSyntheticLambda0(), null, null, 204);
        this.deviceEntryBackgroundViewAlpha = flowBuilderM.immediatelyTransitionTo(1.0f);
        this.deviceEntryParentViewAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilderM, DurationKt.toDuration(250, durationUnit), new AodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda0(), DurationKt.toDuration(233, durationUnit), null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda3(), null, null, null, 232);
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public final Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }
}
