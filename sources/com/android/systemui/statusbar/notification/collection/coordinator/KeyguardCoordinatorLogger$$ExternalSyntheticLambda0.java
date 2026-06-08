package com.android.systemui.statusbar.notification.collection.coordinator;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.keyguard.logging.BiometricMessageDeferralLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class KeyguardCoordinatorLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ KeyguardCoordinatorLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return (((LogMessage) obj).getBool1() ? "Start" : "Stop").concat(" tracking unseen notifications.");
            case 1:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Stop tracking removed notification for lockscreen seen duration threshold: ", ((LogMessage) obj).getStr1());
            case 2:
                LogMessage logMessage = (LogMessage) obj;
                return logMessage.getInt1() + " Notifications have been marked as seen now that device is unlocked. " + logMessage.getInt2() + " notifications remain unseen.";
            case 3:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Unseen notif removed: ", ((LogMessage) obj).getStr1());
            case 4:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("UI showing unseen filter treatment: ", ((LogMessage) obj).getBool1());
            case 5:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Tracking new notification for lockscreen seen duration threshold: ", ((LogMessage) obj).getStr1());
            case 6:
                LogMessage logMessage2 = (LogMessage) obj;
                return BiometricMessageDeferralLogger$$ExternalSyntheticOutline0.m(logMessage2.getInt1(), "Tracking ", " unseen notifications for lockscreen seen duration threshold: ", logMessage2.getStr1());
            case 7:
                return ((NotificationEntry) obj).key;
            case 8:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Notification marked as seen on lockscreen removed: ", ((LogMessage) obj).getStr1());
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Reset tracking updated notification for lockscreen seen duration threshold: ", ((LogMessage) obj).getStr1());
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                LogMessage logMessage3 = (LogMessage) obj;
                String str1 = logMessage3.getStr1();
                String str2 = logMessage3.getStr2();
                long long1 = logMessage3.getLong1();
                StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("Unseen notif updated: ", str1, ", source: ", str2, ", postTime: ");
                sbM.append(long1);
                return sbM.toString();
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                LogMessage logMessage4 = (LogMessage) obj;
                return "Unseen notif added: " + logMessage4.getStr1() + ", postTime: " + logMessage4.getLong1();
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Unseen notif has become heads up: ", ((LogMessage) obj).getStr1());
            default:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Notification [", ((LogMessage) obj).getStr1(), "] on lockscreen will be marked as seen when unlocked.");
        }
    }
}
