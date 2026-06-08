package com.android.systemui.recents;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import com.android.systemui.CoreStartable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.shared.recents.ILauncherProxy;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class Recents implements CoreStartable, ConfigurationController.ConfigurationListener, CommandQueue.Callbacks {
    public CommandQueue mCommandQueue;
    public Context mContext;
    public RecentsImplementation mImpl;

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void appTransitionFinished(int i) {
        if (this.mContext.getDisplayId() == i) {
            this.mImpl.getClass();
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void cancelPreloadRecentApps() {
        if (isUserSetup$1()) {
            this.mImpl.getClass();
        }
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        this.mImpl.getClass();
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void hideRecentApps(boolean z, boolean z2) {
        ILauncherProxy iLauncherProxy;
        if (isUserSetup$1() && (iLauncherProxy = ((OverviewProxyRecentsImpl) this.mImpl).mLauncherProxyService.mLauncherProxy) != null) {
            try {
                ILauncherProxy.Stub.Proxy proxy = (ILauncherProxy.Stub.Proxy) iLauncherProxy;
                Parcel parcelObtain = Parcel.obtain(proxy.mRemote);
                try {
                    parcelObtain.writeInterfaceToken("com.android.systemui.shared.recents.ILauncherProxy");
                    parcelObtain.writeBoolean(z);
                    parcelObtain.writeBoolean(z2);
                    proxy.mRemote.transact(9, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            } catch (RemoteException e) {
                Log.e("OverviewProxyRecentsImpl", "Failed to send overview hide event to launcher.", e);
            }
        }
    }

    public final boolean isUserSetup$1() {
        ContentResolver contentResolver = this.mContext.getContentResolver();
        return (Settings.Global.getInt(contentResolver, "device_provisioned", 0) == 0 || Settings.Secure.getInt(contentResolver, "user_setup_complete", 0) == 0) ? false : true;
    }

    @Override // com.android.systemui.CoreStartable
    public final void onBootCompleted() {
        this.mImpl.getClass();
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void preloadRecentApps() {
        if (isUserSetup$1()) {
            this.mImpl.getClass();
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void showRecentApps(boolean z) {
        ILauncherProxy iLauncherProxy;
        if (isUserSetup$1() && (iLauncherProxy = ((OverviewProxyRecentsImpl) this.mImpl).mLauncherProxyService.mLauncherProxy) != null) {
            try {
                ILauncherProxy.Stub.Proxy proxy = (ILauncherProxy.Stub.Proxy) iLauncherProxy;
                Parcel parcelObtain = Parcel.obtain(proxy.mRemote);
                try {
                    parcelObtain.writeInterfaceToken("com.android.systemui.shared.recents.ILauncherProxy");
                    parcelObtain.writeBoolean(z);
                    proxy.mRemote.transact(8, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            } catch (RemoteException e) {
                Log.e("OverviewProxyRecentsImpl", "Failed to send overview show event to launcher.", e);
            }
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.mCommandQueue.addCallback((CommandQueue.Callbacks) this);
        ((OverviewProxyRecentsImpl) this.mImpl).mHandler = new Handler();
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void toggleRecentApps() {
        if (isUserSetup$1()) {
            OverviewProxyRecentsImpl overviewProxyRecentsImpl = (OverviewProxyRecentsImpl) this.mImpl;
            if (overviewProxyRecentsImpl.mLauncherProxyService.mLauncherProxy != null) {
                OverviewProxyRecentsImpl$$ExternalSyntheticLambda0 overviewProxyRecentsImpl$$ExternalSyntheticLambda0 = new OverviewProxyRecentsImpl$$ExternalSyntheticLambda0();
                overviewProxyRecentsImpl$$ExternalSyntheticLambda0.f$0 = overviewProxyRecentsImpl;
                VarHandle.storeStoreFence();
                if (!((KeyguardStateControllerImpl) overviewProxyRecentsImpl.mKeyguardStateController).mShowing) {
                    overviewProxyRecentsImpl$$ExternalSyntheticLambda0.run();
                    return;
                }
                ActivityStarter activityStarter = overviewProxyRecentsImpl.mActivityStarter;
                OverviewProxyRecentsImpl$$ExternalSyntheticLambda1 overviewProxyRecentsImpl$$ExternalSyntheticLambda1 = new OverviewProxyRecentsImpl$$ExternalSyntheticLambda1();
                overviewProxyRecentsImpl$$ExternalSyntheticLambda1.f$0 = overviewProxyRecentsImpl;
                overviewProxyRecentsImpl$$ExternalSyntheticLambda1.f$1 = overviewProxyRecentsImpl$$ExternalSyntheticLambda0;
                VarHandle.storeStoreFence();
                activityStarter.executeRunnableDismissingKeyguard(overviewProxyRecentsImpl$$ExternalSyntheticLambda1, null, true, false, true);
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
    }
}
