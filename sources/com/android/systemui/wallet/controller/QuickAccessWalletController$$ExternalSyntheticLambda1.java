package com.android.systemui.wallet.controller;

import android.service.quickaccesswallet.QuickAccessWalletClient;
import com.android.systemui.wallet.controller.QuickAccessWalletController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QuickAccessWalletController$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ QuickAccessWalletClient.OnWalletCardsRetrievedCallback f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                QuickAccessWalletController quickAccessWalletController = (QuickAccessWalletController) this.f$0;
                QuickAccessWalletClient.OnWalletCardsRetrievedCallback onWalletCardsRetrievedCallback = this.f$1;
                quickAccessWalletController.reCreateWalletClient();
                quickAccessWalletController.updateWalletPreference();
                quickAccessWalletController.queryWalletCards(onWalletCardsRetrievedCallback, 1);
                break;
            default:
                QuickAccessWalletController.AnonymousClass1 anonymousClass1 = (QuickAccessWalletController.AnonymousClass1) this.f$0;
                QuickAccessWalletClient.OnWalletCardsRetrievedCallback onWalletCardsRetrievedCallback2 = this.f$1;
                anonymousClass1.this$0.reCreateWalletClient();
                anonymousClass1.this$0.updateWalletPreference();
                anonymousClass1.this$0.queryWalletCards(onWalletCardsRetrievedCallback2, 1);
                break;
        }
    }
}
