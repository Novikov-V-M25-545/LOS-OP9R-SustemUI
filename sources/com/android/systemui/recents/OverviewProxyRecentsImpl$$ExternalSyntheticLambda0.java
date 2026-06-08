package com.android.systemui.recents;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.shared.recents.ILauncherProxy;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class OverviewProxyRecentsImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ OverviewProxyRecentsImpl f$0;

    @Override // java.lang.Runnable
    public final void run() {
        LauncherProxyService launcherProxyService = this.f$0.mLauncherProxyService;
        try {
            ILauncherProxy iLauncherProxy = launcherProxyService.mLauncherProxy;
            if (iLauncherProxy != null) {
                ILauncherProxy.Stub.Proxy proxy = (ILauncherProxy.Stub.Proxy) iLauncherProxy;
                Parcel parcelObtain = Parcel.obtain(proxy.mRemote);
                try {
                    parcelObtain.writeInterfaceToken("com.android.systemui.shared.recents.ILauncherProxy");
                    proxy.mRemote.transact(7, parcelObtain, null, 1);
                    parcelObtain.recycle();
                    for (int size = ((ArrayList) launcherProxyService.mConnectionCallbacks).size() - 1; size >= 0; size--) {
                        ((LauncherProxyService.LauncherProxyListener) ((ArrayList) launcherProxyService.mConnectionCallbacks).get(size)).onToggleRecentApps();
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }
        } catch (RemoteException e) {
            Log.e("OverviewProxyRecentsImpl", "Cannot send toggle recents through proxy service.", e);
        }
    }
}
