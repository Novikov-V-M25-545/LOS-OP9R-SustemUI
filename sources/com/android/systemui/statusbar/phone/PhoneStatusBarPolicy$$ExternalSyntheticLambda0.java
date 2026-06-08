package com.android.systemui.statusbar.phone;

import android.app.ActivityTaskManager;
import android.os.RemoteException;
import android.util.Log;
import com.android.systemui.statusbar.phone.PhoneStatusBarPolicy;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PhoneStatusBarPolicy$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PhoneStatusBarPolicy f$0;

    public /* synthetic */ PhoneStatusBarPolicy$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        PhoneStatusBarPolicy phoneStatusBarPolicy = this.f$0;
        switch (i) {
            case 0:
                PhoneStatusBarPolicy.AnonymousClass2 anonymousClass2 = phoneStatusBarPolicy.mNetworkCallback;
                try {
                    int lastResumedActivityUid = ActivityTaskManager.getService().getLastResumedActivityUid();
                    if (phoneStatusBarPolicy.mLastResumedActivityUid != lastResumedActivityUid) {
                        phoneStatusBarPolicy.mLastResumedActivityUid = lastResumedActivityUid;
                        try {
                            phoneStatusBarPolicy.mConnectivityManager.unregisterNetworkCallback(anonymousClass2);
                            break;
                        } catch (IllegalArgumentException unused) {
                        }
                        phoneStatusBarPolicy.mConnectivityManager.registerDefaultNetworkCallbackForUid(lastResumedActivityUid, anonymousClass2, phoneStatusBarPolicy.mHandler);
                    }
                } catch (RemoteException e) {
                    Log.w("PhoneStatusBarPolicy", "registerBlockedStatusChangedCallbackForLastResumedActivityUid", e);
                    return;
                }
                break;
            case 1:
                phoneStatusBarPolicy.getClass();
                try {
                    int lastResumedActivityUserId = ActivityTaskManager.getService().getLastResumedActivityUserId();
                    int userStatusBarIconResId = phoneStatusBarPolicy.mUserManager.isProfile(lastResumedActivityUserId) ? phoneStatusBarPolicy.mUserManager.getUserStatusBarIconResId(lastResumedActivityUserId) : 0;
                    Executor executor = phoneStatusBarPolicy.mMainExecutor;
                    PhoneStatusBarPolicy$$ExternalSyntheticLambda2 phoneStatusBarPolicy$$ExternalSyntheticLambda2 = new PhoneStatusBarPolicy$$ExternalSyntheticLambda2(0);
                    phoneStatusBarPolicy$$ExternalSyntheticLambda2.f$0 = phoneStatusBarPolicy;
                    phoneStatusBarPolicy$$ExternalSyntheticLambda2.f$1 = userStatusBarIconResId;
                    phoneStatusBarPolicy$$ExternalSyntheticLambda2.f$2 = lastResumedActivityUserId;
                    VarHandle.storeStoreFence();
                    executor.execute(phoneStatusBarPolicy$$ExternalSyntheticLambda2);
                } catch (RemoteException e2) {
                    Log.w("PhoneStatusBarPolicy", "updateProfileIcon: ", e2);
                    return;
                }
                break;
            default:
                phoneStatusBarPolicy.updateVolumeZen();
                break;
        }
    }
}
