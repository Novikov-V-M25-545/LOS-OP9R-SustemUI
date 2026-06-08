package com.android.systemui.shade;

import com.android.systemui.log.core.LogMessage;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShadeLogger$$ExternalSyntheticLambda21 implements Function1 {
    public /* synthetic */ Boolean f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        Boolean bool = this.f$0;
        LogMessage logMessage = (LogMessage) obj;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            str = "SHADE TOUCH REROUTED";
        } else if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            str = "SHADE TOUCH BLOCKED";
        } else {
            if (bool != null) {
                throw new NoWhenBranchMatchedException();
            }
            str = "SHADE TOUCH DISPATCHED";
        }
        return str + ": eventTime=" + logMessage.getLong1() + ",downTime=" + logMessage.getLong2() + ", reason=" + logMessage.getStr1();
    }
}
