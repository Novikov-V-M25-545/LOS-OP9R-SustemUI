package com.android.systemui.media.controls.domain.pipeline;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaTimeoutLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MediaTimeoutLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("deliver delayed playback state for ", logMessage.getStr1());
            case 1:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("cancellation already exists for ", logMessage.getStr1());
            case 2:
                return TraceContextElement$$ExternalSyntheticOutline0.m("timeout cancelled for ", logMessage.getStr1(), ", reason: ", logMessage.getStr2());
            case 3:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("reuse listener: ", logMessage.getStr1());
            case 4:
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                boolean bool1 = logMessage.getBool1();
                StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("migrate from ", str1, " to ", str2, ", had listener? ");
                sbM.append(bool1);
                return sbM.toString();
            case 5:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("session destroyed ", logMessage.getStr1());
            case 6:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("updating ", logMessage.getStr1(), ", was playing? ", logMessage.getBool1());
            case 7:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("execute timeout for ", logMessage.getStr1());
            case 8:
                String str12 = logMessage.getStr1();
                boolean bool12 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                StringBuilder sbM2 = CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("schedule timeout ", str12, ", playing=", bool12, " resumption=");
                sbM2.append(bool2);
                return sbM2.toString();
            default:
                return TraceContextElement$$ExternalSyntheticOutline0.m("state update: key=", logMessage.getStr1(), " state=", logMessage.getStr2());
        }
    }
}
