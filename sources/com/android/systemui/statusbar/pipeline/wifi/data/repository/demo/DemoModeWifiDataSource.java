package com.android.systemui.statusbar.pipeline.wifi.data.repository.demo;

import com.android.systemui.demomode.DemoModeController;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DemoModeWifiDataSource {
    public final DemoModeWifiDataSource$special$$inlined$map$1 _wifiCommands;
    public final ReadonlySharedFlow wifiEvents;

    public DemoModeWifiDataSource(DemoModeController demoModeController, CoroutineScope coroutineScope) {
        Flow flowDemoFlowForCommand = demoModeController.demoFlowForCommand();
        DemoModeWifiDataSource$special$$inlined$map$1 demoModeWifiDataSource$special$$inlined$map$1 = new DemoModeWifiDataSource$special$$inlined$map$1();
        demoModeWifiDataSource$special$$inlined$map$1.$this_unsafeTransform$inlined = flowDemoFlowForCommand;
        demoModeWifiDataSource$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this._wifiCommands = demoModeWifiDataSource$special$$inlined$map$1;
        this.wifiEvents = FlowKt.shareIn(demoModeWifiDataSource$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), 0);
    }

    public static int toActivity(String str) {
        if (str == null) {
            return 0;
        }
        int iHashCode = str.hashCode();
        return iHashCode != 3365 ? iHashCode != 110414 ? (iHashCode == 100357129 && str.equals("inout")) ? 3 : 0 : !str.equals("out") ? 0 : 2 : !str.equals("in") ? 0 : 1;
    }
}
