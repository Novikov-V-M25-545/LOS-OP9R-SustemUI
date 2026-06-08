package com.android.systemui.qs.tiles.dialog;

import android.os.Handler;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class InternetDialogDelegateLegacy$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ InternetDialogDelegateLegacy f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        InternetDialogDelegateLegacy internetDialogDelegateLegacy = this.f$0;
        boolean z = this.f$1;
        int i = this.f$2;
        if (!z) {
            i = internetDialogDelegateLegacy.mDefaultDataSubId;
        }
        String mobileNetworkSummary = internetDialogDelegateLegacy.mInternetDetailsContentController.getMobileNetworkSummary(i);
        Handler handler = internetDialogDelegateLegacy.mHandler;
        InternetDialogDelegateLegacy$$ExternalSyntheticLambda18 internetDialogDelegateLegacy$$ExternalSyntheticLambda18 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda18(2);
        internetDialogDelegateLegacy$$ExternalSyntheticLambda18.f$1 = internetDialogDelegateLegacy;
        internetDialogDelegateLegacy$$ExternalSyntheticLambda18.f$0 = mobileNetworkSummary;
        VarHandle.storeStoreFence();
        handler.post(internetDialogDelegateLegacy$$ExternalSyntheticLambda18);
    }
}
