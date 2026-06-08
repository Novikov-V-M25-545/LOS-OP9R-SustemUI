package com.android.keyguard.logging;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SimLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SimLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return MediaType$$ExternalSyntheticOutline0.m(MutableObjectList$$ExternalSyntheticOutline0.m(logMessage.getInt1(), logMessage.getInt2(), "handleSimStateChange(subId=", ", slotId=", ", state="), logMessage.getStr1(), ")");
            case 1:
                return "handleServiceStateChange(subId=" + logMessage.getInt1() + ", serviceState=" + logMessage.getStr1() + ")";
            case 2:
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                int int1 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("action ", str1, " state: ", str2, " slotId: ");
                sbM.append(int1);
                sbM.append(" subid: ");
                sbM.append(int2);
                return sbM.toString();
            case 3:
                String str12 = logMessage.getStr1();
                String str22 = logMessage.getStr2();
                int int12 = logMessage.getInt1();
                StringBuilder sbM2 = TrackGroup$$ExternalSyntheticOutline0.m("action ", str12, " serviceState=", str22, " subId=");
                sbM2.append(int12);
                return sbM2.toString();
            case 4:
                return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "reportSimUnlocked(subId=", ")");
            case 5:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("SubInfo:", logMessage.getStr1());
            default:
                return MutableVectorKt$$ExternalSyntheticOutline0.m(logMessage.getInt1(), logMessage.getInt2(), "Previously active subId: ", ", slotId: ", " is now invalid, will remove");
        }
    }
}
