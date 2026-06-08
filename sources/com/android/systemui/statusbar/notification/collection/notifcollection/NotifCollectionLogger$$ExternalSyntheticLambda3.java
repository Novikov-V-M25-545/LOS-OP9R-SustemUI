package com.android.systemui.statusbar.notification.collection.notifcollection;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.keyguard.logging.BiometricMessageDeferralLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotifCollectionLogger$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ NotifCollectionLogger$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                String strLogKey = NotificationUtils.logKey((String) obj);
                return strLogKey != null ? strLogKey : "null";
            case 1:
                LogMessage logMessage = (LogMessage) obj;
                return TraceContextElement$$ExternalSyntheticOutline0.m("SystemServer cancelled: ", logMessage.getStr1(), " reason=", NotifCollectionLoggerKt.cancellationReasonDebugString(logMessage.getInt1()));
            case 2:
                LogMessage logMessage2 = (LogMessage) obj;
                String str1 = logMessage2.getStr1();
                return FixedIntInsets$$ExternalSyntheticOutline0.m(ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(logMessage2.getInt1(), "LOCALLY DISMISSED ", str1, " (", "/"), logMessage2.getInt2(), ")");
            case 3:
                LogMessage logMessage3 = (LogMessage) obj;
                String str12 = logMessage3.getStr1();
                return FixedIntInsets$$ExternalSyntheticOutline0.m(ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(logMessage3.getInt1(), "LOCALLY DISMISS Already Dismissed ", str12, " (", "/"), logMessage3.getInt2(), ")");
            case 4:
                LogMessage logMessage4 = (LogMessage) obj;
                return TraceContextElement$$ExternalSyntheticOutline0.m("Dismissing ", logMessage4.getStr2(), " for: ", logMessage4.getStr1());
            case 5:
                LogMessage logMessage5 = (LogMessage) obj;
                String str13 = logMessage5.getStr1();
                String str2 = logMessage5.getStr2();
                String str3 = logMessage5.getStr3();
                StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("UPDATED INTERNALLY ", str13, " BY ", str2, " BECAUSE ");
                sbM.append(str3);
                return sbM.toString();
            case 6:
                LogMessage logMessage6 = (LogMessage) obj;
                String str14 = logMessage6.getStr1();
                String str22 = logMessage6.getStr2();
                String str32 = logMessage6.getStr3();
                StringBuilder sbM2 = TrackGroup$$ExternalSyntheticOutline0.m("FAILED INTERNAL UPDATE ", str14, " BY ", str22, " BECAUSE ");
                sbM2.append(str32);
                return sbM2.toString();
            case 7:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Ignoring: entry already cancelled by server: ", ((LogMessage) obj).getStr1());
            case 8:
                LogMessage logMessage7 = (LogMessage) obj;
                String str23 = logMessage7.getStr2();
                String str33 = logMessage7.getStr3();
                String str15 = logMessage7.getStr1();
                StringBuilder sbM3 = TrackGroup$$ExternalSyntheticOutline0.m("Mismatch: current ", str23, " is ", str33, " for: ");
                sbM3.append(str15);
                return sbM3.toString();
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                LogMessage logMessage8 = (LogMessage) obj;
                String str16 = logMessage8.getStr1();
                return FixedIntInsets$$ExternalSyntheticOutline0.m(ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(logMessage8.getInt1(), "CLEAR ALL DISMISSAL INTERCEPTED ", str16, " (", "/"), logMessage8.getInt2(), ")");
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(((LogMessage) obj).getInt1(), "DISMISS ALL notifications for user ");
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("RemoteException while attempting to clear all notifications:\n", ((LogMessage) obj).getStr1());
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                LogMessage logMessage9 = (LogMessage) obj;
                int int1 = logMessage9.getInt1();
                int int2 = logMessage9.getInt2();
                String str17 = logMessage9.getStr1();
                StringBuilder sbM4 = MutableObjectList$$ExternalSyntheticOutline0.m(int1, int2, "Ranking update is missing ranking for ", " entries (", " new): ");
                sbM4.append(str17);
                return sbM4.toString();
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                String strLogKey2 = NotificationUtils.logKey((NotificationEntry) obj);
                return strLogKey2 != null ? strLogKey2 : "null";
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Ranking map contents: ", ((LogMessage) obj).getStr1());
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                LogMessage logMessage10 = (LogMessage) obj;
                return BiometricMessageDeferralLogger$$ExternalSyntheticOutline0.m(logMessage10.getInt1(), "Ranking update now contains rankings for ", " previously inconsistent entries: ", logMessage10.getStr1());
            case 16:
                String strLogKey3 = NotificationUtils.logKey((String) obj);
                return strLogKey3 != null ? strLogKey3 : "null";
            default:
                LogMessage logMessage11 = (LogMessage) obj;
                int int12 = logMessage11.getInt1();
                int int22 = logMessage11.getInt2();
                String str18 = logMessage11.getStr1();
                StringBuilder sbM5 = MutableObjectList$$ExternalSyntheticOutline0.m(int12, int22, "Collection missing ", " entries in ranking update. Just found ", ": ");
                sbM5.append(str18);
                return sbM5.toString();
        }
    }
}
