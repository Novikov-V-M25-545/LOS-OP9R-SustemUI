package com.android.systemui.topwindoweffects.data.repository;

import android.R;
import android.content.Context;
import android.hardware.input.InputManager;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SqueezeEffectRepositoryImpl {
    public final StateFlowImpl _isPowerButtonLongPressed;
    public final Context context;
    public final GlobalSettings globalSettings;
    public final InputManager inputManager;
    public final Flow isEffectEnabled;
    public boolean isPowerButtonDownAndPowerKeySingleGestureActive;
    public final ReadonlyStateFlow isPowerButtonLongPressed;
    public final Flow isPowerButtonPressedAsSingleGesture;
    public final InvocationEffectPreferencesImpl preferences;

    public SqueezeEffectRepositoryImpl(Context context, GlobalSettings globalSettings, InputManager inputManager, CoroutineContext coroutineContext, Executor executor, InvocationEffectPreferencesImpl invocationEffectPreferencesImpl) {
        this.context = context;
        this.globalSettings = globalSettings;
        this.inputManager = inputManager;
        this.preferences = invocationEffectPreferencesImpl;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._isPowerButtonLongPressed = stateFlowImplMutableStateFlow;
        this.isPowerButtonLongPressed = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        ReadonlyStateFlow readonlyStateFlow = invocationEffectPreferencesImpl.isInvocationEffectEnabledByAssistant;
        SqueezeEffectRepositoryImpl$special$$inlined$map$1 squeezeEffectRepositoryImpl$special$$inlined$map$1 = new SqueezeEffectRepositoryImpl$special$$inlined$map$1();
        squeezeEffectRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.isEffectEnabled = FlowKt.distinctUntilChanged(FlowKt.flowOn(squeezeEffectRepositoryImpl$special$$inlined$map$1, coroutineContext));
        this.isPowerButtonPressedAsSingleGesture = FlowKt.distinctUntilChanged(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new SqueezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1(this, executor, null)), coroutineContext));
    }

    public final long getInvocationEffectInitialDelayMillis() {
        return Math.max(0L, getLongPressPowerDurationFromSettings() - 500) + 150;
    }

    public final long getLongPressPowerDurationFromSettings() {
        return this.globalSettings.getInt(this.context.getResources().getInteger(R.integer.config_maximumScreenDimDuration), "power_button_long_press_duration_ms");
    }

    public final void setEnabled(boolean z) {
        InvocationEffectPreferencesImpl invocationEffectPreferencesImpl = this.preferences;
        long inwardAnimationPaddingDurationMillis = invocationEffectPreferencesImpl.getInwardAnimationPaddingDurationMillis();
        long outwardAnimationDurationMillis = invocationEffectPreferencesImpl.getOutwardAnimationDurationMillis();
        InvocationEffectPreferences$Config invocationEffectPreferences$Config = new InvocationEffectPreferences$Config();
        invocationEffectPreferences$Config.isEnabled = z;
        invocationEffectPreferences$Config.inwardsEffectDurationPadding = inwardAnimationPaddingDurationMillis;
        invocationEffectPreferences$Config.outwardsEffectDuration = outwardAnimationDurationMillis;
        VarHandle.storeStoreFence();
        BuildersKt.launch$default(invocationEffectPreferencesImpl.bgScope, invocationEffectPreferencesImpl.coroutineContext, null, new InvocationEffectPreferencesImpl$setInvocationEffectConfig$1(invocationEffectPreferencesImpl, !invocationEffectPreferencesImpl.isCurrentUserAndAssistantPersisted(), invocationEffectPreferences$Config, null), 2);
    }
}
