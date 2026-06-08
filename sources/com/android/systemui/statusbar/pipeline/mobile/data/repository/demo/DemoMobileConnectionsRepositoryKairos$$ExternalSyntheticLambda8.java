package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda8 implements Function1 {
    public /* synthetic */ DemoModeMobileConnectionDataSourceKairosImpl f$0;
    public /* synthetic */ DemoMobileConnectionsRepositoryKairos f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DemoModeMobileConnectionDataSourceKairosImpl demoModeMobileConnectionDataSourceKairosImpl = this.f$0;
        DemoMobileConnectionsRepositoryKairos demoMobileConnectionsRepositoryKairos = this.f$1;
        Events events = demoModeMobileConnectionDataSourceKairosImpl.mobileEvents;
        int i = 1;
        DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0 demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0 = new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0(i);
        demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0.f$0 = demoMobileConnectionsRepositoryKairos;
        VarHandle.storeStoreFence();
        return ((BuildScopeImpl) ((BuildScope) obj)).stateScope.foldState(EventsKt.mapNotNull(events, demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0), EmptySet.INSTANCE, TaggingKt.nameTag("DemoMobileConnectionsRepositoryKairos.activeMobileSubscriptions"), new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda2(i));
    }
}
