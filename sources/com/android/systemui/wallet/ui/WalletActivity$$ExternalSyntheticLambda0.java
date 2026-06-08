package com.android.systemui.wallet.ui;

import android.util.Log;
import android.view.View;
import com.android.systemui.statusbar.phone.KeyguardDismissUtil;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WalletActivity$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WalletActivity f$0;

    public /* synthetic */ WalletActivity$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        WalletActivity walletActivity = this.f$0;
        switch (i) {
            case 0:
                if (walletActivity.mWalletClient.createWalletIntent() == null) {
                    Log.w("WalletActivity", "Unable to create wallet app intent.");
                    break;
                } else if (!walletActivity.mFalsingManager.isFalseTap(1)) {
                    if (!walletActivity.mKeyguardStateController.isUnlocked()) {
                        walletActivity.mUiEventLogger.log(WalletUiEvent.QAW_UNLOCK_FROM_SHOW_ALL_BUTTON);
                        KeyguardDismissUtil keyguardDismissUtil = walletActivity.mKeyguardDismissUtil;
                        WalletActivity$$ExternalSyntheticLambda2 walletActivity$$ExternalSyntheticLambda2 = new WalletActivity$$ExternalSyntheticLambda2();
                        walletActivity$$ExternalSyntheticLambda2.f$0 = walletActivity;
                        VarHandle.storeStoreFence();
                        keyguardDismissUtil.executeWhenUnlocked(walletActivity$$ExternalSyntheticLambda2, false, true);
                    } else {
                        walletActivity.mUiEventLogger.log(WalletUiEvent.QAW_SHOW_ALL);
                        walletActivity.mActivityStarter.startActivity(walletActivity.mWalletClient.createWalletIntent(), true, null, true, walletActivity.mWalletClient.getUser());
                        walletActivity.finish();
                    }
                    break;
                }
                break;
            default:
                int i2 = WalletActivity.$r8$clinit;
                walletActivity.getClass();
                Log.d("WalletActivity", "Wallet action button is clicked.");
                if (!walletActivity.mFalsingManager.isFalseTap(1)) {
                    walletActivity.mUiEventLogger.log(WalletUiEvent.QAW_UNLOCK_FROM_UNLOCK_BUTTON);
                    walletActivity.mKeyguardDismissUtil.executeWhenUnlocked(new WalletActivity$$ExternalSyntheticLambda3(), false, false);
                } else {
                    Log.d("WalletActivity", "False tap detected on wallet action button.");
                }
                break;
        }
    }
}
