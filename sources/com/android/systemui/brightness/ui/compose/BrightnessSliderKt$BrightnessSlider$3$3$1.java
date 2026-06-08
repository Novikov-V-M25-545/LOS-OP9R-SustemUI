package com.android.systemui.brightness.ui.compose;

import com.android.systemui.utils.PolicyRestriction;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BrightnessSliderKt$BrightnessSlider$3$3$1 implements Function0 {
    public /* synthetic */ Function1 $onRestrictedClick;
    public /* synthetic */ PolicyRestriction.Restricted $restriction;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.$onRestrictedClick.invoke(this.$restriction);
        return Unit.INSTANCE;
    }
}
