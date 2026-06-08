package com.android.systemui.statusbar.pipeline.wifi.data.repository.demo;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.PartialNameTag;
import com.android.systemui.kairos.util.TaggingKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.ReadonlySharedFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DemoModeWifiDataSourceKairos$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ DemoModeWifiDataSourceKairos f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ReadonlySharedFlow readonlySharedFlow = this.f$0.unwrapped.wifiEvents;
        PartialNameTag partialNameTagNameTag = TaggingKt.nameTag("DemoModeWifiDataSourceKairos.wifiEvents");
        BuildScopeImpl buildScopeImpl = (BuildScopeImpl) ((BuildScope) obj);
        buildScopeImpl.getClass();
        Events events = BuildScopeKt.toEvents(buildScopeImpl, TaggingKt.toNameData(partialNameTagNameTag, "Flow.toEvents"), readonlySharedFlow);
        BuildScope.observeSync$default(buildScopeImpl, events, null, 3);
        return events;
    }
}
