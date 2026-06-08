package com.android.systemui.statusbar.notification;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.room.TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardActiveUnlockModel$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.StatusBarState;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationWakeUpCoordinatorLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return "setVisibilityAmount(" + logMessage.getDouble1() + ")";
            case 1:
                return "setHideAmount(" + logMessage.getDouble1() + ")";
            case 2:
                return "setDozeAmountOverride(dozing=" + logMessage.getBool1() + ", source=\"" + logMessage.getStr1() + "\")";
            case 3:
                return "onDozeAmountChanged(linear=" + logMessage.getDouble1() + ", eased=" + logMessage.getStr2() + ")";
            case 4:
                double double1 = logMessage.getDouble1();
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                String string = StatusBarState.toString(logMessage.getInt1());
                boolean bool1 = logMessage.getBool1();
                StringBuilder sb = new StringBuilder("updateDozeAmount() inputLinear=");
                sb.append(double1);
                sb.append(" hardOverride=");
                sb.append(str1);
                TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sb, " outputLinear=", str2, " state=", string);
                sb.append(" changed=");
                sb.append(bool1);
                return sb.toString();
            case 5:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("maybeClearHardDozeAmountOverrideHidingNotifs() ", logMessage.getStr1());
            case 6:
                return TraceContextElement$$ExternalSyntheticOutline0.m("onStateChanged(newState=", StatusBarState.toString(logMessage.getInt1()), ") stored=", StatusBarState.toString(logMessage.getInt2()));
            case 7:
                double double12 = logMessage.getDouble1();
                boolean bool12 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                boolean bool3 = logMessage.getBool3();
                boolean bool4 = logMessage.getBool4();
                StringBuilder sb2 = new StringBuilder("onPanelExpansionChanged(");
                sb2.append(double12);
                sb2.append("): collapsedEnoughToHide: ");
                sb2.append(bool12);
                KeyguardActiveUnlockModel$$ExternalSyntheticOutline0.m(" -> ", ", canShowPulsingHuns: ", sb2, bool2, bool3);
                sb2.append(" -> ");
                sb2.append(bool4);
                return sb2.toString();
            default:
                return ClockEventController$$ExternalSyntheticOutline0.m("setWakingUp(wakingUp=", ")", logMessage.getBool1());
        }
    }
}
