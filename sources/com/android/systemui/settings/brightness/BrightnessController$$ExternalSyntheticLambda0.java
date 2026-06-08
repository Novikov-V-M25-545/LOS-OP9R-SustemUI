package com.android.systemui.settings.brightness;

import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BrightnessController$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        return "%s brightness set in display %d to %.3f".formatted(logMessage.getBool1() ? "Starting" : "Finishing", Integer.valueOf(logMessage.getInt1()), Double.valueOf(logMessage.getDouble1()));
    }
}
