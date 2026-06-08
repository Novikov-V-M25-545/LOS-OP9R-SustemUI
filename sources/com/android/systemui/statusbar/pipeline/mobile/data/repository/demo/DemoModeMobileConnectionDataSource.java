package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.systemui.demomode.DemoModeController;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DemoModeMobileConnectionDataSource {
    public final DemoModeMobileConnectionDataSource$special$$inlined$map$1 _mobileCommands;
    public final ReadonlySharedFlow mobileEvents;

    public DemoModeMobileConnectionDataSource(DemoModeController demoModeController, CoroutineScope coroutineScope) {
        Flow flowDemoFlowForCommand = demoModeController.demoFlowForCommand();
        DemoModeMobileConnectionDataSource$special$$inlined$map$1 demoModeMobileConnectionDataSource$special$$inlined$map$1 = new DemoModeMobileConnectionDataSource$special$$inlined$map$1();
        demoModeMobileConnectionDataSource$special$$inlined$map$1.$this_unsafeTransform$inlined = flowDemoFlowForCommand;
        demoModeMobileConnectionDataSource$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this._mobileCommands = demoModeMobileConnectionDataSource$special$$inlined$map$1;
        this.mobileEvents = FlowKt.shareIn(demoModeMobileConnectionDataSource$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), 0);
    }
}
