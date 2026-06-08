package com.android.systemui.statusbar.connectivity;

import android.telephony.TelephonyCallback;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NetworkControllerImpl$$ExternalSyntheticLambda6 implements TelephonyCallback.ActiveDataSubscriptionIdListener {
    public /* synthetic */ NetworkControllerImpl f$0;

    @Override // android.telephony.TelephonyCallback.ActiveDataSubscriptionIdListener
    public final void onActiveDataSubscriptionIdChanged(int i) {
        NetworkControllerImpl networkControllerImpl = this.f$0;
        Executor executor = networkControllerImpl.mBgExecutor;
        NetworkControllerImpl$$ExternalSyntheticLambda11 networkControllerImpl$$ExternalSyntheticLambda11 = new NetworkControllerImpl$$ExternalSyntheticLambda11();
        networkControllerImpl$$ExternalSyntheticLambda11.f$0 = networkControllerImpl;
        networkControllerImpl$$ExternalSyntheticLambda11.f$1 = i;
        VarHandle.storeStoreFence();
        executor.execute(networkControllerImpl$$ExternalSyntheticLambda11);
    }
}
