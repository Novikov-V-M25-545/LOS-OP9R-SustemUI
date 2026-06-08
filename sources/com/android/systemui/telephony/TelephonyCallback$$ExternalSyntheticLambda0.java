package com.android.systemui.telephony;

import android.telephony.ServiceState;
import android.telephony.TelephonyCallback;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TelephonyCallback$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ ServiceState f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((TelephonyCallback.ServiceStateListener) obj).onServiceStateChanged(this.f$0);
    }
}
