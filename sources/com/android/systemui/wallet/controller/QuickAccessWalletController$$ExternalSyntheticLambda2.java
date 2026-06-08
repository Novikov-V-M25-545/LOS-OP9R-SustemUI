package com.android.systemui.wallet.controller;

import android.app.PendingIntent;
import android.service.quickaccesswallet.QuickAccessWalletClient;
import com.android.systemui.plugins.ActivityStarter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QuickAccessWalletController$$ExternalSyntheticLambda2 implements QuickAccessWalletClient.GesturePendingIntentCallback {
    public /* synthetic */ QuickAccessWalletController f$0;
    public /* synthetic */ ActivityStarter f$1;

    public final void onGesturePendingIntentRetrieved(PendingIntent pendingIntent) {
        QuickAccessWalletController quickAccessWalletController = this.f$0;
        ActivityStarter activityStarter = this.f$1;
        if (pendingIntent != null) {
            activityStarter.startPendingIntentMaybeDismissingKeyguard(pendingIntent, null, null);
        } else {
            quickAccessWalletController.startQuickAccessUiIntent(activityStarter, null, true);
        }
    }
}
