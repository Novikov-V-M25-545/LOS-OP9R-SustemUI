package com.android.systemui.wallet.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.service.quickaccesswallet.GetWalletCardsError;
import android.service.quickaccesswallet.GetWalletCardsRequest;
import android.service.quickaccesswallet.GetWalletCardsResponse;
import android.service.quickaccesswallet.QuickAccessWalletClient;
import android.service.quickaccesswallet.SelectWalletCardRequest;
import android.service.quickaccesswallet.WalletCard;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.wallet.util.WalletCardUtilsKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WalletScreenController implements QuickAccessWalletClient.OnWalletCardsRetrievedCallback, KeyguardStateController.Callback {
    public static final long SELECTION_DELAY_MILLIS = TimeUnit.SECONDS.toMillis(30);
    public ActivityStarter mActivityStarter;
    public WalletCardCarousel mCardCarousel;
    public WalletActivity mContext;
    public Executor mExecutor;
    public FalsingManager mFalsingManager;
    public Handler mHandler;
    boolean mIsDismissed;
    public KeyguardStateController mKeyguardStateController;
    public KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public SharedPreferences mPrefs;
    String mSelectedCardId;
    public WalletScreenController$$ExternalSyntheticLambda0 mSelectionRunnable;
    public UiEventLogger mUiEventLogger;
    public QuickAccessWalletClient mWalletClient;
    public WalletView mWalletView;

    /* JADX INFO: renamed from: com.android.systemui.wallet.ui.WalletScreenController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnLayoutChangeListener {
        public /* synthetic */ WalletScreenController this$0;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.this$0.mWalletView.removeOnLayoutChangeListener(this);
            this.this$0.mPrefs.edit().putInt("wallet_view_height", i4 - i2).apply();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class QAWalletCardViewInfo implements WalletCardViewInfo {
        public Drawable mCardDrawable;
        public Drawable mIconDrawable;
        public WalletCard mWalletCard;
    }

    public final void onCardSelected(WalletCardViewInfo walletCardViewInfo) {
        if (this.mIsDismissed) {
            return;
        }
        String str = this.mSelectedCardId;
        if (str != null && !str.equals(((QAWalletCardViewInfo) walletCardViewInfo).mWalletCard.getCardId())) {
            this.mUiEventLogger.log(WalletUiEvent.QAW_CHANGE_CARD);
        }
        this.mSelectedCardId = ((QAWalletCardViewInfo) walletCardViewInfo).mWalletCard.getCardId();
        selectCard();
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardFadingAwayChanged() {
        queryWalletCards();
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onUnlockedChanged() {
        queryWalletCards();
    }

    public final void onWalletCardRetrievalError(GetWalletCardsError getWalletCardsError) {
        Handler handler = this.mHandler;
        WalletScreenController$$ExternalSyntheticLambda3 walletScreenController$$ExternalSyntheticLambda3 = new WalletScreenController$$ExternalSyntheticLambda3();
        walletScreenController$$ExternalSyntheticLambda3.f$0 = this;
        walletScreenController$$ExternalSyntheticLambda3.f$1 = getWalletCardsError;
        VarHandle.storeStoreFence();
        handler.post(walletScreenController$$ExternalSyntheticLambda3);
    }

    public final void onWalletCardsRetrieved(GetWalletCardsResponse getWalletCardsResponse) {
        if (this.mIsDismissed) {
            return;
        }
        Log.i("WalletScreenCtrl", "Successfully retrieved wallet cards.");
        Stream stream = WalletCardUtilsKt.getPaymentCards(getWalletCardsResponse.getWalletCards()).stream();
        WalletScreenController$$ExternalSyntheticLambda1 walletScreenController$$ExternalSyntheticLambda1 = new WalletScreenController$$ExternalSyntheticLambda1();
        walletScreenController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        List list = (List) stream.map(walletScreenController$$ExternalSyntheticLambda1).collect(Collectors.toList());
        Handler handler = this.mHandler;
        WalletScreenController$$ExternalSyntheticLambda2 walletScreenController$$ExternalSyntheticLambda2 = new WalletScreenController$$ExternalSyntheticLambda2();
        walletScreenController$$ExternalSyntheticLambda2.f$0 = this;
        walletScreenController$$ExternalSyntheticLambda2.f$1 = list;
        walletScreenController$$ExternalSyntheticLambda2.f$2 = getWalletCardsResponse;
        VarHandle.storeStoreFence();
        handler.post(walletScreenController$$ExternalSyntheticLambda2);
    }

    public final void queryWalletCards() {
        if (this.mIsDismissed) {
            return;
        }
        WalletCardCarousel walletCardCarousel = this.mCardCarousel;
        int i = walletCardCarousel.mCardWidthPx;
        int i2 = walletCardCarousel.mCardHeightPx;
        if (i == 0 || i2 == 0) {
            return;
        }
        this.mWalletView.setVisibility(0);
        this.mWalletView.mErrorView.setVisibility(8);
        this.mWalletClient.getWalletCards(this.mExecutor, new GetWalletCardsRequest(i, i2, this.mContext.getResources().getDimensionPixelSize(R.dimen.wallet_screen_header_icon_size), 10), this);
    }

    public final void selectCard() {
        this.mHandler.removeCallbacks(this.mSelectionRunnable);
        String str = this.mSelectedCardId;
        if (this.mIsDismissed || str == null) {
            return;
        }
        this.mWalletClient.selectWalletCard(new SelectWalletCardRequest(str));
        this.mHandler.postDelayed(this.mSelectionRunnable, SELECTION_DELAY_MILLIS);
    }

    public final void showEmptyStateView() {
        Drawable logo = this.mWalletClient.getLogo();
        CharSequence serviceLabel = this.mWalletClient.getServiceLabel();
        CharSequence shortcutLongLabel = this.mWalletClient.getShortcutLongLabel();
        Intent intentCreateWalletIntent = this.mWalletClient.createWalletIntent();
        if (logo == null || TextUtils.isEmpty(serviceLabel) || TextUtils.isEmpty(shortcutLongLabel) || intentCreateWalletIntent == null) {
            Log.w("WalletScreenCtrl", "QuickAccessWalletService manifest entry mis-configured");
            this.mWalletView.setVisibility(8);
            this.mPrefs.edit().putInt("wallet_view_height", 0).apply();
        } else {
            WalletView walletView = this.mWalletView;
            WalletScreenController$$ExternalSyntheticLambda4 walletScreenController$$ExternalSyntheticLambda4 = new WalletScreenController$$ExternalSyntheticLambda4();
            walletScreenController$$ExternalSyntheticLambda4.f$0 = this;
            walletScreenController$$ExternalSyntheticLambda4.f$1 = intentCreateWalletIntent;
            VarHandle.storeStoreFence();
            walletView.showEmptyStateView(logo, serviceLabel, shortcutLongLabel, walletScreenController$$ExternalSyntheticLambda4);
        }
    }
}
