package com.android.systemui.statusbar.notification.footer.ui.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.IndentingPrintWriter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.android.internal.graphics.ColorUtils;
import com.android.systemui.statusbar.notification.ColorUpdateLogger;
import com.android.systemui.statusbar.notification.row.FooterViewButton;
import com.android.systemui.statusbar.notification.row.StackScrollerDecorView;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.android.systemui.statusbar.notification.stack.ViewState;
import com.android.systemui.util.DumpUtilsKt;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class FooterView extends StackScrollerDecorView {
    public static final /* synthetic */ int $r8$clinit = 0;
    public FooterViewButton mClearAllButton;
    public View.OnClickListener mClearAllButtonClickListener;
    public int mClearAllButtonDescriptionId;
    public int mClearAllButtonTextId;
    public FooterViewButton mHistoryButton;
    public boolean mIsBlurSupported;
    public int mMessageIconId;
    public int mMessageStringId;
    public TextView mSeenNotifsFooterTextView;
    public FooterViewButton mSettingsButton;
    public boolean mShouldBeHidden;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FooterViewState extends ExpandableViewState {
        public boolean hideContent;
        public boolean resetY;

        @Override // com.android.systemui.statusbar.notification.stack.ExpandableViewState, com.android.systemui.statusbar.notification.stack.ViewState
        public final void animateTo(View view, AnimationProperties animationProperties) {
            if ((view instanceof FooterView) && this.resetY) {
                animationProperties.getAnimationFilter().animateY = false;
                this.resetY = false;
            }
            super.animateTo(view, animationProperties);
        }

        @Override // com.android.systemui.statusbar.notification.stack.ExpandableViewState, com.android.systemui.statusbar.notification.stack.ViewState
        public final void applyToView(View view) {
            super.applyToView(view);
            if (view instanceof FooterView) {
                ((FooterView) view).setContentVisibleAnimated(!this.hideContent);
            }
        }

        @Override // com.android.systemui.statusbar.notification.stack.ExpandableViewState, com.android.systemui.statusbar.notification.stack.ViewState
        public final void copyFrom(ViewState viewState) {
            throw null;
        }
    }

    public FooterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final ExpandableViewState createExpandableViewState() {
        FooterViewState footerViewState = new FooterViewState(true);
        footerViewState.resetY = false;
        return footerViewState;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        super.dump(indentingPrintWriterAsIndenting, strArr);
        FooterView$$ExternalSyntheticLambda0 footerView$$ExternalSyntheticLambda0 = new FooterView$$ExternalSyntheticLambda0();
        footerView$$ExternalSyntheticLambda0.f$0 = this;
        footerView$$ExternalSyntheticLambda0.f$1 = indentingPrintWriterAsIndenting;
        VarHandle.storeStoreFence();
        DumpUtilsKt.withIncreasedIndent(indentingPrintWriterAsIndenting, footerView$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView
    public final View findContentView() {
        return findViewById(R.id.content);
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView
    public final View findSecondaryView() {
        return findViewById(R.id.dismiss_text);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        ColorUpdateLogger.Companion companion = ColorUpdateLogger.Companion;
        super.onConfigurationChanged(configuration);
        updateColors$2();
        if (this.mClearAllButtonTextId != 0) {
            this.mClearAllButton.setText(getContext().getString(this.mClearAllButtonTextId));
        }
        if (this.mClearAllButtonDescriptionId != 0) {
            this.mClearAllButton.setContentDescription(getContext().getString(this.mClearAllButtonDescriptionId));
        }
        if (this.mMessageStringId != 0) {
            this.mSeenNotifsFooterTextView.setText(getContext().getString(this.mMessageStringId));
        }
        updateMessageIcon();
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView, android.view.View
    public final void onFinishInflate() {
        ColorUpdateLogger.Companion companion = ColorUpdateLogger.Companion;
        super.onFinishInflate();
        this.mClearAllButton = (FooterViewButton) findViewById(R.id.dismiss_text);
        this.mSettingsButton = (FooterViewButton) findViewById(R.id.settings_button);
        this.mHistoryButton = (FooterViewButton) findViewById(R.id.history_button);
        this.mSeenNotifsFooterTextView = (TextView) findViewById(R.id.unlock_prompt_footer);
        if (this.mClearAllButtonTextId != 0) {
            this.mClearAllButton.setText(getContext().getString(this.mClearAllButtonTextId));
        }
        if (this.mClearAllButtonDescriptionId != 0) {
            this.mClearAllButton.setContentDescription(getContext().getString(this.mClearAllButtonDescriptionId));
        }
        if (this.mMessageStringId != 0) {
            this.mSeenNotifsFooterTextView.setText(getContext().getString(this.mMessageStringId));
        }
        updateMessageIcon();
        updateColors$2();
    }

    public final void updateColors$2() {
        int color;
        Resources.Theme theme = ((FrameLayout) this).mContext.getTheme();
        int color2 = ((FrameLayout) this).mContext.getColor(android.R.color.materialColorOnTertiaryFixed);
        Drawable drawable = theme.getDrawable(R.drawable.notif_footer_btn_background);
        Drawable drawable2 = theme.getDrawable(R.drawable.notif_footer_btn_background);
        Drawable drawable3 = theme.getDrawable(R.drawable.notif_footer_btn_background);
        if (this.mIsBlurSupported) {
            Context context = getContext();
            Color colorValueOf = Color.valueOf(context.getResources().getColor(android.R.color.switch_thumb_material_light, context.getTheme()));
            color = ColorUtils.setAlphaComponent(colorValueOf.toArgb(), 255);
            int iAlpha = (int) (colorValueOf.alpha() * 255.0f);
            drawable.setAlpha(iAlpha);
            drawable2.setAlpha(iAlpha);
            if (drawable3 != null) {
                drawable3.setAlpha(iAlpha);
            }
        } else {
            color = ((FrameLayout) this).mContext.getColor(android.R.color.materialColorTertiary);
        }
        if (color != 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_ATOP);
            drawable.setColorFilter(porterDuffColorFilter);
            drawable2.setColorFilter(porterDuffColorFilter);
            drawable3.setColorFilter(porterDuffColorFilter);
        }
        this.mClearAllButton.setBackground(drawable);
        this.mClearAllButton.setTextColor(color2);
        this.mSettingsButton.setBackground(drawable2);
        this.mSettingsButton.setCompoundDrawableTintList(ColorStateList.valueOf(color2));
        this.mHistoryButton.setBackground(drawable3);
        this.mHistoryButton.setCompoundDrawableTintList(ColorStateList.valueOf(color2));
        this.mSeenNotifsFooterTextView.setTextColor(color2);
        this.mSeenNotifsFooterTextView.setCompoundDrawableTintList(ColorStateList.valueOf(color2));
        ColorUpdateLogger.Companion companion = ColorUpdateLogger.Companion;
    }

    public final void updateMessageIcon() {
        if (this.mMessageIconId == 0) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.notifications_unseen_footer_icon_size);
        Drawable drawable = getContext().getDrawable(this.mMessageIconId);
        if (drawable != null) {
            drawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            this.mSeenNotifsFooterTextView.setCompoundDrawablesRelative(drawable, null, null, null);
        }
    }
}
