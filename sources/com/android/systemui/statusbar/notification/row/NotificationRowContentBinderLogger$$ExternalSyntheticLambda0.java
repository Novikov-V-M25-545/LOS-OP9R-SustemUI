package com.android.systemui.statusbar.notification.row;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.row.NotificationRowContentBinderLogger;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationRowContentBinderLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                String str3 = logMessage.getStr3();
                StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("async task for ", str1, " got exception ", str2, ": ");
                sbM.append(str3);
                return sbM.toString();
            case 1:
                return TraceContextElement$$ExternalSyntheticOutline0.m("async task for ", logMessage.getStr1(), ": ", logMessage.getStr2());
            case 2:
                String strFlagToString = NotificationRowContentBinderLogger.Companion.flagToString(logMessage.getInt1());
                String str12 = logMessage.getStr1();
                boolean bool1 = logMessage.getBool1();
                StringBuilder sbM2 = TrackGroup$$ExternalSyntheticOutline0.m("inflateSingleLineView, inflationFlags: ", strFlagToString, " for ", str12, ", isConversation: ");
                sbM2.append(bool1);
                return sbM2.toString();
            case 3:
                return TraceContextElement$$ExternalSyntheticOutline0.m("binding views ", NotificationRowContentBinderLogger.Companion.flagToString(logMessage.getInt1()), " for ", logMessage.getStr1());
            case 4:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("not inflating ", logMessage.getStr1(), ": row was removed");
            case 5:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("aborted task to cancel binding ", logMessage.getStr1());
            default:
                return TraceContextElement$$ExternalSyntheticOutline0.m("unbinding views ", NotificationRowContentBinderLogger.Companion.flagToString(logMessage.getInt1()), " for ", logMessage.getStr1());
        }
    }
}
