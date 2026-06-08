package com.android.systemui.flashlight.ui.composable;

import androidx.compose.runtime.State;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class VerticalFlashlightSliderKt$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ IntRange f$0;
    public /* synthetic */ State f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        IntRange intRange = this.f$0;
        return Float.valueOf((((Number) this.f$1.getValue()).floatValue() - intRange.first) / (intRange.last - r1));
    }
}
