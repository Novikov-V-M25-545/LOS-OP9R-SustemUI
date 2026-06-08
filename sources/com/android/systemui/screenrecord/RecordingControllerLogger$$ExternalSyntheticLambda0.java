package com.android.systemui.screenrecord;

import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecordingControllerLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean bool1;
        String str;
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                bool1 = logMessage.getBool1();
                str = "Updating state. isRecording=";
                break;
            case 1:
                return "Couldn't stop recording because stop intent was null";
            case 2:
                return "Couldn't stop recording";
            case 3:
                return "Stopping recording";
            case 4:
                return "Couldn't cancel countdown because timer was null";
            case 5:
                return "Record countdown cancelled";
            case 6:
                return "Received update intent with no state";
            case 7:
                return "Sent start intent";
            case 8:
                return "Pending intent was cancelled";
            default:
                bool1 = logMessage.getBool1();
                str = "Update intent has state. isRecording=";
                break;
        }
        return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m(str, bool1);
    }
}
