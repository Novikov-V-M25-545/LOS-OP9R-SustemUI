package com.android.systemui.communal.ui.viewmodel;

import com.android.compose.animation.scene.ContentKey;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.communal.util.CommunalColorsImpl;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.viewmodel.DreamingToGlanceableHubTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToDreamingTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToLockscreenTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenToGlanceableHubTransitionViewModel;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import java.lang.invoke.VarHandle;
import kotlin.collections.ArraysKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalTransitionViewModel {
    public final CommunalSceneInteractor communalSceneInteractor;
    public final ReadonlyStateFlow isUmoOnCommunal;
    public final Flow recentsBackgroundColor;
    public final ReadonlyStateFlow showCommunalFromOccluded;
    public final CommunalTransitionViewModel$special$$inlined$map$1 showUmoFromGlanceableHubToOccluded;
    public final CommunalTransitionViewModel$special$$inlined$map$1 showUmoFromOccludedToGlanceableHub;
    public final CommunalTransitionViewModel$special$$inlined$filter$1 transitionFromOccludedEnded;

    public CommunalTransitionViewModel(CoroutineScope coroutineScope, CommunalColorsImpl communalColorsImpl, GlanceableHubToLockscreenTransitionViewModel glanceableHubToLockscreenTransitionViewModel, LockscreenToGlanceableHubTransitionViewModel lockscreenToGlanceableHubTransitionViewModel, DreamingToGlanceableHubTransitionViewModel dreamingToGlanceableHubTransitionViewModel, GlanceableHubToDreamingTransitionViewModel glanceableHubToDreamingTransitionViewModel, CommunalInteractor communalInteractor, CommunalSceneInteractor communalSceneInteractor, CommunalSettingsInteractor communalSettingsInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor) {
        this.communalSceneInteractor = communalSceneInteractor;
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.OCCLUDED;
        KeyguardState keyguardState2 = KeyguardState.GLANCEABLE_HUB;
        Flow flowTransition = keyguardTransitionInteractor.transition(new Edge.StateToState(keyguardState, keyguardState2));
        int i = 0;
        CommunalTransitionViewModel$special$$inlined$filter$1 communalTransitionViewModel$special$$inlined$filter$1 = new CommunalTransitionViewModel$special$$inlined$filter$1(i);
        communalTransitionViewModel$special$$inlined$filter$1.$this_unsafeTransform$inlined = flowTransition;
        VarHandle.storeStoreFence();
        CommunalTransitionViewModel$special$$inlined$map$1 communalTransitionViewModel$special$$inlined$map$1 = new CommunalTransitionViewModel$special$$inlined$map$1(i);
        communalTransitionViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = communalTransitionViewModel$special$$inlined$filter$1;
        VarHandle.storeStoreFence();
        this.showUmoFromOccludedToGlanceableHub = communalTransitionViewModel$special$$inlined$map$1;
        Edge.Companion.create((ContentKey) Scenes.Communal, (KeyguardState) null);
        Flow flowTransition2 = keyguardTransitionInteractor.transition(Edge.Companion.create$default(keyguardState2, null, 2));
        int i2 = 1;
        CommunalTransitionViewModel$special$$inlined$filter$1 communalTransitionViewModel$special$$inlined$filter$12 = new CommunalTransitionViewModel$special$$inlined$filter$1(i2);
        communalTransitionViewModel$special$$inlined$filter$12.$this_unsafeTransform$inlined = flowTransition2;
        VarHandle.storeStoreFence();
        CommunalTransitionViewModel$special$$inlined$map$1 communalTransitionViewModel$special$$inlined$map$12 = new CommunalTransitionViewModel$special$$inlined$map$1(i2);
        communalTransitionViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = communalTransitionViewModel$special$$inlined$filter$12;
        VarHandle.storeStoreFence();
        this.showUmoFromGlanceableHubToOccluded = communalTransitionViewModel$special$$inlined$map$12;
        this.isUmoOnCommunal = FlowKt.stateIn(BooleanFlowOperators.any(ArraysKt.asIterable(new Flow[]{communalSceneInteractor.isIdleOnCommunal, BooleanFlowOperators.allOf(communalSceneInteractor.isCommunalVisible, FlowKt.onStart(FlowKt.merge(lockscreenToGlanceableHubTransitionViewModel.showUmo, glanceableHubToLockscreenTransitionViewModel.showUmo, dreamingToGlanceableHubTransitionViewModel.showUmo, glanceableHubToDreamingTransitionViewModel.showUmo, communalTransitionViewModel$special$$inlined$map$1, communalTransitionViewModel$special$$inlined$map$12), new CommunalTransitionViewModel$isUmoOnCommunal$1(2, null)))})), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.FALSE);
        ReadonlyStateFlow readonlyStateFlow = communalInteractor.showCommunalFromOccluded;
        this.showCommunalFromOccluded = readonlyStateFlow;
        Flow flowTransition3 = keyguardTransitionInteractor.transition(Edge.Companion.create$default(keyguardState, null, 2));
        CommunalTransitionViewModel$special$$inlined$filter$1 communalTransitionViewModel$special$$inlined$filter$13 = new CommunalTransitionViewModel$special$$inlined$filter$1(2);
        communalTransitionViewModel$special$$inlined$filter$13.$this_unsafeTransform$inlined = flowTransition3;
        VarHandle.storeStoreFence();
        this.transitionFromOccludedEnded = communalTransitionViewModel$special$$inlined$filter$13;
        this.recentsBackgroundColor = FlowKt.distinctUntilChanged(FlowKt.combine(readonlyStateFlow, communalColorsImpl.backgroundColor, communalSettingsInteractor.communalBackground, new CommunalTransitionViewModel$recentsBackgroundColor$1(4, null)));
    }
}
