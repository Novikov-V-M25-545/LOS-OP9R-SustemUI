package com.android.systemui.util.animation;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.media.controls.ui.view.MediaHost$$ExternalSyntheticLambda0;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UniqueObjectHostView extends FrameLayout {
    public MediaHost.AnonymousClass2 measurementManager;

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view == null) {
            throw new IllegalArgumentException("child must be non-null");
        }
        if (view.getMeasuredWidth() != 0 && getMeasuredWidth() != 0) {
            Object tag = view.getTag(R.id.requires_remeasuring);
            if (!(tag != null ? tag.equals(Boolean.TRUE) : false)) {
                invalidate();
                addViewInLayout(view, i, layoutParams, true);
                view.resolveRtlPropertiesIfNeeded();
                int paddingLeft = getPaddingLeft();
                int paddingTop = getPaddingTop();
                view.layout(paddingLeft, paddingTop, (getMeasuredWidth() + paddingLeft) - (getPaddingEnd() + getPaddingStart()), (getMeasuredHeight() + paddingTop) - (getPaddingBottom() + getPaddingTop()));
                return;
            }
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int paddingEnd = getPaddingEnd() + getPaddingStart();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - paddingEnd, View.MeasureSpec.getMode(i));
        MeasurementInput measurementInput = new MeasurementInput(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - paddingBottom, View.MeasureSpec.getMode(i2)));
        MediaHost.AnonymousClass2 anonymousClass2 = this.measurementManager;
        if (anonymousClass2 == null) {
            anonymousClass2 = null;
        }
        MediaHost mediaHost = anonymousClass2.this$0;
        MediaHost.MediaHostStateHolder mediaHostStateHolder = mediaHost.state;
        if (View.MeasureSpec.getMode(iMakeMeasureSpec) == Integer.MIN_VALUE) {
            measurementInput.widthMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(measurementInput.widthMeasureSpec), 1073741824);
        }
        if (!measurementInput.equals(mediaHostStateHolder.measurementInput)) {
            mediaHostStateHolder.measurementInput = measurementInput;
            MediaHost$$ExternalSyntheticLambda0 mediaHost$$ExternalSyntheticLambda0 = mediaHostStateHolder.changedListener;
            if (mediaHost$$ExternalSyntheticLambda0 != null) {
                mediaHost$$ExternalSyntheticLambda0.invoke();
            }
        }
        MeasurementOutput measurementOutputUpdateCarouselDimensions = mediaHost.mediaHostStatesManager.updateCarouselDimensions(anonymousClass2.$location, mediaHostStateHolder);
        int i3 = measurementOutputUpdateCarouselDimensions.measuredWidth;
        int i4 = measurementOutputUpdateCarouselDimensions.measuredHeight;
        if (getChildCount() != 0) {
            super.onMeasure(i, i2);
            View childAt = getChildAt(0);
            if (childAt != null) {
                childAt.setTag(R.id.requires_remeasuring, Boolean.FALSE);
            }
        }
        setMeasuredDimension(i3 + paddingEnd, i4 + paddingBottom);
    }
}
