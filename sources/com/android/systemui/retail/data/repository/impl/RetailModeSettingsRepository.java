package com.android.systemui.retail.data.repository.impl;

import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RetailModeSettingsRepository {
    public final ReadonlyStateFlow retailMode;

    public RetailModeSettingsRepository(GlobalSettings globalSettings, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope) {
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new RetailModeSettingsRepository$retailMode$1(globalSettings, null)), new RetailModeSettingsRepository$retailMode$2(2, null));
        RetailModeSettingsRepository$special$$inlined$map$1 retailModeSettingsRepository$special$$inlined$map$1 = new RetailModeSettingsRepository$special$$inlined$map$1();
        retailModeSettingsRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        retailModeSettingsRepository$special$$inlined$map$1.$globalSettings$inlined = globalSettings;
        VarHandle.storeStoreFence();
        this.retailMode = FlowKt.stateIn(FlowKt.flowOn(retailModeSettingsRepository$special$$inlined$map$1, coroutineDispatcher), coroutineScope, SharingStarted.Companion.Eagerly, Boolean.FALSE);
    }

    public final boolean getInRetailMode() {
        return ((Boolean) this.retailMode.$$delegate_0.getValue()).booleanValue();
    }
}
