package com.android.systemui.media.controls.ui.controller;

import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.StatusBarState;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class KeyguardMediaControllerLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ KeyguardMediaControllerLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str1 = logMessage.getStr1();
                String string = StatusBarState.toString(logMessage.getInt1());
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                boolean bool3 = logMessage.getBool3();
                boolean bool4 = logMessage.getBool4();
                boolean z = logMessage.getInt2() == 1;
                String str2 = logMessage.getStr2();
                StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("refreshMediaPosition(reason=", str1, ", currentState=", string, ", visible=");
                BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", useSplitShade=", ", keyguardOrUserSwitcher=", sbM, bool1, bool2);
                BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", mediaHostVisible=", ", bypassNotEnabled=", sbM, bool3, bool4);
                sbM.append(z);
                sbM.append(", shouldBeVisibleForSplitShade=");
                sbM.append(str2);
                sbM.append(")");
                return sbM.toString();
            default:
                return MotionLayout$$ExternalSyntheticOutline0.m("activeMediaContainerVisibility(reason=", logMessage.getStr1(), ", activeContainer=", logMessage.getStr2(), ")");
        }
    }
}
