package com.android.systemui.brightness.ui.compose;

import android.content.Context;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel;
import com.android.systemui.settings.brightness.ui.BrightnessWarningToast;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BrightnessSliderKt$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                IntRange intRange = (IntRange) this.f$0;
                int intValue = ((ParcelableSnapshotMutableIntState) ((MutableIntState) this.f$1)).getIntValue();
                int i = intRange.first;
                return Float.valueOf((intValue - i) / (intRange.last - i));
            default:
                BrightnessSliderViewModel brightnessSliderViewModel = (BrightnessSliderViewModel) this.f$0;
                Context context = (Context) this.f$1;
                BrightnessWarningToast brightnessWarningToast = brightnessSliderViewModel.brightnessWarningToast;
                if (!brightnessWarningToast.isToastActive()) {
                    brightnessWarningToast.show(context);
                }
                return Unit.INSTANCE;
        }
    }
}
