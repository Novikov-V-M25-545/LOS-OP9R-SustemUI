package com.android.systemui.statusbar.notification.headsup;

import androidx.compose.animation.core.TransitionKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HeadsUpManagerLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ HeadsUpManagerLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Add to next: ", logMessage.getStr1());
            case 1:
                return TraceContextElement$$ExternalSyntheticOutline0.m("request: cancel auto remove of ", logMessage.getStr1(), " reason: ", logMessage.getStr2());
            case 2:
                return "has pinned notification changed to " + logMessage.getBool1() + ", status=" + logMessage.getStr1();
            case 3:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("package snoozed when queried ", logMessage.getStr1());
            case 4:
                return TraceContextElement$$ExternalSyntheticOutline0.m("request: reschedule auto remove of ", logMessage.getStr1(), " reason: ", logMessage.getStr2());
            case 5:
                return logMessage.getStr2() + " => set entry pinned " + logMessage.getStr1() + " pinned: " + logMessage.getStr3();
            case 6:
                return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "snooze length changed: ", "ms");
            case 7:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("remove entry after expand: ", logMessage.getStr1());
            case 8:
                String str1 = logMessage.getStr1();
                boolean bool1 = logMessage.getBool1();
                String str2 = logMessage.getStr2();
                String str3 = logMessage.getStr3();
                StringBuilder sb = new StringBuilder();
                sb.append(str1);
                sb.append("\n=> AC[enabled:");
                sb.append(bool1);
                sb.append("] delete: ");
                sb.append(str2);
                return MediaType$$ExternalSyntheticOutline0.m(sb, "\n=> ", str3);
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return TraceContextElement$$ExternalSyntheticOutline0.m("cancel auto remove of ", logMessage.getStr1(), " reason: ", logMessage.getStr2());
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return "release all immediately";
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return TraceContextElement$$ExternalSyntheticOutline0.m("[AC] ", logMessage.getStr1(), " ", logMessage.getStr2());
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                String str12 = logMessage.getStr1();
                long long1 = logMessage.getLong1();
                String str22 = logMessage.getStr2();
                StringBuilder sb2 = new StringBuilder("reschedule auto remove of ");
                sb2.append(str12);
                sb2.append(" in ");
                sb2.append(long1);
                return MediaType$$ExternalSyntheticOutline0.m(sb2, " ms reason: ", str22);
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                String str13 = logMessage.getStr1();
                boolean bool12 = logMessage.getBool1();
                String str23 = logMessage.getStr2();
                String str32 = logMessage.getStr3();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str13);
                sb3.append("\n=> AC[enabled:");
                sb3.append(bool12);
                sb3.append("] update: ");
                sb3.append(str23);
                return MediaType$$ExternalSyntheticOutline0.m(sb3, "\n=> ", str32);
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("[AC] dropped:\n ", logMessage.getStr1());
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                String str14 = logMessage.getStr1();
                boolean bool13 = logMessage.getBool1();
                String str24 = logMessage.getStr2();
                StringBuilder sbM = CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("update entry ", str14, " updatePostTime: ", bool13, " reason: ");
                sbM.append(str24);
                return sbM.toString();
            case 16:
                String str15 = logMessage.getStr1();
                long long12 = logMessage.getLong1();
                String str25 = logMessage.getStr2();
                StringBuilder sb4 = new StringBuilder("schedule auto remove of ");
                sb4.append(str15);
                sb4.append(" in ");
                sb4.append(long12);
                return MediaType$$ExternalSyntheticOutline0.m(sb4, " ms reason: ", str25);
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                String str16 = logMessage.getStr1();
                return TransitionKt$$ExternalSyntheticOutline0.m(ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(logMessage.getInt1(), "[AC] ", str16, " | ", " ms | "), logMessage.getStr2(), " ", logMessage.getStr3());
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                String str17 = logMessage.getStr1();
                boolean bool2 = logMessage.getBool2();
                String str26 = logMessage.getStr2();
                StringBuilder sbM2 = CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("update notification ", str17, ". hasEntry: ", bool2, ". requestedPinnedStatus: ");
                sbM2.append(str26);
                return sbM2.toString();
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                String str18 = logMessage.getStr1();
                boolean bool14 = logMessage.getBool1();
                String str27 = logMessage.getStr2();
                StringBuilder sbM3 = CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("request: update notification ", str18, ". hasEntry: ", bool14, ". requestedPinnedStatus: ");
                sbM3.append(str27);
                return sbM3.toString();
            case 20:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("request: show notification ", logMessage.getStr1(), ". isPinnedByUser=", logMessage.getBool1());
            case 21:
                String str19 = logMessage.getStr1();
                boolean bool15 = logMessage.getBool1();
                boolean bool22 = logMessage.getBool2();
                String str28 = logMessage.getStr2();
                StringBuilder sbM4 = CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("remove notification ", str19, " releaseImmediately: ", bool15, " isWaiting: ");
                sbM4.append(bool22);
                sbM4.append(" reason: ");
                sbM4.append(str28);
                return sbM4.toString();
            case 22:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("show notification ", logMessage.getStr1(), ". isPinnedByUser=", logMessage.getBool1());
            case 23:
                return TraceContextElement$$ExternalSyntheticOutline0.m("remove notification ", logMessage.getStr1(), " when headsUpEntry is null, reason: ", logMessage.getStr2());
            case 24:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("unpin entry ", logMessage.getStr1());
            case 25:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("package snoozed ", logMessage.getStr1());
            case 26:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("request: unpin entry ", logMessage.getStr1());
            case 27:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("notification removed ", logMessage.getStr1(), " ");
            default:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("package unsnoozed ", logMessage.getStr1());
        }
    }
}
