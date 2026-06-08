package com.android.systemui.animation.back;

import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.animation.Interpolator;
import android.window.BackEvent;
import com.android.systemui.statusbar.phone.SystemUIDialog$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BottomsheetBackAnimationSpecKt$createBottomsheetAnimationSpec$1 implements BackAnimationSpec {
    public /* synthetic */ SystemUIDialog$$ExternalSyntheticLambda2 $displayMetricsProvider;
    public /* synthetic */ Interpolator $scaleEasing;

    @Override // com.android.systemui.animation.back.BackAnimationSpec
    public final void getBackTransformation(BackEvent backEvent, float f, BackTransformation backTransformation) {
        Integer num = 48;
        backTransformation.scale = 1.0f - ((1.0f - (1 - (TypedValue.applyDimension(1, num.floatValue(), (DisplayMetrics) this.$displayMetricsProvider.invoke()) / r6.widthPixels))) * this.$scaleEasing.getInterpolation(backEvent.getProgress()));
        backTransformation.scalePivotPosition = ScalePivotPosition.BOTTOM_CENTER;
    }
}
