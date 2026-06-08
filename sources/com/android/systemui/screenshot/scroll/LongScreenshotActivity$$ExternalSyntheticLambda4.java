package com.android.systemui.screenshot.scroll;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.widget.ImageView;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.android.systemui.screenshot.scroll.CropView;
import com.android.systemui.screenshot.scroll.LongScreenshotData;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LongScreenshotActivity$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LongScreenshotActivity f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;

    public /* synthetic */ LongScreenshotActivity$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 2;
        int i2 = 1;
        switch (this.$r8$classId) {
            case 0:
                LongScreenshotActivity longScreenshotActivity = this.f$0;
                float f = this.f$1;
                float f2 = this.f$2;
                int i3 = LongScreenshotActivity.$r8$clinit;
                longScreenshotActivity.updateImageDimensions();
                ImageView imageView = longScreenshotActivity.mEnterTransitionView;
                LongScreenshotActivity$$ExternalSyntheticLambda4 longScreenshotActivity$$ExternalSyntheticLambda4 = new LongScreenshotActivity$$ExternalSyntheticLambda4(i);
                longScreenshotActivity$$ExternalSyntheticLambda4.f$0 = longScreenshotActivity;
                longScreenshotActivity$$ExternalSyntheticLambda4.f$1 = f;
                longScreenshotActivity$$ExternalSyntheticLambda4.f$2 = f2;
                VarHandle.storeStoreFence();
                imageView.post(longScreenshotActivity$$ExternalSyntheticLambda4);
                break;
            case 1:
                LongScreenshotActivity longScreenshotActivity2 = this.f$0;
                float f3 = this.f$1;
                float f4 = this.f$2;
                longScreenshotActivity2.mPreview.animate().alpha(1.0f);
                longScreenshotActivity2.mCropView.setBoundaryPosition(f3, CropView.CropBoundary.TOP);
                longScreenshotActivity2.mCropView.setBoundaryPosition(f4, CropView.CropBoundary.BOTTOM);
                CropView cropView = longScreenshotActivity2.mCropView;
                cropView.mEntranceInterpolation = 0.0f;
                ValueAnimator valueAnimator = new ValueAnimator();
                CropView$$ExternalSyntheticLambda0 cropView$$ExternalSyntheticLambda0 = new CropView$$ExternalSyntheticLambda0();
                cropView$$ExternalSyntheticLambda0.f$0 = cropView;
                VarHandle.storeStoreFence();
                valueAnimator.addUpdateListener(cropView$$ExternalSyntheticLambda0);
                valueAnimator.setFloatValues(0.0f, 1.0f);
                valueAnimator.setDuration(750L);
                valueAnimator.setInterpolator(new FastOutSlowInInterpolator());
                valueAnimator.start();
                longScreenshotActivity2.mCropView.setVisibility(0);
                longScreenshotActivity2.setButtonsEnabled(true);
                break;
            default:
                LongScreenshotActivity longScreenshotActivity3 = this.f$0;
                float f5 = this.f$1;
                float f6 = this.f$2;
                int i4 = LongScreenshotActivity.$r8$clinit;
                Rect rect = new Rect();
                longScreenshotActivity3.mEnterTransitionView.getBoundsOnScreen(rect);
                LongScreenshotData.TransitionDestination transitionDestination = (LongScreenshotData.TransitionDestination) longScreenshotActivity3.mLongScreenshotHolder.mTransitionDestinationCallback.getAndSet(null);
                LongScreenshotActivity$$ExternalSyntheticLambda4 longScreenshotActivity$$ExternalSyntheticLambda42 = new LongScreenshotActivity$$ExternalSyntheticLambda4(i2);
                longScreenshotActivity$$ExternalSyntheticLambda42.f$0 = longScreenshotActivity3;
                longScreenshotActivity$$ExternalSyntheticLambda42.f$1 = f5;
                longScreenshotActivity$$ExternalSyntheticLambda42.f$2 = f6;
                VarHandle.storeStoreFence();
                transitionDestination.setTransitionDestination(rect, longScreenshotActivity$$ExternalSyntheticLambda42);
                break;
        }
    }
}
