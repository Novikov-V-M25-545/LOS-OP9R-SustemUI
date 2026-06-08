package com.android.systemui.statusbar.policy;

import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BatteryControllerLogger$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ BatteryControllerLogger f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BatteryControllerLogger batteryControllerLogger = this.f$0;
        LogMessage logMessage = (LogMessage) obj;
        int int1 = logMessage.getInt1();
        batteryControllerLogger.getClass();
        String strValueOf = int1 == -11 ? "(missing)" : String.valueOf(int1);
        int int2 = logMessage.getInt2();
        return TraceContextElement$$ExternalSyntheticOutline0.m("Processing BATTERY_CHANGED intent. level=", strValueOf, " scale=", int2 != -11 ? String.valueOf(int2) : "(missing)");
    }
}
