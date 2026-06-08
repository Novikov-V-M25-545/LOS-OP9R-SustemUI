package com.android.systemui.keyguard.ui.viewmodel;

import com.android.app.tracing.FlowTracing;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancePosition;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.collections.MapsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardQuickAffordancesCombinedViewModel {
    public final Flow areQuickAffordancesFullyOpaque;
    public final Flow endButton;
    public final ChannelLimitedFlowMerge fadeInAlpha;
    public final ChannelLimitedFlowMerge fadeOutAlpha;
    public final KeyguardInteractor keyguardInteractor;
    public final StateFlowImpl previewAffordances;
    public final StateFlowImpl previewMode = StateFlowKt.MutableStateFlow(new PreviewMode(false, false));
    public final KeyguardQuickAffordanceInteractor quickAffordanceInteractor;
    public final StateFlowImpl selectedPreviewSlotId;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 shadeExpansionAlpha;
    public final Flow startButton;
    public final ReadonlyStateFlow transitionAlpha;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PreviewMode {
        public final boolean isInPreviewMode;
        public final boolean shouldHighlightSelectedAffordance;

        public PreviewMode(boolean z, boolean z2) {
            this.isInPreviewMode = z;
            this.shouldHighlightSelectedAffordance = z2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PreviewMode)) {
                return false;
            }
            PreviewMode previewMode = (PreviewMode) obj;
            return this.isInPreviewMode == previewMode.isInPreviewMode && this.shouldHighlightSelectedAffordance == previewMode.shouldHighlightSelectedAffordance;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.shouldHighlightSelectedAffordance) + (Boolean.hashCode(this.isInPreviewMode) * 31);
        }

        public final String toString() {
            return "PreviewMode(isInPreviewMode=" + this.isInPreviewMode + ", shouldHighlightSelectedAffordance=" + this.shouldHighlightSelectedAffordance + ")";
        }
    }

    public KeyguardQuickAffordancesCombinedViewModel(CoroutineScope coroutineScope, KeyguardQuickAffordanceInteractor keyguardQuickAffordanceInteractor, KeyguardInteractor keyguardInteractor, ShadeInteractor shadeInteractor, AodToLockscreenTransitionViewModel aodToLockscreenTransitionViewModel, DozingToLockscreenTransitionViewModel dozingToLockscreenTransitionViewModel, DreamingToLockscreenTransitionViewModel dreamingToLockscreenTransitionViewModel, GoneToLockscreenTransitionViewModel goneToLockscreenTransitionViewModel, OccludedToLockscreenTransitionViewModel occludedToLockscreenTransitionViewModel, OffToLockscreenTransitionViewModel offToLockscreenTransitionViewModel, PrimaryBouncerToLockscreenTransitionViewModel primaryBouncerToLockscreenTransitionViewModel, GlanceableHubToLockscreenTransitionViewModel glanceableHubToLockscreenTransitionViewModel, LockscreenToAodTransitionViewModel lockscreenToAodTransitionViewModel, LockscreenToDozingTransitionViewModel lockscreenToDozingTransitionViewModel, LockscreenToDreamingTransitionViewModel lockscreenToDreamingTransitionViewModel, LockscreenToGoneTransitionViewModel lockscreenToGoneTransitionViewModel, LockscreenToOccludedTransitionViewModel lockscreenToOccludedTransitionViewModel, LockscreenToPrimaryBouncerTransitionViewModel lockscreenToPrimaryBouncerTransitionViewModel, LockscreenToGlanceableHubTransitionViewModel lockscreenToGlanceableHubTransitionViewModel, KeyguardTransitionInteractor keyguardTransitionInteractor) {
        this.quickAffordanceInteractor = keyguardQuickAffordanceInteractor;
        this.keyguardInteractor = keyguardInteractor;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(keyguardTransitionInteractor.isFinishedIn(KeyguardState.LOCKSCREEN), ((ShadeInteractorImpl) shadeInteractor).baseShadeInteractor.getAnyExpansion(), new KeyguardQuickAffordancesCombinedViewModel$shadeExpansionAlpha$1(3, null));
        this.shadeExpansionAlpha = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        this.selectedPreviewSlotId = StateFlowKt.MutableStateFlow("bottom_start");
        ChannelLimitedFlowMerge channelLimitedFlowMergeMerge = FlowKt.merge(aodToLockscreenTransitionViewModel.shortcutsAlpha, dozingToLockscreenTransitionViewModel.shortcutsAlpha, dreamingToLockscreenTransitionViewModel.shortcutsAlpha, goneToLockscreenTransitionViewModel.shortcutsAlpha, occludedToLockscreenTransitionViewModel.shortcutsAlpha, offToLockscreenTransitionViewModel.shortcutsAlpha, primaryBouncerToLockscreenTransitionViewModel.shortcutsAlpha, glanceableHubToLockscreenTransitionViewModel.shortcutsAlpha);
        this.fadeInAlpha = channelLimitedFlowMergeMerge;
        ChannelLimitedFlowMerge channelLimitedFlowMergeMerge2 = FlowKt.merge(lockscreenToAodTransitionViewModel.shortcutsAlpha, lockscreenToDozingTransitionViewModel.shortcutsAlpha, lockscreenToDreamingTransitionViewModel.shortcutsAlpha, lockscreenToGoneTransitionViewModel.shortcutsAlpha, lockscreenToOccludedTransitionViewModel.shortcutsAlpha, lockscreenToPrimaryBouncerTransitionViewModel.shortcutsAlpha, lockscreenToGlanceableHubTransitionViewModel.shortcutsAlpha, flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine);
        this.fadeOutAlpha = channelLimitedFlowMergeMerge2;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(FlowExtKt.traceAs(FlowKt.merge(channelLimitedFlowMergeMerge, channelLimitedFlowMergeMerge2), "transitionAlpha"), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Float.valueOf(0.0f));
        this.transitionAlpha = readonlyStateFlowStateIn;
        KeyguardQuickAffordancesCombinedViewModel$special$$inlined$map$1 keyguardQuickAffordancesCombinedViewModel$special$$inlined$map$1 = new KeyguardQuickAffordancesCombinedViewModel$special$$inlined$map$1();
        keyguardQuickAffordancesCombinedViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        VarHandle.storeStoreFence();
        this.areQuickAffordancesFullyOpaque = FlowKt.distinctUntilChanged(keyguardQuickAffordancesCombinedViewModel$special$$inlined$map$1);
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
        this.previewAffordances = stateFlowImplMutableStateFlow;
        this.startButton = LatestConflatedKt.flatMapLatestConflated(stateFlowImplMutableStateFlow, new KeyguardQuickAffordancesCombinedViewModel$startButton$1(this, null));
        this.endButton = LatestConflatedKt.flatMapLatestConflated(stateFlowImplMutableStateFlow, new KeyguardQuickAffordancesCombinedViewModel$endButton$1(this, null));
    }

    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 button(KeyguardQuickAffordancePosition keyguardQuickAffordancePosition, String str) {
        FlowTracing flowTracing = FlowTracing.INSTANCE;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(this.previewMode, new KeyguardQuickAffordancesCombinedViewModel$button$$inlined$flatMapLatest$1(null, this, keyguardQuickAffordancePosition, str));
        KeyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda0 keyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda0 = new KeyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda0();
        keyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda0.f$0 = keyguardQuickAffordancePosition;
        VarHandle.storeStoreFence();
        return FlowTracing.traceEmissionCount$default(channelFlowTransformLatestTransformLatest, keyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda0);
    }

    public final void enablePreviewMode(String str, boolean z) {
        PreviewMode previewMode = new PreviewMode(true, z);
        if (str == null) {
            str = "bottom_start";
        }
        StateFlowImpl stateFlowImpl = this.selectedPreviewSlotId;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, str);
        StateFlowImpl stateFlowImpl2 = this.previewMode;
        stateFlowImpl2.getClass();
        stateFlowImpl2.updateState(null, previewMode);
    }

    public final Icon nonTintedIcon(Icon icon) {
        if (icon instanceof Icon.Loaded) {
            ((Icon.Loaded) icon).drawable.setTintList(null);
        }
        return icon;
    }
}
