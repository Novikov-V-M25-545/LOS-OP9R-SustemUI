package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.FilterKt;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.IncrementalKt;
import com.android.systemui.kairos.MergeKt;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda6 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DemoMobileConnectionsRepositoryKairos f$0;

    public /* synthetic */ DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        DemoMobileConnectionsRepositoryKairos demoMobileConnectionsRepositoryKairos = this.f$0;
        BuildScope buildScope = (BuildScope) obj;
        switch (i) {
            case 0:
                return ((BuildScopeImpl) buildScope).stateScope.holdState(MergeKt.mergeLeft(EventsKt.mapCheap(demoMobileConnectionsRepositoryKairos.mobileEventsWithSubId, new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda1(3)), EventsKt.mapCheap(demoMobileConnectionsRepositoryKairos.carrierMergedEvents, new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda1(4))), null, TaggingKt.nameTag("DemoMobileConnectionsRepositoryKairos.lastSeenSubId"));
            case 1:
                Incremental incrementalAsIncremental$default = IncrementalKt.asIncremental$default(demoMobileConnectionsRepositoryKairos.subscriptionsById);
                DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0 demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0 = new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0(2);
                demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0.f$0 = demoMobileConnectionsRepositoryKairos;
                VarHandle.storeStoreFence();
                return BuildScope.applyLatestSpecForKey$default(buildScope, IncrementalKt.mapValues(incrementalAsIncremental$default, demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0), TaggingKt.nameTag("DemoMobileConnectionsRepositoryKairos.reposBySubId"));
            default:
                return ((BuildScopeImpl) buildScope).stateScope.holdState(MergeKt.mergeLeft(EventsKt.mapCheap(demoMobileConnectionsRepositoryKairos.carrierMergedEvents, new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda1(5)), EventsKt.map(FilterKt.filter(demoMobileConnectionsRepositoryKairos.wifiDataSource.wifiEvents, TaggingKt.toNameData(TaggingKt.nameTag("Events.filter"), "Events.filter"), new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda1(6)), new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda1(7))), null, TaggingKt.nameTag("DemoMobileConnectionsRepositoryKairos.activeCarrierMergedSubscription"));
        }
    }
}
