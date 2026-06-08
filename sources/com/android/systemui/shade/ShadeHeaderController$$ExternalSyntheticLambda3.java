package com.android.systemui.shade;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShadeHeaderController$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ boolean f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z = this.f$0;
        ShadeHeaderController$createBatteryComposeView$2$1$1$1$1$1 shadeHeaderController$createBatteryComposeView$2$1$1$1$1$1 = new ShadeHeaderController$createBatteryComposeView$2$1$1$1$1$1();
        shadeHeaderController$createBatteryComposeView$2$1$1$1$1$1.$dark = z;
        VarHandle.storeStoreFence();
        return shadeHeaderController$createBatteryComposeView$2$1$1$1$1$1;
    }
}
