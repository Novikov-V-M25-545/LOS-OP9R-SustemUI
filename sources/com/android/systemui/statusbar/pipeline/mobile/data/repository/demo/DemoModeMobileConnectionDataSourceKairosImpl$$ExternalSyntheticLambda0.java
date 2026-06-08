package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.PartialNameTag;
import com.android.systemui.kairos.util.TaggingKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DemoModeMobileConnectionDataSourceKairosImpl$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ DemoModeMobileConnectionDataSourceKairosImpl f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DemoModeMobileConnectionDataSourceKairosImpl$special$$inlined$map$1 demoModeMobileConnectionDataSourceKairosImpl$special$$inlined$map$1 = this.f$0._mobileCommands;
        PartialNameTag partialNameTagNameTag = TaggingKt.nameTag("DemoModeMobileConnectionDataSourceKairosImpl.mobileEvents");
        BuildScopeImpl buildScopeImpl = (BuildScopeImpl) ((BuildScope) obj);
        buildScopeImpl.getClass();
        return BuildScopeKt.toEvents(buildScopeImpl, TaggingKt.toNameData(partialNameTagNameTag, "Flow.toEvents"), demoModeMobileConnectionDataSourceKairosImpl$special$$inlined$map$1);
    }
}
