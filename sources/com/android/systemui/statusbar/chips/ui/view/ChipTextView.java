package com.android.systemui.statusbar.chips.ui.view;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.wm.shell.R;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ChipTextView extends TextView {
    public final ChipTextTruncationHelper textTruncationHelper;

    public ChipTextView(Context context) {
        this(context, null, 0, 6, null);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ChipTextTruncationHelper chipTextTruncationHelper = this.textTruncationHelper;
        chipTextTruncationHelper.maximumWidthMeasureSpec = new SysuiMeasureSpec(View.MeasureSpec.makeMeasureSpec(chipTextTruncationHelper.view.getContext().getResources().getDimensionPixelSize(R.dimen.ongoing_activity_chip_max_text_width), ConstraintSet.Layout.UNSET_GONE_MARGIN));
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(this.textTruncationHelper.unlimitedWidthMeasureSpec.specInt, i2);
        if (!this.textTruncationHelper.shouldShowText(getMeasuredWidth(), new SysuiMeasureSpec(i))) {
            setVisibility(8);
            setMeasuredDimension(0, 0);
        } else {
            SysuiMeasureSpec sysuiMeasureSpec = this.textTruncationHelper.widthMeasureSpec;
            if (sysuiMeasureSpec == null) {
                sysuiMeasureSpec = null;
            }
            super.onMeasure(sysuiMeasureSpec.specInt, i2);
        }
    }

    public ChipTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ ChipTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public ChipTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.textTruncationHelper = new ChipTextTruncationHelper(this);
    }
}
