package com.android.systemui.shade.domain.interactor;

import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.compose.animation.scene.TransitionKey;
import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.domain.interactor.PowerInteractor$special$$inlined$map$1;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.statusbar.disableflags.domain.interactor.DisableFlagsInteractor;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.statusbar.policy.data.repository.UserSetupRepositoryImpl;
import com.android.systemui.statusbar.policy.domain.interactor.DeviceProvisioningInteractor;
import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeInteractorImpl implements ShadeInteractor, BaseShadeInteractor {
    public final BaseShadeInteractor baseShadeInteractor;
    public final ReadonlyStateFlow isAnyFullyExpanded;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 isExpandToQsEnabled;
    public final ReadonlyStateFlow isShadeAnyExpanded;
    public final ReadonlyStateFlow isShadeEnabled;
    public final Flow isShadeFullyCollapsed;
    public final Flow isShadeFullyExpanded;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 isShadeTouchable;
    public final ReadonlyStateFlow isUserInteracting;

    public ShadeInteractorImpl(CoroutineScope coroutineScope, DeviceProvisioningInteractor deviceProvisioningInteractor, DisableFlagsInteractor disableFlagsInteractor, DozeParameters dozeParameters, KeyguardRepositoryImpl keyguardRepositoryImpl, KeyguardTransitionInteractor keyguardTransitionInteractor, PowerInteractor powerInteractor, UserSetupRepositoryImpl userSetupRepositoryImpl, UserSwitcherInteractor userSwitcherInteractor, BaseShadeInteractor baseShadeInteractor, SceneInteractor sceneInteractor) {
        this.baseShadeInteractor = baseShadeInteractor;
        ReadonlyStateFlow readonlyStateFlow = disableFlagsInteractor.disableFlags;
        int i = 0;
        ShadeInteractorImpl$special$$inlined$map$1 shadeInteractorImpl$special$$inlined$map$1 = new ShadeInteractorImpl$special$$inlined$map$1(i);
        shadeInteractorImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        Flow flowTraceAs = FlowExtKt.traceAs(shadeInteractorImpl$special$$inlined$map$1, "isShadeEnabled");
        Boolean bool = Boolean.FALSE;
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(flowTraceAs, coroutineScope, startedEagerly, bool);
        this.isShadeEnabled = readonlyStateFlowStateIn;
        ReadonlyStateFlow readonlyStateFlow2 = disableFlagsInteractor.disableFlags;
        int i2 = 1;
        ShadeInteractorImpl$special$$inlined$map$1 shadeInteractorImpl$special$$inlined$map$12 = new ShadeInteractorImpl$special$$inlined$map$1(i2);
        shadeInteractorImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = readonlyStateFlow2;
        VarHandle.storeStoreFence();
        FlowKt.stateIn(FlowExtKt.traceAs(shadeInteractorImpl$special$$inlined$map$12, "isQsEnabled"), coroutineScope, startedEagerly, bool);
        StateFlow anyExpansion = baseShadeInteractor.getAnyExpansion();
        ShadeInteractorImpl$special$$inlined$map$3 shadeInteractorImpl$special$$inlined$map$3 = new ShadeInteractorImpl$special$$inlined$map$3(i);
        shadeInteractorImpl$special$$inlined$map$3.$this_unsafeTransform$inlined = anyExpansion;
        VarHandle.storeStoreFence();
        this.isAnyFullyExpanded = FlowKt.stateIn(FlowExtKt.traceAs(FlowKt.distinctUntilChanged(shadeInteractorImpl$special$$inlined$map$3), "isAnyFullyExpanded"), coroutineScope, startedEagerly, bool);
        StateFlow shadeExpansion = baseShadeInteractor.getShadeExpansion();
        ShadeInteractorImpl$special$$inlined$map$3 shadeInteractorImpl$special$$inlined$map$32 = new ShadeInteractorImpl$special$$inlined$map$3(i2);
        shadeInteractorImpl$special$$inlined$map$32.$this_unsafeTransform$inlined = shadeExpansion;
        VarHandle.storeStoreFence();
        this.isShadeFullyExpanded = FlowKt.distinctUntilChanged(shadeInteractorImpl$special$$inlined$map$32);
        StateFlow shadeExpansion2 = baseShadeInteractor.getShadeExpansion();
        int i3 = 2;
        ShadeInteractorImpl$special$$inlined$map$3 shadeInteractorImpl$special$$inlined$map$33 = new ShadeInteractorImpl$special$$inlined$map$3(i3);
        shadeInteractorImpl$special$$inlined$map$33.$this_unsafeTransform$inlined = shadeExpansion2;
        VarHandle.storeStoreFence();
        this.isShadeAnyExpanded = FlowKt.stateIn(FlowExtKt.traceAs(shadeInteractorImpl$special$$inlined$map$33, "isShadeAnyExpanded"), coroutineScope, startedEagerly, bool);
        StateFlow shadeExpansion3 = baseShadeInteractor.getShadeExpansion();
        ShadeInteractorImpl$special$$inlined$map$3 shadeInteractorImpl$special$$inlined$map$34 = new ShadeInteractorImpl$special$$inlined$map$3(3);
        shadeInteractorImpl$special$$inlined$map$34.$this_unsafeTransform$inlined = shadeExpansion3;
        VarHandle.storeStoreFence();
        this.isShadeFullyCollapsed = FlowKt.distinctUntilChanged(shadeInteractorImpl$special$$inlined$map$34);
        this.isUserInteracting = FlowKt.stateIn(FlowExtKt.traceAs(FlowKt.combine(baseShadeInteractor.isUserInteractingWithShade(), baseShadeInteractor.isUserInteractingWithQs(), sceneInteractor.isRemoteUserInteractionOngoing, new ShadeInteractorImpl$isUserInteracting$1(4, null)), "isUserInteracting"), coroutineScope, startedEagerly, bool);
        PowerInteractor$special$$inlined$map$1 powerInteractor$special$$inlined$map$1 = powerInteractor.isAsleep;
        Edge.Companion companion = Edge.Companion;
        Edge.StateToState stateToStateCreate$default = Edge.Companion.create$default(null, KeyguardState.AOD, 1);
        String str = KeyguardTransitionInteractor.TAG;
        Flow flowIsInTransition = keyguardTransitionInteractor.isInTransition(stateToStateCreate$default, null);
        Flow flow = keyguardRepositoryImpl.dozeTransitionModel;
        ShadeInteractorImpl$special$$inlined$map$1 shadeInteractorImpl$special$$inlined$map$13 = new ShadeInteractorImpl$special$$inlined$map$1(i3);
        shadeInteractorImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        this.isShadeTouchable = FlowKt.combine(powerInteractor$special$$inlined$map$1, flowIsInTransition, shadeInteractorImpl$special$$inlined$map$13, new ShadeInteractorImpl$isShadeTouchable$2(dozeParameters, null));
        this.isExpandToQsEnabled = FlowKt.combine(disableFlagsInteractor.disableFlags, readonlyStateFlowStateIn, keyguardRepositoryImpl.isDozing, userSetupRepositoryImpl.isUserSetUp, deviceProvisioningInteractor.isDeviceProvisioned, new ShadeInteractorImpl$isExpandToQsEnabled$1(userSwitcherInteractor, null));
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final void collapseEitherShade(String str, TransitionKey transitionKey) {
        this.baseShadeInteractor.collapseEitherShade(str, transitionKey);
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final void collapseNotificationsShade(String str, TransitionKey transitionKey) {
        this.baseShadeInteractor.collapseNotificationsShade(str, transitionKey);
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final void collapseQuickSettingsShade(String str, TransitionKey transitionKey, boolean z) {
        this.baseShadeInteractor.collapseQuickSettingsShade(str, transitionKey, z);
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final void expandNotificationsShade(String str, TransitionKey transitionKey) {
        this.baseShadeInteractor.expandNotificationsShade(str, transitionKey);
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final void expandQuickSettingsShade(String str, TransitionKey transitionKey) {
        this.baseShadeInteractor.expandQuickSettingsShade(str, transitionKey);
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final StateFlow getAnyExpansion() {
        return this.baseShadeInteractor.getAnyExpansion();
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final StateFlow getQsExpansion() {
        return this.baseShadeInteractor.getQsExpansion();
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final StateFlow getShadeExpansion() {
        return this.baseShadeInteractor.getShadeExpansion();
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final StateFlow isAnyExpanded() {
        return this.baseShadeInteractor.isAnyExpanded();
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final StateFlow isNotificationsExpanded() {
        return this.baseShadeInteractor.isNotificationsExpanded();
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final Flow isQsBypassingShade() {
        return this.baseShadeInteractor.isQsBypassingShade();
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final StateFlow isQsExpanded() {
        return this.baseShadeInteractor.isQsExpanded();
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final Flow isQsFullscreen() {
        return this.baseShadeInteractor.isQsFullscreen();
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final Flow isUserInteractingWithQs() {
        return this.baseShadeInteractor.isUserInteractingWithQs();
    }

    @Override // com.android.systemui.shade.domain.interactor.BaseShadeInteractor
    public final Flow isUserInteractingWithShade() {
        return this.baseShadeInteractor.isUserInteractingWithShade();
    }
}
