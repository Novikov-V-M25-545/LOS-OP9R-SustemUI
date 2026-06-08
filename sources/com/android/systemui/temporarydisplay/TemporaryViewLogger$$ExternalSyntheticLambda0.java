package com.android.systemui.temporarydisplay;

import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import androidx.room.TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TemporaryViewLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ TemporaryViewLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return "View's appearance animation failed. Forcing view display manually.";
            case 1:
                return TraceContextElement$$ExternalSyntheticOutline0.m("View with id=", logMessage.getStr2(), " is removed due to: ", logMessage.getStr1());
            case 2:
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                String str3 = logMessage.getStr3();
                String hexString = Integer.toHexString(logMessage.getInt1());
                StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("Adding view to window manager. id=", str1, " window=", str2, " view=");
                sbM.append(str3);
                sbM.append("(id=");
                sbM.append(hexString);
                sbM.append(")");
                return sbM.toString();
            case 3:
                String str = logMessage.getBool1() ? " due to reinflation" : "";
                String str12 = logMessage.getStr1();
                String str22 = logMessage.getStr2();
                String str32 = logMessage.getStr3();
                String hexString2 = Integer.toHexString(logMessage.getInt1());
                StringBuilder sbM2 = TrackGroup$$ExternalSyntheticOutline0.m("Removing view from window manager", str, ". id=", str12, " window=");
                TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sbM2, str22, " view=", str32, "(id=");
                return MediaType$$ExternalSyntheticOutline0.m(sbM2, hexString2, ")");
            case 4:
                return "View's disappearance animation failed.";
            case 5:
                String str13 = logMessage.getStr1();
                String str23 = logMessage.getStr2();
                String str33 = logMessage.getStr3();
                StringBuilder sbM3 = TrackGroup$$ExternalSyntheticOutline0.m("View timeout has already expired; removing. id=", str13, " window=", str23, " priority=");
                sbM3.append(str33);
                return sbM3.toString();
            case 6:
                String str14 = logMessage.getStr1();
                String str24 = logMessage.getStr2();
                String str34 = logMessage.getStr3();
                StringBuilder sbM4 = TrackGroup$$ExternalSyntheticOutline0.m("New view can't be displayed because higher priority view is currently displayed. New view id=", str14, " window=", str24, " priority=");
                sbM4.append(str34);
                return sbM4.toString();
            case 7:
                String str15 = logMessage.getStr1();
                String str25 = logMessage.getStr2();
                String str35 = logMessage.getStr3();
                StringBuilder sbM5 = TrackGroup$$ExternalSyntheticOutline0.m("View hidden in favor of newer view. Hidden view id=", str15, " window=", str25, " priority=");
                sbM5.append(str35);
                return sbM5.toString();
            case 8:
                String str16 = logMessage.getStr1();
                String str26 = logMessage.getStr2();
                String str36 = logMessage.getStr3();
                StringBuilder sbM6 = TrackGroup$$ExternalSyntheticOutline0.m("Existing view updated with new data. id=", str16, " window=", str26, " priority=");
                sbM6.append(str36);
                return sbM6.toString();
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return TraceContextElement$$ExternalSyntheticOutline0.m("Removal of view with id=", logMessage.getStr2(), " is ignored because ", logMessage.getStr1());
            default:
                String str17 = logMessage.getStr1();
                String str27 = logMessage.getStr2();
                String str37 = logMessage.getStr3();
                StringBuilder sbM7 = TrackGroup$$ExternalSyntheticOutline0.m("View added. id=", str17, " window=", str27, " priority=");
                sbM7.append(str37);
                return sbM7.toString();
        }
    }
}
