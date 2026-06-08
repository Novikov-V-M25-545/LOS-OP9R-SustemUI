package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda51 implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        FullMobileConnectionRepositoryKairos.DumpCache dumpCache = new FullMobileConnectionRepositoryKairos.DumpCache();
        dumpCache.isCarrierMerged = zBooleanValue;
        dumpCache.activeRepo = (MobileConnectionRepositoryKairos) obj3;
        VarHandle.storeStoreFence();
        return dumpCache;
    }
}
