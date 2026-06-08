package com.android.systemui.controls.management;

import com.android.systemui.controls.TooltipManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ControlsFavoritingActivity$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ControlsFavoritingActivity f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ControlsFavoritingActivity controlsFavoritingActivity = this.f$0;
        if (((Integer) obj).intValue() != 0) {
            TooltipManager tooltipManager = controlsFavoritingActivity.mTooltipManager;
            if (tooltipManager != null) {
                tooltipManager.hide(true);
            }
        } else {
            int i = ControlsFavoritingActivity.$r8$clinit;
        }
        return Unit.INSTANCE;
    }
}
