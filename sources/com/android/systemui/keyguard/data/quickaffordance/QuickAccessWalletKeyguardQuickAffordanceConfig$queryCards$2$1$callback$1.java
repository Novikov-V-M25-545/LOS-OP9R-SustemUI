package com.android.systemui.keyguard.data.quickaffordance;

import android.service.quickaccesswallet.GetWalletCardsError;
import android.service.quickaccesswallet.GetWalletCardsResponse;
import android.service.quickaccesswallet.QuickAccessWalletClient;
import com.android.systemui.wallet.util.WalletCardUtilsKt;
import kotlin.collections.EmptyList;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class QuickAccessWalletKeyguardQuickAffordanceConfig$queryCards$2$1$callback$1 implements QuickAccessWalletClient.OnWalletCardsRetrievedCallback {
    public /* synthetic */ CancellableContinuationImpl $continuation;

    public final void onWalletCardRetrievalError(GetWalletCardsError getWalletCardsError) {
        this.$continuation.resumeWith(EmptyList.INSTANCE);
    }

    public final void onWalletCardsRetrieved(GetWalletCardsResponse getWalletCardsResponse) {
        this.$continuation.resumeWith(WalletCardUtilsKt.getPaymentCards(getWalletCardsResponse.getWalletCards()));
    }
}
