package com.android.wm.shell.common.split;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.android.wm.shell.R;
import com.android.wm.shell.shared.TypefaceUtils$Companion;
import com.android.wm.shell.shared.TypefaceUtils$FontFamily;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DividerTooltip extends AppCompatTextView {
    public final int mDividerHandleLengthPx;
    public boolean mIsLeftRightSplit;
    public static final int TOOLTIP_TEXT_COLOR = Color.parseColor("#4A3F08");
    public static final int TOOLTIP_BG_COLOR = Color.parseColor("#F5E29D");
    public static final TypefaceUtils$FontFamily TOOLTIP_FONT = TypefaceUtils$FontFamily.GSF_BODY_MEDIUM_EMPHASIZED;

    public DividerTooltip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mDividerHandleLengthPx = getResources().getDimensionPixelSize(R.dimen.split_divider_handle_width);
        setAlpha(0.0f);
        setTextColor(TOOLTIP_TEXT_COLOR);
        setBackgroundColor(TOOLTIP_BG_COLOR);
        TypefaceUtils$Companion.setTypeface$default(this, TOOLTIP_FONT);
    }

    public final int dpToPx(int i) {
        return (int) TypedValue.applyDimension(1, i, ((TextView) this).mContext.getResources().getDisplayMetrics());
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (getLayoutParams() == null) {
            return;
        }
        Rect rect = new Rect();
        getPaint().getTextBounds(charSequence.toString(), 0, charSequence.length(), rect);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.height = (dpToPx(12) * 2) + rect.height();
        int iDpToPx = (dpToPx(12) * 2) + rect.width();
        layoutParams.width = iDpToPx;
        if (this.mIsLeftRightSplit) {
            layoutParams.bottomMargin = dpToPx(16) + (layoutParams.height / 2) + (this.mDividerHandleLengthPx / 2);
            layoutParams.rightMargin = 0;
        } else {
            layoutParams.bottomMargin = 0;
            layoutParams.rightMargin = dpToPx(16) + (iDpToPx / 2) + (this.mDividerHandleLengthPx / 2);
        }
        setLayoutParams(layoutParams);
    }
}
