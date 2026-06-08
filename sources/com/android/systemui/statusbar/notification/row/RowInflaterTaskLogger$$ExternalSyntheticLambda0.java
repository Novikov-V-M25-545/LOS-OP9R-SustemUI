package com.android.systemui.statusbar.notification.row;

import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RowInflaterTaskLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return "created row in " + logMessage.getLong1() + " ms for " + logMessage.getStr1();
            case 1:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("started row inflation for ", logMessage.getStr1());
            default:
                String str = logMessage.getBool1() ? "cancelled " : "";
                long long1 = logMessage.getLong1();
                String str1 = logMessage.getStr1();
                StringBuilder sb = new StringBuilder("finished ");
                sb.append(str);
                sb.append("row inflation in ");
                sb.append(long1);
                return MediaType$$ExternalSyntheticOutline0.m(sb, " ms for ", str1);
        }
    }
}
