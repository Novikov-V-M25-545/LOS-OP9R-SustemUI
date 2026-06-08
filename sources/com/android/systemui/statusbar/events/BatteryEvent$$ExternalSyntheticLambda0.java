package com.android.systemui.statusbar.events;

import android.content.Context;
import com.android.systemui.statusbar.events.ui.view.BatteryStatusEventComposeChip;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BatteryEvent$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ BatteryEvent f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BatteryEvent batteryEvent = this.f$0;
        return new BatteryStatusEventComposeChip(batteryEvent.batteryLevel, batteryEvent.batteryIconStyle, batteryEvent.showPercentNextToIcon, (Context) obj);
    }
}
