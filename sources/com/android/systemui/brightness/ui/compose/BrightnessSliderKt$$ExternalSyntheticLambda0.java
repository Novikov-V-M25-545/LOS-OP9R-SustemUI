package com.android.systemui.brightness.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import com.android.systemui.utils.PolicyRestriction;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BrightnessSliderKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ int f$0;
    public /* synthetic */ IntRange f$1;
    public /* synthetic */ boolean f$10;
    public /* synthetic */ Modifier f$11;
    public /* synthetic */ Function0 f$12;
    public /* synthetic */ SliderHapticsViewModel.Factory f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ int f$15;
    public /* synthetic */ int f$16;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ Function3 f$4;
    public /* synthetic */ PolicyRestriction f$5;
    public /* synthetic */ Function1 f$6;
    public /* synthetic */ Function1 f$7;
    public /* synthetic */ Function1 f$8;
    public /* synthetic */ Function1 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f$0;
        IntRange intRange = this.f$1;
        boolean z = this.f$2;
        Function1 function1 = this.f$3;
        Function3 function3 = this.f$4;
        PolicyRestriction policyRestriction = this.f$5;
        Function1 function12 = this.f$6;
        Function1 function13 = this.f$7;
        Function1 function14 = this.f$8;
        Function1 function15 = this.f$9;
        boolean z2 = this.f$10;
        Modifier modifier = this.f$11;
        Function0 function0 = this.f$12;
        SliderHapticsViewModel.Factory factory = this.f$13;
        int i2 = this.f$14;
        int i3 = this.f$15;
        int i4 = this.f$16;
        ((Integer) obj2).intValue();
        BrightnessSliderKt.BrightnessSlider(i, intRange, z, function1, function3, policyRestriction, function12, function13, function14, function15, z2, modifier, function0, factory, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }
}
