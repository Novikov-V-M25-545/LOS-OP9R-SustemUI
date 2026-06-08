package com.android.systemui.common.data.repository;

import android.os.UserHandle;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PackageUpdateLogger$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        UserHandle userHandleForUid = UserHandle.getUserHandleForUid(logMessage.getInt1());
        String str1 = logMessage.getStr1();
        int int1 = logMessage.getInt1();
        String str2 = logMessage.getStr2();
        StringBuilder sbM791m = ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(int1, "Package ", str1, " (", ") ");
        sbM791m.append(str2);
        sbM791m.append(" on user ");
        sbM791m.append(userHandleForUid);
        return sbM791m.toString();
    }
}
