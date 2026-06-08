package com.android.systemui.navigationbar;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.navigationbar.TaskbarDelegate;
import com.android.systemui.shared.recents.ILauncherProxy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TaskbarDelegate$4$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ TaskbarDelegate.AnonymousClass3 f$0;
    public /* synthetic */ float f$1;

    @Override // java.lang.Runnable
    public final void run() {
        TaskbarDelegate.AnonymousClass3 anonymousClass3 = this.f$0;
        float f = this.f$1;
        LauncherProxyService launcherProxyService = anonymousClass3.this$0.mLauncherProxyService;
        launcherProxyService.getClass();
        try {
            ILauncherProxy iLauncherProxy = launcherProxyService.mLauncherProxy;
            if (iLauncherProxy == null) {
                Log.e("LauncherProxyService", "Failed to get launcher proxy to update nav buttons dark intensity");
                return;
            }
            ILauncherProxy.Stub.Proxy proxy = (ILauncherProxy.Stub.Proxy) iLauncherProxy;
            Parcel parcelObtain = Parcel.obtain(proxy.mRemote);
            try {
                parcelObtain.writeInterfaceToken("com.android.systemui.shared.recents.ILauncherProxy");
                parcelObtain.writeFloat(f);
                proxy.mRemote.transact(23, parcelObtain, null, 1);
            } finally {
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            Log.e("LauncherProxyService", "Failed to call onNavButtonsDarkIntensityChanged()", e);
        }
    }
}
