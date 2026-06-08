package com.android.systemui.statusbar.notification.collection.notifcollection;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtils;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotifCollectionLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ NotifCollectionLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Registered: ", ((LogMessage) obj).getStr1());
            case 1:
                String strLogKey = NotificationUtils.logKey((String) obj);
                return strLogKey != null ? strLogKey : "null";
            case 2:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("POSTED ", ((LogMessage) obj).getStr1());
            case 3:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("RELEASED ", ((LogMessage) obj).getStr1());
            case 4:
                LogMessage logMessage = (LogMessage) obj;
                return TraceContextElement$$ExternalSyntheticOutline0.m("No notification to remove with key ", logMessage.getStr1(), " reason=", NotifCollectionLoggerKt.cancellationReasonDebugString(logMessage.getInt1()));
            case 5:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("UPDATED ", ((LogMessage) obj).getStr1());
            case 6:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Reusing existing registration: ", ((LogMessage) obj).getStr1());
            case 7:
                LogMessage logMessage2 = (LogMessage) obj;
                return TraceContextElement$$ExternalSyntheticOutline0.m("REMOVED ", logMessage2.getStr1(), " reason=", NotifCollectionLoggerKt.cancellationReasonDebugString(logMessage2.getInt1()));
            case 8:
                LogMessage logMessage3 = (LogMessage) obj;
                return TraceContextElement$$ExternalSyntheticOutline0.m("LIFETIME EXTENDED: ", logMessage3.getStr1(), " by ", logMessage3.getStr2());
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Registered: ", ((LogMessage) obj).getStr1());
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("CANCEL LOCAL DISMISS Not Dismissed ", ((LogMessage) obj).getStr1());
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                LogMessage logMessage4 = (LogMessage) obj;
                String str2 = logMessage4.getStr2();
                String str3 = logMessage4.getStr3();
                String str1 = logMessage4.getStr1();
                StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("Dismissing ", str2, " (key=", str3, ") for: ");
                sbM.append(str1);
                return sbM.toString();
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                LogMessage logMessage5 = (LogMessage) obj;
                return ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("LOCALLY DISMISS Already Parent-Dismissed Child ", logMessage5.getStr1(), " of parent ", logMessage5.getStr2(), " ("), logMessage5.getInt1(), "/", logMessage5.getInt2(), ")");
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                LogMessage logMessage6 = (LogMessage) obj;
                String str12 = logMessage6.getStr1();
                int int1 = logMessage6.getInt1();
                int int2 = logMessage6.getInt2();
                String str22 = logMessage6.getStr2();
                StringBuilder sbM791m = ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(int1, "DISMISS Already Parent-Dismissed ", str12, " (", "/");
                sbM791m.append(int2);
                sbM791m.append(") with summary ");
                sbM791m.append(str22);
                return sbM791m.toString();
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                LogMessage logMessage7 = (LogMessage) obj;
                return FixedIntInsets$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("LIFETIME EXTENSION ENDED for ", logMessage7.getStr1(), " by '", logMessage7.getStr2(), "'; "), logMessage7.getInt1(), " remaining extensions");
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                LogMessage logMessage8 = (LogMessage) obj;
                String str13 = logMessage8.getStr1();
                return FixedIntInsets$$ExternalSyntheticOutline0.m(ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(logMessage8.getInt1(), "DISMISS Non Existent ", str13, " (", "/"), logMessage8.getInt2(), ")");
            case 16:
                LogMessage logMessage9 = (LogMessage) obj;
                String str14 = logMessage9.getStr1();
                return FixedIntInsets$$ExternalSyntheticOutline0.m(ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(logMessage9.getInt1(), "LOCALLY DISMISS Already Dismissed ", str14, " (", "/"), logMessage9.getInt2(), ")");
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                LogMessage logMessage10 = (LogMessage) obj;
                return ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(logMessage10.getInt1(), "POSTED GROUP ", logMessage10.getStr1(), " (", " events)");
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                LogMessage logMessage11 = (LogMessage) obj;
                return ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("LOCALLY DISMISS Already Dismissed Child ", logMessage11.getStr1(), " of parent ", logMessage11.getStr2(), " ("), logMessage11.getInt1(), "/", logMessage11.getInt2(), ")");
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                LogMessage logMessage12 = (LogMessage) obj;
                String str15 = logMessage12.getStr1();
                return FixedIntInsets$$ExternalSyntheticOutline0.m(ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(logMessage12.getInt1(), "LOCALLY DISMISS Non Existent ", str15, " (", "/"), logMessage12.getInt2(), ")");
            case 20:
                LogMessage logMessage13 = (LogMessage) obj;
                String str16 = logMessage13.getStr1();
                return FixedIntInsets$$ExternalSyntheticOutline0.m(ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(logMessage13.getInt1(), "DISMISS INTERCEPTED ", str16, " (", "/"), logMessage13.getInt2(), ")");
            case 21:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("LOCALLY DISMISSED Already Canceled ", ((LogMessage) obj).getStr1(), ". Trying to remove.");
            case 22:
                LogMessage logMessage14 = (LogMessage) obj;
                int int12 = logMessage14.getInt1();
                int int22 = logMessage14.getInt2();
                String str17 = logMessage14.getStr1();
                StringBuilder sbM2 = MutableObjectList$$ExternalSyntheticOutline0.m(int12, int22, "Collection missing ", " entries in ranking update. Just lost ", ": ");
                sbM2.append(str17);
                return sbM2.toString();
            case 23:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Double run: ", ((LogMessage) obj).getStr1());
            case 24:
                LogMessage logMessage15 = (LogMessage) obj;
                String str18 = logMessage15.getStr1();
                int int13 = logMessage15.getInt1();
                int int23 = logMessage15.getInt2();
                String str23 = logMessage15.getStr2();
                String str32 = logMessage15.getStr3();
                StringBuilder sbM791m2 = ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(int13, "LOCALLY DISMISS Mismatch ", str18, " (", "/");
                sbM791m2.append(int23);
                sbM791m2.append("): dismissing @");
                sbM791m2.append(str23);
                sbM791m2.append(" but stored @");
                sbM791m2.append(str32);
                return sbM791m2.toString();
            case 25:
                LogMessage logMessage16 = (LogMessage) obj;
                String str19 = logMessage16.getStr1();
                int int14 = logMessage16.getInt1();
                int int24 = logMessage16.getInt2();
                String str24 = logMessage16.getStr2();
                StringBuilder sbM791m3 = ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(int14, "RemoteException while attempting to clear ", str19, " (", "/");
                sbM791m3.append(int24);
                sbM791m3.append("):\n");
                sbM791m3.append(str24);
                return sbM791m3.toString();
            case 26:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("System server double cancelled: ", ((LogMessage) obj).getStr1());
            case 27:
                LogMessage logMessage17 = (LogMessage) obj;
                return ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("LOCALLY DISMISSED CHILD (inferred): ", logMessage17.getStr1(), " of parent ", logMessage17.getStr2(), " ("), logMessage17.getInt1(), "/", logMessage17.getInt2(), ")");
            case 28:
                LogMessage logMessage18 = (LogMessage) obj;
                String str25 = logMessage18.getStr2();
                String str110 = logMessage18.getStr1();
                String str33 = logMessage18.getStr3();
                StringBuilder sbM3 = TrackGroup$$ExternalSyntheticOutline0.m("While ending lifetime extension by ", str25, " of ", str110, ", entry in collection is ");
                sbM3.append(str33);
                return sbM3.toString();
            default:
                LogMessage logMessage19 = (LogMessage) obj;
                String str111 = logMessage19.getStr1();
                return FixedIntInsets$$ExternalSyntheticOutline0.m(ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(logMessage19.getInt1(), "DISMISS Already Dismissed ", str111, " (", "/"), logMessage19.getInt2(), ")");
        }
    }
}
