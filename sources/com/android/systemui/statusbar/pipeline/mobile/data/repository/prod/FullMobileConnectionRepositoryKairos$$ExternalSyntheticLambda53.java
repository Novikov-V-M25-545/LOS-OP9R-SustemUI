package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda53 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FullMobileConnectionRepositoryKairos f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos = this.f$0;
        switch (i) {
            case 0:
                fullMobileConnectionRepositoryKairos.dumpCache = (FullMobileConnectionRepositoryKairos.DumpCache) obj2;
                return Unit.INSTANCE;
            default:
                BuildScope buildScope = (BuildScope) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    return fullMobileConnectionRepositoryKairos.mobileRepo;
                }
                MobileConnectionRepositoryKairosFactoryImpl$create$1$1$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosFactoryImpl$create$1$1$$ExternalSyntheticLambda0 = fullMobileConnectionRepositoryKairos.carrierMergedRepoSpec;
                BuildScopeImpl buildScopeImpl = (BuildScopeImpl) buildScope;
                buildScopeImpl.getClass();
                return (MobileConnectionRepositoryKairos) mobileConnectionRepositoryKairosFactoryImpl$create$1$1$$ExternalSyntheticLambda0.invoke(buildScopeImpl);
        }
    }
}
