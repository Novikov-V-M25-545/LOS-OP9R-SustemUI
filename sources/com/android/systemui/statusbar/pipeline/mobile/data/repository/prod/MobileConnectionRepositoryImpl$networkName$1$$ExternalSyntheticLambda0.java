package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.net.ConnectivityManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileConnectionRepositoryImpl$networkName$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ MobileConnectionRepositoryImpl$networkName$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                MobileConnectionRepositoryImpl mobileConnectionRepositoryImpl = (MobileConnectionRepositoryImpl) this.f$0;
                mobileConnectionRepositoryImpl.context.unregisterReceiver((MobileConnectionRepositoryImpl$networkName$1$receiver$1) this.f$1);
                break;
            case 1:
                MobileConnectionRepositoryImpl mobileConnectionRepositoryImpl2 = (MobileConnectionRepositoryImpl) this.f$0;
                mobileConnectionRepositoryImpl2.telephonyManager.unregisterTelephonyCallback((MobileConnectionRepositoryImpl$callbackEvents$1$1$callback$1) this.f$1);
                break;
            default:
                ((ConnectivityManager) this.f$0).unregisterNetworkCallback((MobileConnectionRepositoryImpl$hasPrioritizedNetworkCapabilities$1$callback$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
