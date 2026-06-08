package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.EventsInit;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.MergeKt;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.PartialNameTag;
import com.android.systemui.statusbar.pipeline.mobile.data.model.DataConnectionState;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda8 implements Function1 {
    public /* synthetic */ EventsInit f$0;
    public /* synthetic */ EventsInit f$1;
    public /* synthetic */ DemoMobileConnectionRepositoryKairos f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        EventsInit eventsInit = this.f$0;
        EventsInit eventsInit2 = this.f$1;
        DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos = this.f$2;
        EventsInit map = EventsKt.map(MergeKt.mergeLeft(eventsInit, eventsInit2), new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3(12));
        DataConnectionState dataConnectionState = DataConnectionState.Disconnected;
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(0);
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31.f$0 = demoMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        return ((BuildScopeImpl) ((BuildScope) obj)).stateScope.holdState(map, dataConnectionState, PartialNameTag.m2300boximpl(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31));
    }
}
