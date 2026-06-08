package com.android.systemui.wallet.ui;

import com.android.systemui.plugins.ActivityStarter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WalletActivity$$ExternalSyntheticLambda2 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ WalletActivity f$0;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        WalletActivity walletActivity = this.f$0;
        walletActivity.mUiEventLogger.log(WalletUiEvent.QAW_SHOW_ALL);
        walletActivity.mActivityStarter.startActivity(walletActivity.mWalletClient.createWalletIntent(), true, null, true, walletActivity.mWalletClient.getUser());
        walletActivity.finish();
        return false;
    }
}
