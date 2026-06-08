package com.android.systemui.telephony;

import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TelephonyCallback_Factory implements Provider {
    public static TelephonyCallback newInstance() {
        TelephonyCallback telephonyCallback = new TelephonyCallback();
        telephonyCallback.mActiveDataSubscriptionIdListeners = new ArrayList();
        telephonyCallback.mCallStateListeners = new ArrayList();
        telephonyCallback.mServiceStateListeners = new ArrayList();
        VarHandle.storeStoreFence();
        return telephonyCallback;
    }
}
