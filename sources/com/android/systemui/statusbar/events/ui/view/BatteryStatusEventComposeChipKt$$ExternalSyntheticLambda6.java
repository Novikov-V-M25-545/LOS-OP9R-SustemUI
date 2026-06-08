package com.android.systemui.statusbar.events.ui.view;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BatteryStatusEventComposeChipKt$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ boolean f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        BatteryStatusEventComposeChipKt.BatteryAndPercentChip(this.f$0, this.f$1, this.f$2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
        return Unit.INSTANCE;
    }
}
