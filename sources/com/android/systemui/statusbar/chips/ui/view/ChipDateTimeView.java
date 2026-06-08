package com.android.systemui.statusbar.chips.ui.view;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.View;
import android.widget.DateTimeView;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.wm.shell.R;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ChipDateTimeView extends DateTimeView {
    public final ChipTextTruncationHelper textTruncationHelper;

    public ChipDateTimeView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ChipTextTruncationHelper chipTextTruncationHelper = this.textTruncationHelper;
        chipTextTruncationHelper.maximumWidthMeasureSpec = new SysuiMeasureSpec(View.MeasureSpec.makeMeasureSpec(chipTextTruncationHelper.view.getContext().getResources().getDimensionPixelSize(R.dimen.ongoing_activity_chip_max_text_width), ConstraintSet.Layout.UNSET_GONE_MARGIN));
    }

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

    public /* synthetic */ ChipDateTimeView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChipDateTimeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.textTruncationHelper = new ChipTextTruncationHelper(this);
    }
}
