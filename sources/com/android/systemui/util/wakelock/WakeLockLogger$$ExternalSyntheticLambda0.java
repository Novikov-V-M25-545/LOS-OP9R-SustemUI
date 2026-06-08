package com.android.systemui.util.wakelock;

import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WakeLockLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ WakeLockLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                int int1 = logMessage.getInt1();
                StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("Acquire tag=", str1, " reason=", str2, " count=");
                sbM.append(int1);
                return sbM.toString();
            default:
                String str12 = logMessage.getStr1();
                String str22 = logMessage.getStr2();
                int int12 = logMessage.getInt1();
                StringBuilder sbM2 = TrackGroup$$ExternalSyntheticOutline0.m("Release tag=", str12, " reason=", str22, " count=");
                sbM2.append(int12);
                return sbM2.toString();
        }
    }
}
