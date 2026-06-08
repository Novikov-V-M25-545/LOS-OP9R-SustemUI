package com.android.systemui.wallet.controller;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.UserHandle;
import android.service.quickaccesswallet.QuickAccessWalletClient;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.wallet.ui.WalletActivity;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QuickAccessWalletController$$ExternalSyntheticLambda3 implements QuickAccessWalletClient.WalletPendingIntentCallback {
    public /* synthetic */ QuickAccessWalletController f$0;
    public /* synthetic */ ActivityStarter f$1;
    public /* synthetic */ ActivityTransitionAnimator.Controller f$2;
    public /* synthetic */ boolean f$3;

    public final void onWalletPendingIntentRetrieved(PendingIntent pendingIntent) {
        QuickAccessWalletController quickAccessWalletController = this.f$0;
        ActivityStarter activityStarter = this.f$1;
        ActivityTransitionAnimator.Controller controller = this.f$2;
        boolean z = this.f$3;
        quickAccessWalletController.getClass();
        if (pendingIntent != null) {
            activityStarter.postStartActivityDismissingKeyguard(pendingIntent, controller);
            return;
        }
        Intent intentCreateWalletIntent = !z ? quickAccessWalletController.mQuickAccessWalletClient.createWalletIntent() : null;
        if (intentCreateWalletIntent == null) {
            intentCreateWalletIntent = new Intent(quickAccessWalletController.mContext, (Class<?>) WalletActivity.class).setAction("android.intent.action.VIEW");
        }
        Intent intent = intentCreateWalletIntent;
        UserHandle user = quickAccessWalletController.mQuickAccessWalletClient.getUser();
        if (z) {
            activityStarter.startActivity(intent, true, controller, true);
        } else {
            activityStarter.postStartActivityDismissingKeyguard(intent, 0, controller, null, user);
        }
    }
}
