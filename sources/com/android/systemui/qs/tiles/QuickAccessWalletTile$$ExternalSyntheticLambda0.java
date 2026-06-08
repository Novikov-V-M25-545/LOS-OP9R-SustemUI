package com.android.systemui.qs.tiles;

import android.service.quickaccesswallet.WalletCard;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.wallet.controller.QuickAccessWalletController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QuickAccessWalletTile$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ QuickAccessWalletTile f$0;
    public /* synthetic */ ActivityTransitionAnimator.Controller f$1;

    @Override // java.lang.Runnable
    public final void run() {
        QuickAccessWalletTile quickAccessWalletTile = this.f$0;
        ActivityTransitionAnimator.Controller controller = this.f$1;
        ActivityStarter activityStarter = quickAccessWalletTile.mActivityStarter;
        QuickAccessWalletController quickAccessWalletController = quickAccessWalletTile.mController;
        WalletCard walletCard = quickAccessWalletTile.mSelectedCard;
        if (walletCard == null) {
            quickAccessWalletController.startQuickAccessUiIntent(activityStarter, controller, walletCard != null);
        } else {
            quickAccessWalletController.getClass();
            activityStarter.postStartActivityDismissingKeyguard(walletCard.getPendingIntent(), controller);
        }
    }
}
