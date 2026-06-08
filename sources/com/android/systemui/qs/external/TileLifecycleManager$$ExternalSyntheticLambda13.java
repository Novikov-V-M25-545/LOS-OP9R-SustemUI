package com.android.systemui.qs.external;

import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TileLifecycleManager$$ExternalSyntheticLambda13 implements Predicate {
    public /* synthetic */ TileLifecycleManager f$0;
    public /* synthetic */ IBinder f$1;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        TileLifecycleManager tileLifecycleManager = this.f$0;
        IBinder iBinder = this.f$1;
        QSTileServiceWrapper qSTileServiceWrapper = (QSTileServiceWrapper) obj;
        try {
            tileLifecycleManager.mDeviceIdleController.addPowerSaveTempWhitelistApp(tileLifecycleManager.mIntent.getComponent().getPackageName(), tileLifecycleManager.mTempAllowFgsLaunchDuration, tileLifecycleManager.mUser.getIdentifier(), 329, "tile onclick");
        } catch (RemoteException e) {
            Log.d("TileLifecycleManager", "Caught exception trying to add client package to temp allow list", e);
        }
        qSTileServiceWrapper.getClass();
        try {
            qSTileServiceWrapper.mService.onClick(iBinder);
            return true;
        } catch (Exception e2) {
            Log.d("IQSTileServiceWrapper", "Caught exception from TileService", e2);
            return false;
        }
    }
}
