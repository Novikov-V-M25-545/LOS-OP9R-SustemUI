package com.android.systemui.keyguard.data.repository;

import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardSmartspaceRepositoryImpl {
    public final StateFlowImpl _bcSmartspaceVisibility;
    public final ReadonlyStateFlow bcSmartspaceVisibility;
    public final ReadonlyStateFlow isWeatherEnabled;
    public final SecureSettings secureSettings;
    public final UserTracker userTracker;

    public KeyguardSmartspaceRepositoryImpl(SecureSettings secureSettings, UserTracker userTracker, CoroutineScope coroutineScope) {
        this.secureSettings = secureSettings;
        this.userTracker = userTracker;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(8);
        this._bcSmartspaceVisibility = stateFlowImplMutableStateFlow;
        this.bcSmartspaceVisibility = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(SettingsProxyExt.observerFlow(secureSettings, -1, "lockscreen_weather_enabled"), new KeyguardSmartspaceRepositoryImpl$isWeatherEnabled$1(2, null));
        KeyguardSmartspaceRepositoryImpl$special$$inlined$map$1 keyguardSmartspaceRepositoryImpl$special$$inlined$map$1 = new KeyguardSmartspaceRepositoryImpl$special$$inlined$map$1();
        keyguardSmartspaceRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        keyguardSmartspaceRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isWeatherEnabled = FlowKt.stateIn(keyguardSmartspaceRepositoryImpl$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.valueOf(secureSettings.getIntForUser(1, "lockscreen_weather_enabled", ((UserTrackerImpl) userTracker).getUserId()) == 1));
    }
}
