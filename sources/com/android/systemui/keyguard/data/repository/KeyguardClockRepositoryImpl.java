package com.android.systemui.keyguard.data.repository;

import android.R;
import android.content.Context;
import com.android.keyguard.ClockEventController;
import com.android.systemui.assist.ui.InvocationLightsView$$ExternalSyntheticOutline0;
import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import com.android.systemui.common.ui.data.repository.ConfigurationRepositoryImpl;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import com.android.systemui.keyguard.shared.model.ClockSize;
import com.android.systemui.keyguard.shared.model.ClockSizeSetting;
import com.android.systemui.shared.clocks.ClockRegistry;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.CallbackFlowBuilder;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardClockRepositoryImpl {
    public final StateFlowImpl _clockSize;
    public final CoroutineDispatcher backgroundDispatcher;
    public final ClockEventController clockEventController;
    public final ClockRegistry clockRegistry;
    public final ReadonlyStateFlow clockSize;
    public final Context context;
    public final ReadonlyStateFlow currentClock;
    public final KeyguardClockRepositoryImpl$special$$inlined$mapNotNull$1 currentClockId;
    public final Flow forcedClockSize;
    public final SecureSettings secureSettings;
    public final ReadonlyStateFlow selectedClockSize;

    public KeyguardClockRepositoryImpl(SecureSettings secureSettings, ClockRegistry clockRegistry, ClockEventController clockEventController, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope, Context context, ConfigurationRepository configurationRepository, FeatureFlagsClassicDebug featureFlagsClassicDebug) {
        Flow flowFlowOf;
        this.secureSettings = secureSettings;
        this.clockRegistry = clockRegistry;
        this.clockEventController = clockEventController;
        this.backgroundDispatcher = coroutineDispatcher;
        this.context = context;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(ClockSize.LARGE);
        this._clockSize = stateFlowImplMutableStateFlow;
        this.clockSize = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        if (featureFlagsClassicDebug.isEnabledInternal(Flags.LOCKSCREEN_ENABLE_LANDSCAPE)) {
            Flow flow = ((ConfigurationRepositoryImpl) configurationRepository).onAnyConfigurationChange;
            KeyguardClockRepositoryImpl$special$$inlined$map$1 keyguardClockRepositoryImpl$special$$inlined$map$1 = new KeyguardClockRepositoryImpl$special$$inlined$map$1(0);
            keyguardClockRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flow;
            keyguardClockRepositoryImpl$special$$inlined$map$1.this$0 = this;
            VarHandle.storeStoreFence();
            flowFlowOf = keyguardClockRepositoryImpl$special$$inlined$map$1;
        } else {
            flowFlowOf = FlowKt.flowOf(null);
        }
        this.forcedClockSize = flowFlowOf;
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(SettingsProxyExt.observerFlow(secureSettings, -1, "lockscreen_use_double_line_clock"), new KeyguardClockRepositoryImpl$selectedClockSize$1(2, null));
        KeyguardClockRepositoryImpl$special$$inlined$map$1 keyguardClockRepositoryImpl$special$$inlined$map$12 = new KeyguardClockRepositoryImpl$special$$inlined$map$1(1);
        keyguardClockRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        keyguardClockRepositoryImpl$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.selectedClockSize = FlowKt.stateIn(keyguardClockRepositoryImpl$special$$inlined$map$12, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), getClockSize());
        CallbackFlowBuilder callbackFlowBuilderCallbackFlow = FlowKt.callbackFlow(new KeyguardClockRepositoryImpl$currentClockId$1(this, null));
        KeyguardClockRepositoryImpl$special$$inlined$mapNotNull$1 keyguardClockRepositoryImpl$special$$inlined$mapNotNull$1 = new KeyguardClockRepositoryImpl$special$$inlined$mapNotNull$1();
        keyguardClockRepositoryImpl$special$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = callbackFlowBuilderCallbackFlow;
        VarHandle.storeStoreFence();
        this.currentClockId = keyguardClockRepositoryImpl$special$$inlined$mapNotNull$1;
        KeyguardClockRepositoryImpl$special$$inlined$map$1 keyguardClockRepositoryImpl$special$$inlined$map$13 = new KeyguardClockRepositoryImpl$special$$inlined$map$1(2);
        keyguardClockRepositoryImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = keyguardClockRepositoryImpl$special$$inlined$mapNotNull$1;
        keyguardClockRepositoryImpl$special$$inlined$map$13.this$0 = this;
        VarHandle.storeStoreFence();
        this.currentClock = FlowKt.stateIn(keyguardClockRepositoryImpl$special$$inlined$map$13, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
    }

    public final ClockSizeSetting getClockSize() {
        ClockSizeSetting.Companion companion = ClockSizeSetting.Companion;
        int intForUser = this.secureSettings.getIntForUser(this.context.getResources().getInteger(R.integer.config_extraFreeKbytesAbsolute), "lockscreen_use_double_line_clock", -2);
        companion.getClass();
        for (ClockSizeSetting clockSizeSetting : ClockSizeSetting.values()) {
            if (clockSizeSetting.getSettingValue() == intForUser) {
                return clockSizeSetting;
            }
        }
        InvocationLightsView$$ExternalSyntheticOutline0.m(intForUser, "Unrecognized clock setting value: ", ClockSizeSetting.TAG);
        return ClockSizeSetting.DYNAMIC;
    }
}
