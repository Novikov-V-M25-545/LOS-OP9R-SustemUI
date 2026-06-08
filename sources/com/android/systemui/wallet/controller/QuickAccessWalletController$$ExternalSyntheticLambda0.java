package com.android.systemui.wallet.controller;

import android.app.role.OnRoleHoldersChangedListener;
import android.os.UserHandle;
import android.service.quickaccesswallet.QuickAccessWalletClient;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QuickAccessWalletController$$ExternalSyntheticLambda0 implements OnRoleHoldersChangedListener {
    public /* synthetic */ QuickAccessWalletController f$0;
    public /* synthetic */ QuickAccessWalletClient.OnWalletCardsRetrievedCallback f$1;

    public final void onRoleHoldersChanged(String str, UserHandle userHandle) {
        QuickAccessWalletController quickAccessWalletController = this.f$0;
        QuickAccessWalletClient.OnWalletCardsRetrievedCallback onWalletCardsRetrievedCallback = this.f$1;
        quickAccessWalletController.getClass();
        if (str.equals("android.app.role.WALLET")) {
            Executor executor = quickAccessWalletController.mExecutor;
            QuickAccessWalletController$$ExternalSyntheticLambda1 quickAccessWalletController$$ExternalSyntheticLambda1 = new QuickAccessWalletController$$ExternalSyntheticLambda1(0);
            quickAccessWalletController$$ExternalSyntheticLambda1.f$0 = quickAccessWalletController;
            quickAccessWalletController$$ExternalSyntheticLambda1.f$1 = onWalletCardsRetrievedCallback;
            VarHandle.storeStoreFence();
            executor.execute(quickAccessWalletController$$ExternalSyntheticLambda1);
        }
    }
}
