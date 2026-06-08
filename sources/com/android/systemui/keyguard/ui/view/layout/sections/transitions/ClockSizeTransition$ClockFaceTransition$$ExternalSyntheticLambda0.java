package com.android.systemui.keyguard.ui.view.layout.sections.transitions;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import androidx.room.TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.systemui.customization.clocks.ClockLogger;
import com.android.systemui.log.LogcatOnlyMessageBuffer;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ClockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ClockSizeTransition$ClockFaceTransition$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Adding large clock views: ", logMessage.getStr1());
            case 1:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Holding position of ");
            case 2:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Failed to find smartspace equivalent target under ", logMessage.getStr1());
            case 3:
                return TraceContextElement$$ExternalSyntheticOutline0.m("Couldn't create animator: startValues=", logMessage.getStr1(), "; endValues=", logMessage.getStr2());
            case 4:
                String str1 = logMessage.getStr1();
                LogcatOnlyMessageBuffer logcatOnlyMessageBuffer = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                String visText = ClockLogger.Companion.getVisText(logMessage.getInt1());
                String visText2 = ClockLogger.Companion.getVisText(logMessage.getInt2());
                String str2 = logMessage.getStr2();
                String str3 = logMessage.getStr3();
                StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("Skipping no-op transition: ", str1, "; vis: ", visText, " -> ");
                TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sbM, visText2, "; alpha: ", str2, "; bounds: ");
                return MediaType$$ExternalSyntheticOutline0.m(sbM, str3, "; ");
            case 5:
                String str12 = logMessage.getStr1();
                LogcatOnlyMessageBuffer logcatOnlyMessageBuffer2 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                String visText3 = ClockLogger.Companion.getVisText(logMessage.getInt1());
                String visText4 = ClockLogger.Companion.getVisText(logMessage.getInt2());
                String str22 = logMessage.getStr2();
                String str32 = logMessage.getStr3();
                StringBuilder sbM2 = TrackGroup$$ExternalSyntheticOutline0.m("transitioning: ", str12, "; vis: ", visText3, " -> ");
                TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sbM2, visText4, "; alpha: ", str22, "; bounds: ");
                return MediaType$$ExternalSyntheticOutline0.m(sbM2, str32, ";");
            default:
                String str13 = logMessage.getStr1();
                String str23 = logMessage.getStr2();
                int int1 = logMessage.getInt1();
                double double1 = logMessage.getDouble1();
                LogcatOnlyMessageBuffer logcatOnlyMessageBuffer3 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                return str13 + ": " + str23 + "; fract=" + int1 + "%; alpha=" + double1 + "; vis=" + ClockLogger.Companion.getVisText(logMessage.getInt2()) + "; bounds=" + logMessage.getStr3() + ";";
        }
    }
}
