package com.android.systemui.wallet.ui;

import android.service.quickaccesswallet.GetWalletCardsError;
import android.text.TextUtils;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WalletScreenController$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ WalletScreenController f$0;
    public /* synthetic */ GetWalletCardsError f$1;

    @Override // java.lang.Runnable
    public final void run() {
        WalletScreenController walletScreenController = this.f$0;
        GetWalletCardsError getWalletCardsError = this.f$1;
        if (walletScreenController.mIsDismissed) {
            return;
        }
        WalletView walletView = walletScreenController.mWalletView;
        CharSequence message = getWalletCardsError.getMessage();
        walletView.getClass();
        if (TextUtils.isEmpty(message)) {
            message = walletView.getResources().getText(R.string.wallet_error_generic);
        }
        walletView.mErrorView.setText(message);
        walletView.mErrorView.setVisibility(0);
        walletView.mCardCarouselContainer.setVisibility(8);
        walletView.mEmptyStateView.setVisibility(8);
    }
}
