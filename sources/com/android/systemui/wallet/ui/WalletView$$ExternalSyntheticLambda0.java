package com.android.systemui.wallet.ui;

import android.app.BroadcastOptions;
import android.app.PendingIntent;
import android.util.Log;
import android.view.View;
import com.android.systemui.wallet.ui.WalletScreenController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WalletView$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ WalletCardViewInfo f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        WalletCardViewInfo walletCardViewInfo = this.f$0;
        int i = WalletView.$r8$clinit;
        try {
            BroadcastOptions broadcastOptionsMakeBasic = BroadcastOptions.makeBasic();
            broadcastOptionsMakeBasic.setInteractive(true);
            broadcastOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
            ((WalletScreenController.QAWalletCardViewInfo) walletCardViewInfo).mWalletCard.getPendingIntent().send(broadcastOptionsMakeBasic.toBundle());
        } catch (PendingIntent.CanceledException unused) {
            Log.w("WalletView", "Error sending pending intent for wallet card.");
        }
    }
}
