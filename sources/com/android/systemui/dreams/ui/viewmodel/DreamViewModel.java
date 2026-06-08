package com.android.systemui.dreams.ui.viewmodel;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.domain.interactor.FromDreamingTransitionInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
import com.android.systemui.keyguard.ui.viewmodel.DreamingToGlanceableHubTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DreamingToLockscreenTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToDreamingTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.GoneToDreamingTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.collections.ArraysKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DreamViewModel extends FlowDumperImpl {
    public final CommunalInteractor communalInteractor;
    public final CommunalSettingsInteractor communalSettingsInteractor;
    public final SafeFlow dreamAlpha;
    public final Flow dreamOverlayAlpha;
    public final Flow dreamOverlayTranslationX;
    public final ChannelFlowTransformLatest dreamOverlayTranslationY;
    public final FromDreamingTransitionInteractor fromDreamingTransitionInteractor;
    public final KeyguardUpdateMonitor keyguardUpdateMonitor;
    public final SafeFlow statusBarAlpha;
    public final DreamingToLockscreenTransitionViewModel toLockscreenTransitionViewModel;
    public final DreamViewModel$special$$inlined$map$1 transitionEnded;
    public final Flow transitioningFromOrToDream;
    public final UserTracker userTracker;

    public DreamViewModel(ConfigurationInteractor configurationInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, GlanceableHubToDreamingTransitionViewModel glanceableHubToDreamingTransitionViewModel, DreamingToGlanceableHubTransitionViewModel dreamingToGlanceableHubTransitionViewModel, LockscreenToDreamingTransitionViewModel lockscreenToDreamingTransitionViewModel, GoneToDreamingTransitionViewModel goneToDreamingTransitionViewModel, DreamingToLockscreenTransitionViewModel dreamingToLockscreenTransitionViewModel, FromDreamingTransitionInteractor fromDreamingTransitionInteractor, CommunalInteractor communalInteractor, CommunalSettingsInteractor communalSettingsInteractor, KeyguardUpdateMonitor keyguardUpdateMonitor, UserTracker userTracker, DumpManager dumpManager) {
        super(dumpManager);
        this.toLockscreenTransitionViewModel = dreamingToLockscreenTransitionViewModel;
        this.fromDreamingTransitionInteractor = fromDreamingTransitionInteractor;
        this.communalInteractor = communalInteractor;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.userTracker = userTracker;
        this.dreamOverlayTranslationX = FlowKt.distinctUntilChanged(FlowKt.merge(dreamingToGlanceableHubTransitionViewModel.dreamOverlayTranslationX, glanceableHubToDreamingTransitionViewModel.dreamOverlayTranslationX));
        this.dreamOverlayTranslationY = FlowKt.transformLatest(((ConfigurationInteractorImpl) configurationInteractor).dimensionPixelSize(R.dimen.dream_overlay_exit_y_offset), new DreamViewModel$special$$inlined$flatMapLatest$1(null, this));
        this.dreamAlpha = (SafeFlow) dumpWhileCollecting(FlowKt.distinctUntilChanged(FlowKt.merge(dreamingToLockscreenTransitionViewModel.dreamOverlayAlpha, (Flow) dreamingToGlanceableHubTransitionViewModel.dreamAlpha$delegate.getValue())), "dreamAlpha");
        this.dreamOverlayAlpha = FlowKt.distinctUntilChanged(FlowKt.merge(dreamingToLockscreenTransitionViewModel.dreamOverlayAlpha, dreamingToGlanceableHubTransitionViewModel.dreamOverlayAlpha, glanceableHubToDreamingTransitionViewModel.dreamOverlayAlpha));
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.DREAMING;
        Flow flowTransition = keyguardTransitionInteractor.transition(Edge.Companion.create$default(keyguardState, null, 2));
        DreamViewModel$special$$inlined$map$1 dreamViewModel$special$$inlined$map$1 = new DreamViewModel$special$$inlined$map$1(1);
        dreamViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransition;
        VarHandle.storeStoreFence();
        this.transitionEnded = dreamViewModel$special$$inlined$map$1;
        StateFlow stateFlow = keyguardTransitionInteractor.startedKeyguardTransitionStep;
        DreamViewModel$special$$inlined$map$1 dreamViewModel$special$$inlined$map$12 = new DreamViewModel$special$$inlined$map$1(0);
        dreamViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = stateFlow;
        VarHandle.storeStoreFence();
        this.transitioningFromOrToDream = FlowKt.distinctUntilChanged(BooleanFlowOperators.any(ArraysKt.asIterable(new Flow[]{dreamViewModel$special$$inlined$map$12, keyguardTransitionInteractor.isInTransition(Edge.Companion.create$default(keyguardState, null, 2), null)})));
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 = dreamingToLockscreenTransitionViewModel.statusBarAlpha;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$12 = lockscreenToDreamingTransitionViewModel.statusBarAlpha;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$13 = goneToDreamingTransitionViewModel.statusBarAlpha;
        DreamViewModel$special$$inlined$map$1 dreamViewModel$special$$inlined$map$13 = new DreamViewModel$special$$inlined$map$1(2);
        dreamViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = dreamViewModel$special$$inlined$map$1;
        VarHandle.storeStoreFence();
        this.statusBarAlpha = (SafeFlow) dumpWhileCollecting(FlowKt.distinctUntilChanged(FlowKt.merge(keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$12, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$13, dreamViewModel$special$$inlined$map$13)), "statusBarAlphaByDream");
    }
}
