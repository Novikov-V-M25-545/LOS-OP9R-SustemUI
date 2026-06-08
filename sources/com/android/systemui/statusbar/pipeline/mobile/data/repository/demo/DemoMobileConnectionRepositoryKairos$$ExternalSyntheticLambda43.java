package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.systemui.kairos.TransactionScope;
import com.android.systemui.kairos.util.Either;
import com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.model.FakeNetworkEventModel;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda43 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DemoMobileConnectionRepositoryKairos f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SignalIcon$MobileIconGroup signalIcon$MobileIconGroup;
        int i = this.$r8$classId;
        DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos = this.f$0;
        TransactionScope transactionScope = (TransactionScope) obj;
        switch (i) {
            case 0:
                Object objSample = transactionScope.sample(demoMobileConnectionRepositoryKairos.lastMobileEvent);
                Either.First first = new Either.First();
                first.value = objSample;
                VarHandle.storeStoreFence();
                return first;
            default:
                Either either = (Either) obj2;
                FakeNetworkEventModel.Mobile mobile = (FakeNetworkEventModel.Mobile) (either instanceof Either.First ? ((Either.First) either).value : null);
                if (mobile == null || (signalIcon$MobileIconGroup = mobile.dataType) == null) {
                    return ResolvedNetworkType.CarrierMergedNetworkType.INSTANCE;
                }
                String str = (String) ((Map) transactionScope.sample(demoMobileConnectionRepositoryKairos.mobileMappingsReverseLookup)).get(signalIcon$MobileIconGroup);
                if (str == null) {
                    str = "dis";
                }
                return new ResolvedNetworkType.DefaultNetworkType(str);
        }
    }
}
