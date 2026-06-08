package com.android.systemui.qs.tiles.dialog;

import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class InternetDialogDelegateLegacy$$ExternalSyntheticLambda17 implements Function1 {
    public /* synthetic */ InternetDialogDelegateLegacy f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InternetDialogDelegateLegacy internetDialogDelegateLegacy = this.f$0;
        boolean z = this.f$1;
        if (!((Boolean) obj).booleanValue()) {
            internetDialogDelegateLegacy.mWiFiToggle.setChecked(!z);
            return null;
        }
        InternetDetailsContentController internetDetailsContentController = internetDialogDelegateLegacy.mInternetDetailsContentController;
        if (internetDetailsContentController.isWifiEnabled() == z) {
            return null;
        }
        WifiStateWorker wifiStateWorker = internetDetailsContentController.mWifiStateWorker;
        DelayableExecutor delayableExecutor = wifiStateWorker.mBackgroundExecutor;
        WifiStateWorker$$ExternalSyntheticLambda1 wifiStateWorker$$ExternalSyntheticLambda1 = new WifiStateWorker$$ExternalSyntheticLambda1();
        wifiStateWorker$$ExternalSyntheticLambda1.f$0 = wifiStateWorker;
        wifiStateWorker$$ExternalSyntheticLambda1.f$1 = z;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(wifiStateWorker$$ExternalSyntheticLambda1);
        return null;
    }
}
