package com.android.keyguard.logging;

import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CarrierTextManagerLogger$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ int f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        LogMessage logMessage = (LogMessage) obj;
        String str = i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "unknown" : "SATELLITE_CHANGED" : "ACTIVE_DATA_SUB_CHANGED" : "SIM_ERROR_STATE_CHANGED" : "ON_TELEPHONY_CAPABLE" : "REFRESH_CARRIER_INFO";
        String str1 = logMessage.getStr1();
        if (str1 == null) {
            str1 = "(unknown)";
        }
        return TraceContextElement$$ExternalSyntheticOutline0.m("refreshing carrier info for reason: ", str, " location=", str1);
    }
}
