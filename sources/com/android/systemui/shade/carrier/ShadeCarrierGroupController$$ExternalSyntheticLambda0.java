package com.android.systemui.shade.carrier;

import com.android.keyguard.CarrierTextManager;
import com.android.systemui.shade.carrier.ShadeCarrierGroupController;
import com.android.systemui.statusbar.connectivity.NetworkControllerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShadeCarrierGroupController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShadeCarrierGroupController f$0;

    public /* synthetic */ ShadeCarrierGroupController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ShadeCarrierGroupController shadeCarrierGroupController = this.f$0;
        switch (i) {
            case 0:
                CarrierTextManager carrierTextManager = shadeCarrierGroupController.mCarrierTextManager;
                ShadeCarrierGroupController.AnonymousClass1 anonymousClass1 = shadeCarrierGroupController.mSignalCallback;
                NetworkControllerImpl networkControllerImpl = shadeCarrierGroupController.mNetworkController;
                if (!shadeCarrierGroupController.mListening) {
                    networkControllerImpl.removeCallback(anonymousClass1);
                    carrierTextManager.setListening(null);
                } else {
                    if (networkControllerImpl.mPhone.getPhoneType() != 0) {
                        networkControllerImpl.addCallback(anonymousClass1);
                    }
                    carrierTextManager.setListening(shadeCarrierGroupController.mCallback);
                }
                break;
            default:
                shadeCarrierGroupController.handleUpdateState();
                break;
        }
    }
}
