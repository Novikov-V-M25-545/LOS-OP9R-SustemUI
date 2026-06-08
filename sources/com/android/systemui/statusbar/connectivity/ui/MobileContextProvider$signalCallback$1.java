package com.android.systemui.statusbar.connectivity.ui;

import android.telephony.SubscriptionInfo;
import com.android.systemui.statusbar.connectivity.SignalCallback;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileContextProvider$signalCallback$1 implements SignalCallback {
    public /* synthetic */ MobileContextProvider this$0;

    @Override // com.android.systemui.statusbar.connectivity.SignalCallback
    public final void setSubs(List list) {
        MobileContextProvider mobileContextProvider = this.this$0;
        mobileContextProvider.subscriptions.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SubscriptionInfo subscriptionInfo = (SubscriptionInfo) it.next();
            mobileContextProvider.subscriptions.put(Integer.valueOf(subscriptionInfo.getSubscriptionId()), subscriptionInfo);
        }
    }
}
