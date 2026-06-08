package com.android.systemui.statusbar.connectivity;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NetworkControllerImpl$$ExternalSyntheticLambda12 implements Runnable {
    public /* synthetic */ NetworkControllerImpl f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        NetworkControllerImpl networkControllerImpl = this.f$0;
        networkControllerImpl.mUserSetup = this.f$1;
        for (int i = 0; i < networkControllerImpl.mMobileSignalControllers.size(); i++) {
            MobileSignalController mobileSignalController = (MobileSignalController) networkControllerImpl.mMobileSignalControllers.valueAt(i);
            ((MobileState) mobileSignalController.mCurrentState).userSetup = networkControllerImpl.mUserSetup;
            mobileSignalController.notifyListenersIfNecessary();
        }
    }
}
