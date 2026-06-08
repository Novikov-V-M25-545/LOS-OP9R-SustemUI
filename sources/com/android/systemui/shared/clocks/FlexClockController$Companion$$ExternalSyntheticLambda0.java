package com.android.systemui.shared.clocks;

import com.android.systemui.animation.AxisDefinition;
import com.android.systemui.animation.GSFAxes;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockAxisStyle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FlexClockController$Companion$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ float f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        AxisDefinition axisDefinition = GSFAxes.WEIGHT;
        ((ClockAxisStyle) obj).put("ROND", f);
        return Unit.INSTANCE;
    }
}
