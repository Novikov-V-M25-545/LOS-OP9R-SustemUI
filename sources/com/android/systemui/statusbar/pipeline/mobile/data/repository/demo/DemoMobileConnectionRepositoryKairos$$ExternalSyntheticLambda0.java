package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.EventsInit;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.PartialNameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.log.table.DiffableExtensionsKairosKt;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.model.FakeNetworkEventModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ DemoMobileConnectionRepositoryKairos f$1;

    public /* synthetic */ DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                EventsInit eventsInit = (EventsInit) this.f$0;
                DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos = this.f$1;
                FakeNetworkEventModel.Mobile mobile = demoMobileConnectionRepositoryKairos.initialState;
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(4);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31.f$0 = demoMobileConnectionRepositoryKairos;
                VarHandle.storeStoreFence();
                boolean z = TaggingKt.TaggingEnabled;
                return ((BuildScopeImpl) ((BuildScope) obj)).stateScope.holdState(eventsInit, mobile, PartialNameTag.m2300boximpl(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31));
            case 1:
                EventsInit eventsInit2 = (EventsInit) this.f$0;
                DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos2 = this.f$1;
                BuildScope buildScope = (BuildScope) obj;
                EventsInit map = EventsKt.map(eventsInit2, new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3(14));
                Boolean bool = Boolean.FALSE;
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda312 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(5);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda312.f$0 = demoMobileConnectionRepositoryKairos2;
                VarHandle.storeStoreFence();
                State stateHoldState = ((BuildScopeImpl) buildScope).stateScope.holdState(map, bool, PartialNameTag.m2300boximpl(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda312));
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda313 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(6);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda313.f$0 = demoMobileConnectionRepositoryKairos2;
                VarHandle.storeStoreFence();
                DiffableExtensionsKairosKt.logBooleanDiffsForTable(buildScope, PartialNameTag.m2300boximpl(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda313), stateHoldState, demoMobileConnectionRepositoryKairos2.tableLogBuffer, "", "isNtn");
                return stateHoldState;
            default:
                State state = (State) this.f$0;
                DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos3 = this.f$1;
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda314 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(2);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda314.f$0 = demoMobileConnectionRepositoryKairos3;
                VarHandle.storeStoreFence();
                boolean z2 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda314), state, demoMobileConnectionRepositoryKairos3.tableLogBuffer, "");
                return Unit.INSTANCE;
        }
    }
}
