package com.android.systemui.telephony;

import android.telephony.TelephonyManager;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TelephonyListenerManager {
    public Executor mExecutor;
    public boolean mListening;
    public TelephonyCallback mTelephonyCallback;
    public TelephonyManager mTelephonyManager;

    public final void updateListening() {
        if (!this.mListening) {
            TelephonyCallback telephonyCallback = this.mTelephonyCallback;
            if (!telephonyCallback.mActiveDataSubscriptionIdListeners.isEmpty() || !telephonyCallback.mCallStateListeners.isEmpty() || !telephonyCallback.mServiceStateListeners.isEmpty()) {
                this.mListening = true;
                this.mTelephonyManager.registerTelephonyCallback(this.mExecutor, this.mTelephonyCallback);
                return;
            }
        }
        if (this.mListening) {
            TelephonyCallback telephonyCallback2 = this.mTelephonyCallback;
            if (telephonyCallback2.mActiveDataSubscriptionIdListeners.isEmpty() && telephonyCallback2.mCallStateListeners.isEmpty() && telephonyCallback2.mServiceStateListeners.isEmpty()) {
                this.mTelephonyManager.unregisterTelephonyCallback(this.mTelephonyCallback);
                this.mListening = false;
            }
        }
    }
}
