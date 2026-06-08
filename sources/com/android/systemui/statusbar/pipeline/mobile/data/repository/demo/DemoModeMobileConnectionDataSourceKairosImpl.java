package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.systemui.KairosActivatable;
import com.android.systemui.KairosActivatableKt;
import com.android.systemui.KairosBuilderImpl;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.Events;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DemoModeMobileConnectionDataSourceKairosImpl implements KairosActivatable {
    public final /* synthetic */ KairosBuilderImpl $$delegate_0;
    public final DemoModeMobileConnectionDataSourceKairosImpl$special$$inlined$map$1 _mobileCommands;
    public final Events mobileEvents;

    public DemoModeMobileConnectionDataSourceKairosImpl(DemoModeController demoModeController) {
        KairosBuilderImpl kairosBuilderImplKairosBuilder = KairosActivatableKt.kairosBuilder();
        this.$$delegate_0 = kairosBuilderImplKairosBuilder;
        Flow flowDemoFlowForCommand = demoModeController.demoFlowForCommand();
        DemoModeMobileConnectionDataSourceKairosImpl$special$$inlined$map$1 demoModeMobileConnectionDataSourceKairosImpl$special$$inlined$map$1 = new DemoModeMobileConnectionDataSourceKairosImpl$special$$inlined$map$1();
        demoModeMobileConnectionDataSourceKairosImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowDemoFlowForCommand;
        demoModeMobileConnectionDataSourceKairosImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this._mobileCommands = demoModeMobileConnectionDataSourceKairosImpl$special$$inlined$map$1;
        DemoModeMobileConnectionDataSourceKairosImpl$$ExternalSyntheticLambda0 demoModeMobileConnectionDataSourceKairosImpl$$ExternalSyntheticLambda0 = new DemoModeMobileConnectionDataSourceKairosImpl$$ExternalSyntheticLambda0();
        demoModeMobileConnectionDataSourceKairosImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mobileEvents = kairosBuilderImplKairosBuilder.buildEvents(demoModeMobileConnectionDataSourceKairosImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.KairosActivatable
    public final void activate(BuildScope buildScope) {
        this.$$delegate_0.activate(buildScope);
    }
}
