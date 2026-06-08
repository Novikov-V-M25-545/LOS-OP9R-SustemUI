package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.DemoMobileConnectionsRepositoryKairos;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileRepositorySwitcherKairos$$ExternalSyntheticLambda17 implements Function2 {
    public /* synthetic */ MobileRepositorySwitcherKairos f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MobileRepositorySwitcherKairos mobileRepositorySwitcherKairos = this.f$0;
        BuildScope buildScope = (BuildScope) obj;
        if (!((Boolean) obj2).booleanValue()) {
            return mobileRepositorySwitcherKairos.realRepository;
        }
        DemoMobileConnectionsRepositoryKairos demoMobileConnectionsRepositoryKairosCreate = mobileRepositorySwitcherKairos.demoRepositoryFactory.create();
        demoMobileConnectionsRepositoryKairosCreate.activate(buildScope);
        return demoMobileConnectionsRepositoryKairosCreate;
    }
}
