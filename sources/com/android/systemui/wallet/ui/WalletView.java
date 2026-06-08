package com.android.systemui.wallet.ui;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.settingslib.Utils;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.wallet.ui.WalletCardCarousel;
import com.android.systemui.wallet.ui.WalletScreenController;
import java.lang.invoke.VarHandle;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class WalletView extends FrameLayout {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final Button mActionButton;
    public final float mAnimationTranslationX;
    public final Button mAppButton;
    public final WalletCardCarousel mCardCarousel;
    public final ViewGroup mCardCarouselContainer;
    public final TextView mCardLabel;
    public WalletActivity$$ExternalSyntheticLambda0 mDeviceLockedActionOnClickListener;
    public final ViewGroup mEmptyStateView;
    public final TextView mErrorView;
    public FalsingCollector mFalsingCollector;
    public final ImageView mIcon;
    public boolean mIsDeviceLocked;
    public boolean mIsUdfpsEnabled;
    public final Interpolator mOutInterpolator;
    public WalletActivity$$ExternalSyntheticLambda0 mShowWalletAppOnClickListener;
    public final Button mToolbarAppButton;

    public WalletView(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        FalsingCollector falsingCollector = this.mFalsingCollector;
        if (falsingCollector != null) {
            falsingCollector.onTouchEvent(motionEvent);
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        FalsingCollector falsingCollector2 = this.mFalsingCollector;
        if (falsingCollector2 != null) {
            falsingCollector2.onMotionEventComplete();
        }
        return zDispatchTouchEvent;
    }

    public Button getAppButton() {
        return this.mAppButton;
    }

    public ViewGroup getCardCarouselContainer() {
        return this.mCardCarouselContainer;
    }

    public TextView getCardLabel() {
        return this.mCardLabel;
    }

    public ViewGroup getEmptyStateView() {
        return this.mEmptyStateView;
    }

    public TextView getErrorView() {
        return this.mErrorView;
    }

    public ImageView getIcon() {
        return this.mIcon;
    }

    public final void onCardScroll(WalletCardViewInfo walletCardViewInfo, WalletCardViewInfo walletCardViewInfo2, float f) {
        WalletScreenController.QAWalletCardViewInfo qAWalletCardViewInfo = (WalletScreenController.QAWalletCardViewInfo) walletCardViewInfo;
        CharSequence cardLabel = qAWalletCardViewInfo.mWalletCard.getCardLabel();
        CharSequence charSequence = "";
        if (cardLabel == null) {
            cardLabel = "";
        }
        CharSequence[] charSequenceArrSplit = cardLabel.toString().split("\\n");
        if (charSequenceArrSplit.length == 2) {
            charSequence = charSequenceArrSplit[0];
        } else {
            CharSequence cardLabel2 = qAWalletCardViewInfo.mWalletCard.getCardLabel();
            if (cardLabel2 != null) {
                charSequence = cardLabel2;
            }
        }
        Context context = ((FrameLayout) this).mContext;
        Drawable drawable = qAWalletCardViewInfo.mIconDrawable;
        if (drawable != null) {
            drawable.setTint(Utils.getColorAttrDefaultColor(R.^attr-private.colorAccentPrimary, 0, context));
        }
        renderActionButton(walletCardViewInfo, this.mIsDeviceLocked, this.mIsUdfpsEnabled);
        walletCardViewInfo.getClass();
        if (walletCardViewInfo2 != null ? ((WalletScreenController.QAWalletCardViewInfo) walletCardViewInfo).mWalletCard.getCardId().equals(((WalletScreenController.QAWalletCardViewInfo) walletCardViewInfo2).mWalletCard.getCardId()) : false) {
            this.mCardLabel.setAlpha(1.0f);
            this.mIcon.setAlpha(1.0f);
            this.mActionButton.setAlpha(1.0f);
        } else {
            this.mCardLabel.setText(charSequence);
            this.mIcon.setImageDrawable(drawable);
            this.mCardLabel.setAlpha(f);
            this.mIcon.setAlpha(f);
            this.mActionButton.setAlpha(f);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        WalletCardCarousel walletCardCarousel = this.mCardCarousel;
        int width = getWidth();
        if (walletCardCarousel.mExpectedViewWidth == width) {
            return;
        }
        walletCardCarousel.mExpectedViewWidth = width;
        Resources resources = walletCardCarousel.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        int iRound = Math.round(Math.min(width, Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels)) * 0.69f);
        walletCardCarousel.mCardWidthPx = iRound;
        walletCardCarousel.mCardHeightPx = Math.round(iRound / 1.5909091f);
        float f = walletCardCarousel.mCardWidthPx;
        walletCardCarousel.mCornerRadiusPx = 0.035714287f * f;
        walletCardCarousel.mCardMarginPx = Math.round(f * (-0.03f));
        int dimensionPixelSize = (resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.card_margin) * 2) + walletCardCarousel.mCardWidthPx;
        walletCardCarousel.mTotalCardWidth = dimensionPixelSize;
        walletCardCarousel.mCardEdgeToCenterDistance = dimensionPixelSize / 2.0f;
        walletCardCarousel.updatePadding(width);
        WalletScreenController walletScreenController = walletCardCarousel.mSelectionListener;
        if (walletScreenController != null) {
            walletScreenController.queryWalletCards();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.mCardCarousel.onTouchEvent(motionEvent) || super.onTouchEvent(motionEvent);
    }

    public final void renderActionButton(WalletCardViewInfo walletCardViewInfo, boolean z, boolean z2) {
        View.OnClickListener onClickListener;
        CharSequence cardLabel = ((WalletScreenController.QAWalletCardViewInfo) walletCardViewInfo).mWalletCard.getCardLabel();
        if (cardLabel == null) {
            cardLabel = "";
        }
        String[] strArrSplit = cardLabel.toString().split("\\n");
        String str = strArrSplit.length == 2 ? strArrSplit[1] : null;
        if (z2 || str == null) {
            this.mActionButton.setVisibility(8);
            return;
        }
        this.mActionButton.setVisibility(0);
        this.mActionButton.setText(str);
        Button button = this.mActionButton;
        if (z) {
            onClickListener = this.mDeviceLockedActionOnClickListener;
        } else {
            WalletView$$ExternalSyntheticLambda0 walletView$$ExternalSyntheticLambda0 = new WalletView$$ExternalSyntheticLambda0();
            walletView$$ExternalSyntheticLambda0.f$0 = walletCardViewInfo;
            VarHandle.storeStoreFence();
            onClickListener = walletView$$ExternalSyntheticLambda0;
        }
        button.setOnClickListener(onClickListener);
    }

    public final void showCardCarousel(List list, int i, boolean z, boolean z2) {
        boolean z3;
        WalletCardCarousel walletCardCarousel = this.mCardCarousel;
        boolean z4 = this.mIsDeviceLocked != z;
        WalletCardCarousel.WalletCardCarouselAdapter walletCardCarouselAdapter = walletCardCarousel.mWalletCardCarouselAdapter;
        List list2 = walletCardCarouselAdapter.mData;
        walletCardCarouselAdapter.mData = list;
        if (z4 || list2.size() != list.size()) {
            walletCardCarouselAdapter.notifyDataSetChanged();
            z3 = true;
            break;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            WalletCardViewInfo walletCardViewInfo = (WalletCardViewInfo) list2.get(i2);
            WalletCardViewInfo walletCardViewInfo2 = (WalletCardViewInfo) list.get(i2);
            walletCardViewInfo.getClass();
            if (!(walletCardViewInfo2 == null ? false : ((WalletScreenController.QAWalletCardViewInfo) walletCardViewInfo).mWalletCard.getCardId().equals(((WalletScreenController.QAWalletCardViewInfo) walletCardViewInfo2).mWalletCard.getCardId()))) {
                walletCardCarouselAdapter.notifyDataSetChanged();
                z3 = true;
                break;
            }
        }
        z3 = false;
        walletCardCarousel.scrollToPosition(i);
        WalletCardViewInfo walletCardViewInfo3 = (WalletCardViewInfo) list.get(i);
        walletCardCarousel.mCardScrollListener.onCardScroll(walletCardViewInfo3, walletCardViewInfo3, 0.0f);
        this.mIsDeviceLocked = z;
        this.mIsUdfpsEnabled = z2;
        this.mCardCarouselContainer.setVisibility(0);
        this.mCardCarousel.setVisibility(0);
        this.mErrorView.setVisibility(8);
        this.mEmptyStateView.setVisibility(8);
        ImageView imageView = this.mIcon;
        Context context = ((FrameLayout) this).mContext;
        Drawable drawable = ((WalletScreenController.QAWalletCardViewInfo) ((WalletCardViewInfo) list.get(i))).mIconDrawable;
        if (drawable != null) {
            drawable.setTint(Utils.getColorAttrDefaultColor(R.^attr-private.colorAccentPrimary, 0, context));
        }
        imageView.setImageDrawable(drawable);
        TextView textView = this.mCardLabel;
        WalletScreenController.QAWalletCardViewInfo qAWalletCardViewInfo = (WalletScreenController.QAWalletCardViewInfo) ((WalletCardViewInfo) list.get(i));
        CharSequence cardLabel = qAWalletCardViewInfo.mWalletCard.getCardLabel();
        CharSequence charSequence = "";
        if (cardLabel == null) {
            cardLabel = "";
        }
        CharSequence[] charSequenceArrSplit = cardLabel.toString().split("\\n");
        if (charSequenceArrSplit.length == 2) {
            charSequence = charSequenceArrSplit[0];
        } else {
            CharSequence cardLabel2 = qAWalletCardViewInfo.mWalletCard.getCardLabel();
            if (cardLabel2 != null) {
                charSequence = cardLabel2;
            }
        }
        textView.setText(charSequence);
        int i3 = getResources().getConfiguration().orientation;
        if (i3 == 1) {
            this.mAppButton.setVisibility(0);
            this.mToolbarAppButton.setVisibility(8);
            this.mCardLabel.setVisibility(0);
            requireViewById(com.android.wm.shell.R.id.dynamic_placeholder).setVisibility(0);
            this.mAppButton.setOnClickListener(this.mShowWalletAppOnClickListener);
        } else if (i3 == 2) {
            this.mToolbarAppButton.setVisibility(0);
            this.mAppButton.setVisibility(8);
            this.mCardLabel.setVisibility(8);
            requireViewById(com.android.wm.shell.R.id.dynamic_placeholder).setVisibility(8);
            this.mToolbarAppButton.setOnClickListener(this.mShowWalletAppOnClickListener);
        }
        WalletCardCarousel walletCardCarousel2 = this.mCardCarousel;
        walletCardCarousel2.setAdapter(walletCardCarousel2.mWalletCardCarouselAdapter);
        ViewGroup.LayoutParams layoutParams = this.mCardCarouselContainer.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.wallet_card_carousel_container_top_margin);
        }
        renderActionButton((WalletCardViewInfo) list.get(i), z, this.mIsUdfpsEnabled);
        if (z3) {
            View[] viewArr = {this.mIcon, this.mCardLabel, this.mActionButton};
            for (int i4 = 0; i4 < 3; i4++) {
                View view = viewArr[i4];
                if (view.getVisibility() == 0) {
                    view.setAlpha(0.0f);
                    view.animate().alpha(1.0f).setDuration(100L).start();
                }
            }
        }
    }

    public final void showEmptyStateView(Drawable drawable, CharSequence charSequence, CharSequence charSequence2, WalletScreenController$$ExternalSyntheticLambda4 walletScreenController$$ExternalSyntheticLambda4) {
        this.mEmptyStateView.setVisibility(0);
        this.mErrorView.setVisibility(8);
        this.mCardCarousel.setVisibility(8);
        this.mIcon.setImageDrawable(drawable);
        this.mIcon.setContentDescription(charSequence);
        this.mCardLabel.setText(com.android.wm.shell.R.string.wallet_empty_state_label);
        ((ImageView) this.mEmptyStateView.requireViewById(com.android.wm.shell.R.id.empty_state_icon)).setImageDrawable(((FrameLayout) this).mContext.getDrawable(com.android.wm.shell.R.drawable.ic_qs_plus));
        ((TextView) this.mEmptyStateView.requireViewById(com.android.wm.shell.R.id.empty_state_title)).setText(charSequence2);
        this.mEmptyStateView.setOnClickListener(walletScreenController$$ExternalSyntheticLambda4);
        this.mAppButton.setOnClickListener(walletScreenController$$ExternalSyntheticLambda4);
    }

    public WalletView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIsDeviceLocked = false;
        this.mIsUdfpsEnabled = false;
        FrameLayout.inflate(context, com.android.wm.shell.R.layout.wallet_fullscreen, this);
        this.mCardCarouselContainer = (ViewGroup) requireViewById(com.android.wm.shell.R.id.card_carousel_container);
        WalletCardCarousel walletCardCarousel = (WalletCardCarousel) requireViewById(com.android.wm.shell.R.id.card_carousel);
        this.mCardCarousel = walletCardCarousel;
        walletCardCarousel.mCardScrollListener = this;
        this.mIcon = (ImageView) requireViewById(com.android.wm.shell.R.id.icon);
        this.mCardLabel = (TextView) requireViewById(com.android.wm.shell.R.id.label);
        this.mAppButton = (Button) requireViewById(com.android.wm.shell.R.id.wallet_app_button);
        this.mToolbarAppButton = (Button) requireViewById(com.android.wm.shell.R.id.wallet_toolbar_app_button);
        this.mActionButton = (Button) requireViewById(com.android.wm.shell.R.id.wallet_action_button);
        this.mErrorView = (TextView) requireViewById(com.android.wm.shell.R.id.error_view);
        this.mEmptyStateView = (ViewGroup) requireViewById(com.android.wm.shell.R.id.wallet_empty_state);
        this.mOutInterpolator = AnimationUtils.loadInterpolator(context, R.interpolator.accelerate_cubic);
        this.mAnimationTranslationX = walletCardCarousel.mCardWidthPx / 4.0f;
    }
}
