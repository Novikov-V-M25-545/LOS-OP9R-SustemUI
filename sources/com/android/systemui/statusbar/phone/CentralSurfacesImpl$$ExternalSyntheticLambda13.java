package com.android.systemui.statusbar.phone;

import android.os.Binder;
import android.os.RemoteException;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CentralSurfacesImpl$$ExternalSyntheticLambda13 implements Runnable {
    public /* synthetic */ CentralSurfacesImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        CentralSurfacesImpl centralSurfacesImpl = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        centralSurfacesImpl.getClass();
        StatusBarConnectedDisplays.assertInLegacyMode();
        centralSurfacesImpl.mCommandQueue.disable(centralSurfacesImpl.mDisplayId, i, i2, false);
        try {
            Binder binder = new Binder();
            centralSurfacesImpl.mBarService.disable(LineageHardwareManager.FEATURE_ANTI_FLICKER, binder, centralSurfacesImpl.mContext.getPackageName());
            centralSurfacesImpl.mBarService.disable(0, binder, centralSurfacesImpl.mContext.getPackageName());
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
        }
    }
}
