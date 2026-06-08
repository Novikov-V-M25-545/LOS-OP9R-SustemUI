package com.android.systemui.activity.data.repository;

import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return TextUndoManager$$ExternalSyntheticOutline0.m(logMessage.getStr1(), ": Security exception on #addOnUidImportanceListener");
            case 1:
                return logMessage.getStr1() + ": Setting lastAppVisibleTime=" + logMessage.getLong1();
            case 2:
                return logMessage.getStr1() + ": #onUidImportance. importance=" + logMessage.getInt1() + ", isAppVisible=" + logMessage.getBool1();
            case 3:
                return logMessage.getStr1() + ": Starting UID observation. isAppVisible=" + logMessage.getBool1();
            default:
                return TextUndoManager$$ExternalSyntheticOutline0.m(logMessage.getStr1(), ": Security exception on #getUidImportance");
        }
    }
}
