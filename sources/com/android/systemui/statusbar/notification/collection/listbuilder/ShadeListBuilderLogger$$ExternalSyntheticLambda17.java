package com.android.systemui.statusbar.notification.collection.listbuilder;

import androidx.concurrent.futures.AbstractResolvableFuture$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShadeListBuilderLogger$$ExternalSyntheticLambda17 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ String f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        String str = this.f$0;
        LogMessage logMessage = (LogMessage) obj;
        switch (i) {
            case 0:
                String str2 = str + "[" + logMessage.getInt1() + "] " + logMessage.getStr1();
                return logMessage.getBool1() ? AbstractResolvableFuture$$ExternalSyntheticOutline0.m(str2, " rank=", logMessage.getStr2()) : str2;
            case 1:
                String str3 = str + "  [*] " + logMessage.getStr1() + " (summary)";
                if (!logMessage.getBool1()) {
                    return str3;
                }
                return str3 + " rank=" + logMessage.getInt2();
            default:
                String str4 = str + "  [" + logMessage.getInt1() + "] " + logMessage.getStr1();
                if (!logMessage.getBool1()) {
                    return str4;
                }
                return str4 + " rank=" + logMessage.getInt2();
        }
    }
}
