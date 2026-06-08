package com.android.systemui.shared.clocks;

import com.android.systemui.plugins.keyguard.ui.clocks.ClockConfig;
import com.android.wm.shell.R;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FlexClockController$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ FlexClockController f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        FlexClockController flexClockController = this.f$0;
        return new ClockConfig("DEFAULT", flexClockController.clockCtx.resources.getString(R.string.clock_default_name), flexClockController.clockCtx.resources.getString(R.string.clock_default_description), false, false, 24, null);
    }
}
