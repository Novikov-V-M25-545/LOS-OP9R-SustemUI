package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda3;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.keyguard.domain.interactor.FromGlanceableHubTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition;
import com.android.systemui.scene.shared.model.Scenes;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.EmptyFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GlanceableHubToLockscreenTransitionViewModel implements GlanceableHubTransition, DeviceEntryIconTransition {
    public final ChannelFlowTransformLatest deviceEntryBackgroundViewAlpha;
    public final ChannelFlowTransformLatest deviceEntryParentViewAlpha;
    public final ChannelFlowTransformLatest keyguardAlpha;
    public final EmptyFlow keyguardTranslationX;
    public final ChannelFlowTransformLatest notificationAlpha;
    public final FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 notificationTranslationX;
    public final ChannelFlowTransformLatest shortcutsAlpha;
    public final GlanceableHubToLockscreenTransitionViewModel$special$$inlined$map$1 showUmo;
    public final ChannelFlowTransformLatest statusBarAlpha;
    public final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    public final ReadonlyStateFlow willRotateToPortraitInTransition;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 windowBlurRadius;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 zoomOut;

    public GlanceableHubToLockscreenTransitionViewModel(CoroutineScope coroutineScope, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, CommunalSceneInteractor communalSceneInteractor, CommunalSettingsInteractor communalSettingsInteractor, DaggerReferenceGlobalRootComponent.GlanceableHubBlurComponentFactory glanceableHubBlurComponentFactory) {
        Flow flow;
        long j = FromGlanceableHubTransitionInteractor.TO_LOCKSCREEN_DURATION;
        Edge.Companion companion = Edge.Companion;
        SceneKey sceneKey = Scenes.Communal;
        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM = AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticOutline0.m(KeyguardState.GLANCEABLE_HUB, keyguardState, keyguardTransitionAnimationFlow.m2320setupVtjQ1oo(j, Edge.Companion.create((ContentKey) sceneKey, keyguardState)));
        this.transitionAnimation = flowBuilderM;
        if (communalSettingsInteractor.repository.getV2FlagEnabled()) {
            flow = FlowKt.flow(new FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$1(new Flow[]{communalSceneInteractor.isIdleOnCommunal, communalSceneInteractor.willRotateToPortrait}, null, new GlanceableHubToLockscreenTransitionViewModel$willRotateToPortraitInTransition$1(4, null)));
        } else {
            flow = FlowKt.flowOf(Boolean.FALSE);
        }
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(flow, coroutineScope, SharingStarted.Companion.Eagerly, Boolean.FALSE);
        this.willRotateToPortraitInTransition = readonlyStateFlowStateIn;
        this.windowBlurRadius = ((DaggerReferenceGlobalRootComponent.GlanceableHubBlurComponentImpl) glanceableHubBlurComponentFactory.create(flowBuilderM)).getBlurProvider().exitBlurRadius;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(readonlyStateFlowStateIn, new GlanceableHubToLockscreenTransitionViewModel$special$$inlined$flatMapLatest$1(null, this, communalSceneInteractor));
        this.keyguardAlpha = channelFlowTransformLatestTransformLatest;
        GlanceableHubToLockscreenTransitionViewModel$special$$inlined$map$1 glanceableHubToLockscreenTransitionViewModel$special$$inlined$map$1 = new GlanceableHubToLockscreenTransitionViewModel$special$$inlined$map$1();
        glanceableHubToLockscreenTransitionViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = channelFlowTransformLatestTransformLatest;
        VarHandle.storeStoreFence();
        this.showUmo = glanceableHubToLockscreenTransitionViewModel$special$$inlined$map$1;
        this.keyguardTranslationX = EmptyFlow.INSTANCE;
        this.notificationAlpha = channelFlowTransformLatestTransformLatest;
        this.shortcutsAlpha = channelFlowTransformLatestTransformLatest;
        this.statusBarAlpha = channelFlowTransformLatestTransformLatest;
        GlanceableHubToLockscreenTransitionViewModel$special$$inlined$map$2 glanceableHubToLockscreenTransitionViewModel$special$$inlined$map$2 = new GlanceableHubToLockscreenTransitionViewModel$special$$inlined$map$2();
        VarHandle.storeStoreFence();
        this.notificationTranslationX = FlowKt.filterNotNull(glanceableHubToLockscreenTransitionViewModel$special$$inlined$map$2);
        this.deviceEntryBackgroundViewAlpha = channelFlowTransformLatestTransformLatest;
        this.deviceEntryParentViewAlpha = channelFlowTransformLatestTransformLatest;
        this.zoomOut = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilderM, 0L, new GlanceableHubToLockscreenTransitionViewModel$$ExternalSyntheticLambda0(), 0L, null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda3(), new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, "GLANCEABLE_HUB->LOCKSCREEN: zoomOut", 77);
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
}
