package com.android.systemui.statusbar.connectivity;

import android.util.Log;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NetworkControllerImpl$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ NetworkControllerImpl$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                NetworkControllerImpl networkControllerImpl = (NetworkControllerImpl) obj;
                if (networkControllerImpl.mLastServiceState == null) {
                    networkControllerImpl.mLastServiceState = networkControllerImpl.mPhone.getServiceState();
                    if (networkControllerImpl.mMobileSignalControllers.size() == 0) {
                        networkControllerImpl.recalculateEmergency();
                    }
                }
                break;
            case 1:
                boolean z = NetworkControllerImpl.DEBUG;
                ((NetworkControllerImpl) obj).updateConnectivity();
                break;
            case 2:
                NetworkControllerImpl networkControllerImpl2 = (NetworkControllerImpl) obj;
                networkControllerImpl2.mInternetDialogManager.create(networkControllerImpl2.mAccessPoints.canConfigMobileData(), networkControllerImpl2.mAccessPoints.canConfigWifi(), null);
                break;
            case 3:
                ((NetworkControllerImpl) obj).recalculateEmergency();
                break;
            case 4:
                NetworkControllerImpl networkControllerImpl3 = (NetworkControllerImpl) obj;
                if (NetworkControllerImpl.DEBUG) {
                    networkControllerImpl3.getClass();
                    Log.d("NetworkController", ": mClearForceValidated");
                }
                networkControllerImpl3.mForceCellularValidated = false;
                networkControllerImpl3.updateConnectivity();
                break;
            case 5:
                boolean z2 = NetworkControllerImpl.DEBUG;
                ((NetworkControllerImpl) obj).registerListeners();
                break;
            case 6:
                ((NetworkControllerImpl) obj).handleConfigurationChanged();
                break;
            default:
                WifiSignalController wifiSignalController = (WifiSignalController) obj;
                wifiSignalController.getClass();
                WifiSignalController$$ExternalSyntheticLambda0 wifiSignalController$$ExternalSyntheticLambda0 = new WifiSignalController$$ExternalSyntheticLambda0(1);
                wifiSignalController$$ExternalSyntheticLambda0.f$0 = wifiSignalController;
                VarHandle.storeStoreFence();
                wifiSignalController.doInBackground(wifiSignalController$$ExternalSyntheticLambda0);
                break;
        }
    }
}
