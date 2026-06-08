package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.WindowInsets;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.InlineClassHelperKt;
import androidx.compose.ui.unit.IntOffset;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.customization.clocks.R$dimen;
import com.android.systemui.flags.Flags;
import com.android.systemui.keyguard.ui.composable.layout.LockIconAlignmentLines;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LockIconElementProvider$$ExternalSyntheticLambda2 implements Function3 {
    public /* synthetic */ LockIconElementProvider f$0;
    public /* synthetic */ Context f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Pair pair;
        Rect rect;
        LockIconElementProvider lockIconElementProvider = this.f$0;
        Context context = this.f$1;
        MeasureScope measureScope = (MeasureScope) obj;
        Measurable measurable = (Measurable) obj2;
        AuthController authController = lockIconElementProvider.authController;
        float systemWindowInsetRight = lockIconElementProvider.windowManager.getCurrentWindowMetrics().getBounds().right;
        if (lockIconElementProvider.featureFlags.isEnabledInternal(Flags.LOCKSCREEN_ENABLE_LANDSCAPE)) {
            WindowInsets windowInsets = lockIconElementProvider.windowManager.getCurrentWindowMetrics().getWindowInsets();
            systemWindowInsetRight -= windowInsets.getSystemWindowInsetRight() + windowInsets.getSystemWindowInsetLeft();
        }
        int i = (int) ((DisplayMetrics.DENSITY_DEVICE_STABLE / 160.0f) * 36);
        Point udfpsLocation = authController.getUdfpsLocation();
        if (!authController.isUdfpsSupported() || udfpsLocation == null) {
            float f = authController.mScaleFactor;
            pair = new Pair(IntOffset.m748boximpl((((long) ((int) (systemWindowInsetRight / 2))) << 32) | (((long) ((int) (r1.bottom - ((context.getResources().getDimensionPixelSize(R$dimen.lock_icon_margin_bottom) + i) * f)))) & 4294967295L)), Integer.valueOf((int) (i * f)));
        } else {
            pair = new Pair(IntOffset.m748boximpl((((long) udfpsLocation.y) & 4294967295L) | (((long) udfpsLocation.x) << 32)), Integer.valueOf((int) ((authController.mUdfpsController == null || (rect = authController.mUdfpsBounds) == null) ? -1.0f : rect.height() / 2.0f)));
        }
        long j = ((IntOffset) pair.component1()).packedValue;
        int iIntValue = ((Number) pair.component2()).intValue();
        int i2 = (int) (j >> 32);
        int i3 = i2 - iIntValue;
        int i4 = (int) (j & 4294967295L);
        int i5 = i4 - iIntValue;
        int i6 = i2 + iIntValue;
        int i7 = i4 + iIntValue;
        int i8 = i6 - i3;
        int i9 = i7 - i5;
        if (!((i9 >= 0) & (i8 >= 0))) {
            InlineClassHelperKt.throwIllegalArgumentException("width and height must be >= 0");
        }
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(ConstraintsKt.createConstraints(i8, i8, i9, i9));
        int i10 = placeableMo549measureBRTryo0.width;
        int i11 = placeableMo549measureBRTryo0.height;
        Map mapMapOf = MapsKt.mapOf(new Pair(LockIconAlignmentLines.Left, Integer.valueOf(i3)), new Pair(LockIconAlignmentLines.Top, Integer.valueOf(i5)), new Pair(LockIconAlignmentLines.Right, Integer.valueOf(i6)), new Pair(LockIconAlignmentLines.Bottom, Integer.valueOf(i7)));
        LockIconElementProvider$$ExternalSyntheticLambda4 lockIconElementProvider$$ExternalSyntheticLambda4 = new LockIconElementProvider$$ExternalSyntheticLambda4();
        lockIconElementProvider$$ExternalSyntheticLambda4.f$0 = placeableMo549measureBRTryo0;
        VarHandle.storeStoreFence();
        return measureScope.layout(i10, i11, mapMapOf, lockIconElementProvider$$ExternalSyntheticLambda4);
    }
}
