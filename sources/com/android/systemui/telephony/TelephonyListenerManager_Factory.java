package com.android.systemui.telephony;

import android.telephony.TelephonyManager;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TelephonyListenerManager_Factory implements Provider {
    public static TelephonyListenerManager newInstance(TelephonyManager telephonyManager, Executor executor, TelephonyCallback telephonyCallback) {
        TelephonyListenerManager telephonyListenerManager = new TelephonyListenerManager();
        telephonyListenerManager.mListening = false;
        telephonyListenerManager.mTelephonyManager = telephonyManager;
        telephonyListenerManager.mExecutor = executor;
        telephonyListenerManager.mTelephonyCallback = telephonyCallback;
        VarHandle.storeStoreFence();
        return telephonyListenerManager;
    }
}
