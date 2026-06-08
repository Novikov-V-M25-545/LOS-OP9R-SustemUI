package com.android.systemui.telephony;

import android.telephony.ServiceState;
import android.telephony.TelephonyCallback;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TelephonyCallback extends android.telephony.TelephonyCallback implements TelephonyCallback.ActiveDataSubscriptionIdListener, TelephonyCallback.CallStateListener, TelephonyCallback.ServiceStateListener {
    public List mActiveDataSubscriptionIdListeners;
    public List mCallStateListeners;
    public List mServiceStateListeners;

    @Override // android.telephony.TelephonyCallback.ActiveDataSubscriptionIdListener
    public final void onActiveDataSubscriptionIdChanged(int i) {
        ArrayList arrayList;
        synchronized (this.mActiveDataSubscriptionIdListeners) {
            arrayList = new ArrayList(this.mActiveDataSubscriptionIdListeners);
        }
        TelephonyCallback$$ExternalSyntheticLambda1 telephonyCallback$$ExternalSyntheticLambda1 = new TelephonyCallback$$ExternalSyntheticLambda1(1);
        telephonyCallback$$ExternalSyntheticLambda1.f$0 = i;
        VarHandle.storeStoreFence();
        arrayList.forEach(telephonyCallback$$ExternalSyntheticLambda1);
    }

    @Override // android.telephony.TelephonyCallback.CallStateListener
    public final void onCallStateChanged(int i) {
        ArrayList arrayList;
        synchronized (this.mCallStateListeners) {
            arrayList = new ArrayList(this.mCallStateListeners);
        }
        TelephonyCallback$$ExternalSyntheticLambda1 telephonyCallback$$ExternalSyntheticLambda1 = new TelephonyCallback$$ExternalSyntheticLambda1(0);
        telephonyCallback$$ExternalSyntheticLambda1.f$0 = i;
        VarHandle.storeStoreFence();
        arrayList.forEach(telephonyCallback$$ExternalSyntheticLambda1);
    }

    @Override // android.telephony.TelephonyCallback.ServiceStateListener
    public final void onServiceStateChanged(ServiceState serviceState) {
        ArrayList arrayList;
        synchronized (this.mServiceStateListeners) {
            arrayList = new ArrayList(this.mServiceStateListeners);
        }
        TelephonyCallback$$ExternalSyntheticLambda0 telephonyCallback$$ExternalSyntheticLambda0 = new TelephonyCallback$$ExternalSyntheticLambda0();
        telephonyCallback$$ExternalSyntheticLambda0.f$0 = serviceState;
        VarHandle.storeStoreFence();
        arrayList.forEach(telephonyCallback$$ExternalSyntheticLambda0);
    }
}
