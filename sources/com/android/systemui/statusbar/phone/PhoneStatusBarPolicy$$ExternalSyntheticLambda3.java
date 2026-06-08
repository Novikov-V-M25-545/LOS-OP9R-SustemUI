package com.android.systemui.statusbar.phone;

import android.os.Handler;
import androidx.lifecycle.Observer;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PhoneStatusBarPolicy$$ExternalSyntheticLambda3 implements Observer {
    public /* synthetic */ PhoneStatusBarPolicy f$0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        PhoneStatusBarPolicy phoneStatusBarPolicy = this.f$0;
        Handler handler = phoneStatusBarPolicy.mHandler;
        PhoneStatusBarPolicy$$ExternalSyntheticLambda0 phoneStatusBarPolicy$$ExternalSyntheticLambda0 = new PhoneStatusBarPolicy$$ExternalSyntheticLambda0(2);
        phoneStatusBarPolicy$$ExternalSyntheticLambda0.f$0 = phoneStatusBarPolicy;
        VarHandle.storeStoreFence();
        handler.post(phoneStatusBarPolicy$$ExternalSyntheticLambda0);
    }
}
