package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ CarrierMergedConnectionRepositoryKairos f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new NetworkNameModel.SimDerived(this.f$0.telephonyManager.getSimOperatorName());
    }
}
