package com.android.systemui.statusbar.connectivity;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class CallbackHandler extends Handler implements SignalCallback {
    public static final SimpleDateFormat SSDF = new SimpleDateFormat("MM-dd HH:mm:ss.SSS");
    public final ArrayList mEmergencyListeners;
    public final String[] mHistory;
    public int mHistoryIndex;
    public String mLastCallback;
    public final ArrayList mSignalCallbacks;

    public CallbackHandler(Looper looper) {
        super(looper);
        this.mEmergencyListeners = new ArrayList();
        this.mSignalCallbacks = new ArrayList();
        this.mHistory = new String[64];
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = 0;
        switch (message.what) {
            case 0:
                ArrayList arrayList = this.mEmergencyListeners;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((CallbackHandler) obj).obtainMessage(0, message.arg1 != 0 ? 1 : 0, 0).sendToTarget();
                }
                break;
            case 1:
                ArrayList arrayList2 = this.mSignalCallbacks;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    ((SignalCallback) obj2).setSubs((List) message.obj);
                }
                break;
            case 2:
                ArrayList arrayList3 = this.mSignalCallbacks;
                int size3 = arrayList3.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj3 = arrayList3.get(i3);
                    i3++;
                    ((SignalCallback) obj3).setNoSims(message.arg1 != 0, message.arg2 != 0);
                }
                break;
            case 3:
                ArrayList arrayList4 = this.mSignalCallbacks;
                int size4 = arrayList4.size();
                while (i < size4) {
                    Object obj4 = arrayList4.get(i);
                    i++;
                    ((SignalCallback) obj4).setEthernetIndicators((IconState) message.obj);
                }
                break;
            case 4:
                ArrayList arrayList5 = this.mSignalCallbacks;
                int size5 = arrayList5.size();
                while (i < size5) {
                    Object obj5 = arrayList5.get(i);
                    i++;
                    ((SignalCallback) obj5).setIsAirplaneMode((IconState) message.obj);
                }
                break;
            case 5:
                ArrayList arrayList6 = this.mSignalCallbacks;
                int size6 = arrayList6.size();
                int i4 = 0;
                while (i4 < size6) {
                    Object obj6 = arrayList6.get(i4);
                    i4++;
                    ((SignalCallback) obj6).setMobileDataEnabled(message.arg1 != 0);
                }
                break;
            case 6:
                if (message.arg1 == 0) {
                    this.mEmergencyListeners.remove((CallbackHandler) message.obj);
                } else {
                    this.mEmergencyListeners.add((CallbackHandler) message.obj);
                }
                break;
            case 7:
                if (message.arg1 == 0) {
                    this.mSignalCallbacks.remove((SignalCallback) message.obj);
                } else {
                    this.mSignalCallbacks.add((SignalCallback) message.obj);
                }
                break;
        }
    }

    public final void recordLastCallback(String str) {
        int i = this.mHistoryIndex;
        this.mHistory[i] = str;
        this.mHistoryIndex = (i + 1) % 64;
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalCallback
    public final void setConnectivityStatus(boolean z, boolean z2, boolean z3) {
        StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m("setConnectivityStatus: noDefaultNetwork=", ",noValidatedNetwork=", ",noNetworksAvailable=", z, z2);
        sbM.append(z3);
        String string = sbM.toString();
        if (!string.equals(this.mLastCallback)) {
            this.mLastCallback = string;
            recordLastCallback(SSDF.format(Long.valueOf(System.currentTimeMillis())) + "," + string + ",");
        }
        CallbackHandler$$ExternalSyntheticLambda1 callbackHandler$$ExternalSyntheticLambda1 = new CallbackHandler$$ExternalSyntheticLambda1();
        callbackHandler$$ExternalSyntheticLambda1.f$0 = this;
        callbackHandler$$ExternalSyntheticLambda1.f$1 = z;
        callbackHandler$$ExternalSyntheticLambda1.f$2 = z2;
        callbackHandler$$ExternalSyntheticLambda1.f$3 = z3;
        VarHandle.storeStoreFence();
        post(callbackHandler$$ExternalSyntheticLambda1);
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalCallback
    public final void setEthernetIndicators(IconState iconState) {
        recordLastCallback(SSDF.format(Long.valueOf(System.currentTimeMillis())) + ",setEthernetIndicators: icon=" + iconState);
        obtainMessage(3, iconState).sendToTarget();
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalCallback
    public final void setIsAirplaneMode(IconState iconState) {
        String str = "setIsAirplaneMode: icon=" + iconState;
        if (!str.equals(this.mLastCallback)) {
            this.mLastCallback = str;
            recordLastCallback(SSDF.format(Long.valueOf(System.currentTimeMillis())) + "," + str + ",");
        }
        obtainMessage(4, iconState).sendToTarget();
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalCallback
    public final void setMobileDataEnabled(boolean z) {
        obtainMessage(5, z ? 1 : 0, 0).sendToTarget();
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalCallback
    public final void setMobileDataIndicators(MobileDataIndicators mobileDataIndicators) {
        recordLastCallback(SSDF.format(Long.valueOf(System.currentTimeMillis())) + "," + mobileDataIndicators);
        CallbackHandler$$ExternalSyntheticLambda0 callbackHandler$$ExternalSyntheticLambda0 = new CallbackHandler$$ExternalSyntheticLambda0(0);
        callbackHandler$$ExternalSyntheticLambda0.f$0 = this;
        callbackHandler$$ExternalSyntheticLambda0.f$1 = mobileDataIndicators;
        VarHandle.storeStoreFence();
        post(callbackHandler$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalCallback
    public final void setNoSims(boolean z, boolean z2) {
        obtainMessage(2, z ? 1 : 0, z2 ? 1 : 0).sendToTarget();
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalCallback
    public final void setSubs(List list) {
        StringBuilder sb = new StringBuilder("setSubs: subs=");
        sb.append(list == null ? "" : list.toString());
        String string = sb.toString();
        if (!string.equals(this.mLastCallback)) {
            this.mLastCallback = string;
            recordLastCallback(SSDF.format(Long.valueOf(System.currentTimeMillis())) + "," + string + ",");
        }
        obtainMessage(1, list).sendToTarget();
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalCallback
    public final void setWifiIndicators(WifiIndicators wifiIndicators) {
        recordLastCallback(SSDF.format(Long.valueOf(System.currentTimeMillis())) + "," + wifiIndicators);
        CallbackHandler$$ExternalSyntheticLambda0 callbackHandler$$ExternalSyntheticLambda0 = new CallbackHandler$$ExternalSyntheticLambda0(1);
        callbackHandler$$ExternalSyntheticLambda0.f$0 = this;
        callbackHandler$$ExternalSyntheticLambda0.f$1 = wifiIndicators;
        VarHandle.storeStoreFence();
        post(callbackHandler$$ExternalSyntheticLambda0);
    }
}
