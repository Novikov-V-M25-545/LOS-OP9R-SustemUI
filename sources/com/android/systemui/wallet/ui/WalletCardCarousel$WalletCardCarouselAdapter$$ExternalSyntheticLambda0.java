package com.android.systemui.wallet.ui;

import android.service.quickaccesswallet.WalletCard;
import android.view.View;
import com.android.systemui.wallet.ui.WalletCardCarousel;
import com.android.systemui.wallet.ui.WalletScreenController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WalletCardCarousel$WalletCardCarouselAdapter$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ WalletCardCarousel.WalletCardCarouselAdapter f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ WalletCardViewInfo f$2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        WalletScreenController.QAWalletCardViewInfo qAWalletCardViewInfo;
        WalletCard walletCard;
        WalletCardCarousel.WalletCardCarouselAdapter walletCardCarouselAdapter = this.f$0;
        int i = this.f$1;
        WalletCardViewInfo walletCardViewInfo = this.f$2;
        WalletCardCarousel walletCardCarousel = WalletCardCarousel.this;
        if (i != walletCardCarousel.mCenteredAdapterPosition) {
            WalletScreenController walletScreenController = walletCardCarousel.mSelectionListener;
            if (walletScreenController.mFalsingManager.isFalseTap(1)) {
                return;
            }
            walletScreenController.mCardCarousel.smoothScrollToPosition(i);
            return;
        }
        WalletScreenController walletScreenController2 = walletCardCarousel.mSelectionListener;
        if (walletScreenController2.mFalsingManager.isFalseTap(1) || !(walletCardViewInfo instanceof WalletScreenController.QAWalletCardViewInfo) || (walletCard = (qAWalletCardViewInfo = (WalletScreenController.QAWalletCardViewInfo) walletCardViewInfo).mWalletCard) == null || walletCard.getPendingIntent() == null) {
            return;
        }
        if (!walletScreenController2.mKeyguardStateController.isUnlocked()) {
            walletScreenController2.mUiEventLogger.log(WalletUiEvent.QAW_UNLOCK_FROM_CARD_CLICK);
        }
        walletScreenController2.mUiEventLogger.log(WalletUiEvent.QAW_CLICK_CARD);
        walletScreenController2.mActivityStarter.startPendingIntentDismissingKeyguard(qAWalletCardViewInfo.mWalletCard.getPendingIntent());
    }
}
