package com.android.systemui.shade.data.repository;

import com.android.systemui.display.data.repository.DisplayRepositoryImpl;
import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import com.android.systemui.shade.display.StatusBarTouchShadeDisplayPolicy;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeDisplaysRepositoryImpl {
    public final StateFlowImpl _committedDisplayId;
    public final StateFlowImpl displayId;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 displayIdFromPolicy;
    public final GlobalSettings globalSettings;
    public final ReadonlyStateFlow mirroringEnabled;
    public final ReadonlyStateFlow pendingDisplayId;
    public final ReadonlyStateFlow policy;
    public final SecureSettings secureSettings;

    public ShadeDisplaysRepositoryImpl(GlobalSettings globalSettings, SecureSettings secureSettings, StatusBarTouchShadeDisplayPolicy statusBarTouchShadeDisplayPolicy, CoroutineScope coroutineScope, Set set, KeyguardRepositoryImpl keyguardRepositoryImpl, DisplayRepositoryImpl displayRepositoryImpl) {
        this.globalSettings = globalSettings;
        this.secureSettings = secureSettings;
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(SettingsProxyExt.observerFlow(globalSettings, "shade_display_awareness"), new ShadeDisplaysRepositoryImpl$policy$1(2, null));
        ShadeDisplaysRepositoryImpl$special$$inlined$map$1 shadeDisplaysRepositoryImpl$special$$inlined$map$1 = new ShadeDisplaysRepositoryImpl$special$$inlined$map$1();
        shadeDisplaysRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        shadeDisplaysRepositoryImpl$special$$inlined$map$1.this$0 = this;
        shadeDisplaysRepositoryImpl$special$$inlined$map$1.$policies$inlined = set;
        shadeDisplaysRepositoryImpl$special$$inlined$map$1.$defaultPolicy$inlined = statusBarTouchShadeDisplayPolicy;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(shadeDisplaysRepositoryImpl$special$$inlined$map$1);
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(flowDistinctUntilChanged, coroutineScope, startedEagerly, statusBarTouchShadeDisplayPolicy);
        this.policy = readonlyStateFlowStateIn;
        Flow flowObserverFlow = SettingsProxyExt.observerFlow(secureSettings, "mirror_built_in_display");
        ShadeDisplaysRepositoryImpl$special$$inlined$map$2 shadeDisplaysRepositoryImpl$special$$inlined$map$2 = new ShadeDisplaysRepositoryImpl$special$$inlined$map$2();
        shadeDisplaysRepositoryImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = flowObserverFlow;
        shadeDisplaysRepositoryImpl$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(shadeDisplaysRepositoryImpl$special$$inlined$map$2, coroutineScope, startedEagerly, Boolean.valueOf(secureSettings.getInt(0, "mirror_built_in_display") == 1));
        this.mirroringEnabled = readonlyStateFlowStateIn2;
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = FlowKt.combine(FlowKt.transformLatest(readonlyStateFlowStateIn, new ShadeDisplaysRepositoryImpl$special$$inlined$flatMapLatest$1(3, null)), displayRepositoryImpl.displayRepositoryFromLib.getDisplayIds(), readonlyStateFlowStateIn2, new ShadeDisplaysRepositoryImpl$displayIdFromPolicy$2(4, null));
        this.displayIdFromPolicy = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine;
        this.pendingDisplayId = FlowKt.stateIn(FlowKt.flowCombine(keyguardRepositoryImpl.isKeyguardShowing, flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine, new ShadeDisplaysRepositoryImpl$keyguardAwareDisplayPolicy$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), 0);
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(0);
        this._committedDisplayId = stateFlowImplMutableStateFlow;
        this.displayId = stateFlowImplMutableStateFlow;
    }
}
