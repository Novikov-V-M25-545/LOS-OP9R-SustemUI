package com.android.systemui.charging;

import com.android.systemui.charging.WiredChargingRippleController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WiredChargingRippleController$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ WiredChargingRippleController f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        WiredChargingRippleController wiredChargingRippleController = this.f$0;
        WiredChargingRippleController.ChargingRippleCommand chargingRippleCommand = new WiredChargingRippleController.ChargingRippleCommand();
        chargingRippleCommand.this$0 = wiredChargingRippleController;
        VarHandle.storeStoreFence();
        return chargingRippleCommand;
    }
}
