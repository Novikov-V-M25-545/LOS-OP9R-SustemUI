package com.android.systemui.customization.clocks;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.systemui.customization.clocks.ClockLogger;
import com.android.systemui.log.LogcatOnlyMessageBuffer;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.keyguard.VPointF;
import com.android.systemui.plugins.keyguard.VRect;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ClockLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ClockLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                LogcatOnlyMessageBuffer logcatOnlyMessageBuffer = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                String str1 = logMessage.getStr1();
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("onDraw(", str1 != null ? StringsKt__StringsJVMKt.replace$default(str1, "\n", "\\n") : null, ")");
            case 1:
                LogcatOnlyMessageBuffer logcatOnlyMessageBuffer2 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("setVisibility(", ClockLogger.Companion.getVisText(logMessage.getInt1()), ")");
            case 2:
                return "setAlpha(" + logMessage.getDouble1() + ")";
            case 3:
                LogcatOnlyMessageBuffer logcatOnlyMessageBuffer3 = ClockLogger.DEFAULT_MESSAGE_BUFFER;
                return MotionLayout$$ExternalSyntheticOutline0.m("onMeasure(", ClockLogger.Companion.getSpecText(logMessage.getInt1()), ", ", ClockLogger.Companion.getSpecText(logMessage.getInt2()), ")");
            case 4:
                return "animateDoze(isDozing=" + logMessage.getBool1() + ", isAnimated=" + logMessage.getBool2() + ")";
            case 5:
                return ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "onViewAdded(", logMessage.getStr1(), " @", ")");
            case 6:
                return "onLayout(" + logMessage.getBool1() + ", " + VRect.m2473toStringimpl(VRect.Companion.m2477fromLongO3xew5g(logMessage.getLong1())) + ")";
            case 7:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("onTimeFormatChanged(", logMessage.getStr1(), ")");
            case 8:
                return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("updateAxes(LS = ", logMessage.getStr1(), ", AOD = ", logMessage.getStr2(), ", isAnimated="), logMessage.getBool1(), ")");
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("onLocaleChanged(", logMessage.getStr1(), ")");
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return "animateFidget(" + VPointF.m2434toStringimpl(VPointF.Companion.m2439fromLongP4Swj8A(logMessage.getLong1())) + ", isSuppressed=" + logMessage.getBool1() + "})";
            default:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("onTimeZoneChanged(", logMessage.getStr1(), ")");
        }
    }
}
