package com.android.systemui.util.service;

import android.util.Log;
import com.android.settingslib.mobile.MobileStatusTracker$MobileTelephonyCallback$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserTrackerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ObservableServiceConnection$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ObservableServiceConnection f$0;

    public /* synthetic */ ObservableServiceConnection$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ObservableServiceConnection observableServiceConnection = this.f$0;
        switch (i) {
            case 0:
                observableServiceConnection.onDisconnected(2);
                break;
            case 1:
                observableServiceConnection.onDisconnected(4);
                break;
            case 2:
                observableServiceConnection.getClass();
                boolean zBindServiceAsUser = false;
                try {
                    zBindServiceAsUser = observableServiceConnection.mContext.bindServiceAsUser(observableServiceConnection.mServiceIntent, observableServiceConnection, 1, ((UserTrackerImpl) observableServiceConnection.mUserTracker).getUserHandle());
                    observableServiceConnection.mBoundCalled = true;
                } catch (SecurityException e) {
                    Log.d("ObservableSvcConn", "Could not bind to service", e);
                    observableServiceConnection.mContext.unbindService(observableServiceConnection);
                }
                if (ObservableServiceConnection.DEBUG) {
                    MobileStatusTracker$MobileTelephonyCallback$$ExternalSyntheticOutline0.m("bind. bound:", "ObservableSvcConn", zBindServiceAsUser);
                }
                break;
            case 3:
                observableServiceConnection.onDisconnected(1);
                break;
            default:
                observableServiceConnection.onDisconnected(3);
                break;
        }
    }
}
