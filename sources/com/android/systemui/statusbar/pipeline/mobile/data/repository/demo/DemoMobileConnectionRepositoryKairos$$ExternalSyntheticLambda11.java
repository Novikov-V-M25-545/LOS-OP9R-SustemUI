package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.EventsInit;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.MergeKt;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.Either;
import com.android.systemui.kairos.util.PartialNameTag;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.model.FakeNetworkEventModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda11 implements Function1 {
    public /* synthetic */ EventsInit f$0;
    public /* synthetic */ EventsInit f$1;
    public /* synthetic */ EventsInit f$2;
    public /* synthetic */ DemoMobileConnectionRepositoryKairos f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        EventsInit eventsInit = this.f$0;
        EventsInit eventsInit2 = this.f$1;
        EventsInit eventsInit3 = this.f$2;
        DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos = this.f$3;
        EventsInit eventsInitMapCheap = EventsKt.mapCheap(eventsInit, new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3(15));
        EventsInit eventsInitMapCheap2 = EventsKt.mapCheap(eventsInit2, new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3(16));
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda43 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda43 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda43(0);
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda43.f$0 = demoMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        EventsInit eventsInitMergeLeft = MergeKt.mergeLeft(eventsInitMapCheap, eventsInitMapCheap2, EventsKt.mapCheap(eventsInit3, demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda43));
        FakeNetworkEventModel.Mobile mobile = demoMobileConnectionRepositoryKairos.initialState;
        Either.First first = new Either.First();
        first.value = mobile;
        VarHandle.storeStoreFence();
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(8);
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31.f$0 = demoMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        return ((BuildScopeImpl) ((BuildScope) obj)).stateScope.holdState(eventsInitMergeLeft, first, PartialNameTag.m2300boximpl(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31));
    }
}
