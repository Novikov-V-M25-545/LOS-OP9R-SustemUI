package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.log.table.DiffableExtensionsKairosKt;
import com.android.systemui.statusbar.pipeline.airplane.data.repository.impl.AirplaneModeRepositoryImpl;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ WifiRepository f$0;
    public /* synthetic */ MobileConnectionsRepositoryKairosImpl f$1;
    public /* synthetic */ AirplaneModeRepositoryImpl f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        WifiRepository wifiRepository = this.f$0;
        MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl = this.f$1;
        BuildScopeImpl buildScopeImpl = (BuildScopeImpl) ((BuildScope) obj);
        StateInit stateInitCombine = CombineKt.combine(buildScopeImpl.toState(wifiRepository.getWifiNetwork(), TaggingKt.nameTag("MobileConnectionsRepositoryKairos.wifiNetwork")), mobileConnectionsRepositoryKairosImpl.defaultConnections, buildScopeImpl.toState(this.f$2.isAirplaneMode, TaggingKt.nameTag("MobileConnectionsRepositoryKairos.isAirplaneMode")), new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda32());
        DiffableExtensionsKairosKt.logIntDiffsForTable(buildScopeImpl, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.carrierMergedSubId"), stateInitCombine, mobileConnectionsRepositoryKairosImpl.tableLogger, "Repo", "carrierMergedSubId");
        return stateInitCombine;
    }
}
