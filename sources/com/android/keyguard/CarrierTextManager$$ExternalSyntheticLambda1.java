package com.android.keyguard;

import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CarrierTextManager$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ CarrierTextManager f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Executor f$2;

    @Override // java.lang.Runnable
    public final void run() {
        CarrierTextManager carrierTextManager = this.f$0;
        boolean z = this.f$1;
        Executor executor = this.f$2;
        if (!z) {
            carrierTextManager.getClass();
            return;
        }
        if (carrierTextManager.mNetworkSupported.compareAndSet(false, z)) {
            carrierTextManager.handleSetListening(carrierTextManager.mCarrierTextCallback);
            CarrierTextManager$$ExternalSyntheticLambda7 carrierTextManager$$ExternalSyntheticLambda7 = new CarrierTextManager$$ExternalSyntheticLambda7(0);
            carrierTextManager$$ExternalSyntheticLambda7.f$0 = carrierTextManager;
            VarHandle.storeStoreFence();
            executor.execute(carrierTextManager$$ExternalSyntheticLambda7);
        }
    }
}
