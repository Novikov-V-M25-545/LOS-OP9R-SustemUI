package com.android.systemui.statusbar.pipeline.battery.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BatteryWithPercentKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ BatteryViewModel f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BatteryViewModel batteryViewModel = this.f$0;
        Function0 function0 = this.f$1;
        Modifier modifier = this.f$2;
        boolean z = this.f$3;
        boolean z2 = this.f$4;
        int i = this.f$6;
        ((Integer) obj2).getClass();
        BatteryWithPercentKt.BatteryWithPercent(batteryViewModel, function0, modifier, z, z2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(385), i);
        return Unit.INSTANCE;
    }
}
