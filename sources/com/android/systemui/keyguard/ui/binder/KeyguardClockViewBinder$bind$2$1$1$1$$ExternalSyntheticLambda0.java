package com.android.systemui.keyguard.ui.binder;

import com.android.systemui.plugins.keyguard.ui.clocks.ClockEventListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardClockViewBinder$bind$2$1$1$1$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((ClockEventListener) obj).onChangeComplete();
        return Unit.INSTANCE;
    }
}
