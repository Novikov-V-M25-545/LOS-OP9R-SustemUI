package com.android.systemui.ambient.touch;

import com.android.systemui.ambient.touch.TouchMonitor;
import com.android.systemui.log.core.LogMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TouchMonitor$3$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ TouchHandler f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ TouchMonitor.TouchSessionImpl f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TouchHandler touchHandler = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        TouchMonitor.TouchSessionImpl touchSessionImpl = this.f$3;
        LogMessage logMessage = (LogMessage) obj;
        logMessage.setStr1(touchHandler.getClass().getSimpleName());
        logMessage.setLong1(i);
        logMessage.setLong2(i2);
        logMessage.setInt1(touchSessionImpl.hashCode());
        return Unit.INSTANCE;
    }
}
