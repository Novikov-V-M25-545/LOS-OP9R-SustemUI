package com.android.systemui.statusbar.pipeline.wifi.data.repository.demo;

import com.android.systemui.KairosActivatable;
import com.android.systemui.KairosActivatableKt;
import com.android.systemui.KairosBuilderImpl;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.Events;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DemoModeWifiDataSourceKairos implements KairosActivatable {
    public final KairosBuilderImpl kairosBuilder;
    public final DemoModeWifiDataSource unwrapped;
    public final Events wifiEvents;

    public DemoModeWifiDataSourceKairos(DemoModeWifiDataSource demoModeWifiDataSource) {
        KairosBuilderImpl kairosBuilderImplKairosBuilder = KairosActivatableKt.kairosBuilder();
        this.unwrapped = demoModeWifiDataSource;
        this.kairosBuilder = kairosBuilderImplKairosBuilder;
        DemoModeWifiDataSourceKairos$$ExternalSyntheticLambda0 demoModeWifiDataSourceKairos$$ExternalSyntheticLambda0 = new DemoModeWifiDataSourceKairos$$ExternalSyntheticLambda0();
        demoModeWifiDataSourceKairos$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.wifiEvents = kairosBuilderImplKairosBuilder.buildEvents(demoModeWifiDataSourceKairos$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.KairosActivatable
    public final void activate(BuildScope buildScope) {
        this.kairosBuilder.activate(buildScope);
    }
}
