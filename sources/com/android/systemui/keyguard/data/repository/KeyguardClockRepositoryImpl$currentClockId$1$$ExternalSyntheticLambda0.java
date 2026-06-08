package com.android.systemui.keyguard.data.repository;

import com.android.systemui.shared.clocks.ClockRegistry;
import com.android.systemui.util.Assert;
import com.android.systemui.util.ThreadAssert;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardClockRepositoryImpl$currentClockId$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ KeyguardClockRepositoryImpl f$0;
    public /* synthetic */ KeyguardClockRepositoryImpl$currentClockId$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        KeyguardClockRepositoryImpl keyguardClockRepositoryImpl = this.f$0;
        KeyguardClockRepositoryImpl$currentClockId$1$listener$1 keyguardClockRepositoryImpl$currentClockId$1$listener$1 = this.f$1;
        ClockRegistry clockRegistry = keyguardClockRepositoryImpl.clockRegistry;
        ThreadAssert threadAssert = clockRegistry.f57assert;
        Assert.isMainThread();
        clockRegistry.clockChangeListeners.remove(keyguardClockRepositoryImpl$currentClockId$1$listener$1);
        return Unit.INSTANCE;
    }
}
