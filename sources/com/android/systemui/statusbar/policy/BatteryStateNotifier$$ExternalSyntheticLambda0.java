package com.android.systemui.statusbar.policy;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BatteryStateNotifier$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ BatteryStateNotifier f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BatteryStateNotifier batteryStateNotifier = this.f$0;
        if (!batteryStateNotifier.stateUnknown) {
            batteryStateNotifier.noMan.cancel(666);
        }
        return Unit.INSTANCE;
    }
}
