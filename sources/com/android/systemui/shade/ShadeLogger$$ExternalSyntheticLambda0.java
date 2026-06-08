package com.android.systemui.shade;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShadeLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ShadeLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("NPVC mLastFlingWasExpanding set to: ", logMessage.getBool1());
            case 1:
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                boolean bool3 = logMessage.getBool3();
                boolean bool4 = logMessage.getBool4();
                String str1 = logMessage.getStr1();
                StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m("CentralSurfaces updateNotificationPanelTouchState set disabled to: ", "\nisGoingToSleep: ", ", !shouldControlScreenOff: ", bool1, bool2);
                BiometricUnlockLogger$$ExternalSyntheticOutline0.m(",!mDeviceInteractive: ", ", !isPulsing: ", sbM, bool3, bool4);
                sbM.append(str1);
                return sbM.toString();
            case 2:
                String str12 = logMessage.getStr1();
                int int1 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                long long1 = logMessage.getLong1();
                double double1 = logMessage.getDouble1();
                boolean bool12 = logMessage.getBool1();
                boolean bool22 = logMessage.getBool2();
                boolean bool32 = logMessage.getBool3();
                StringBuilder sbM791m = ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(int1, "QsTrackingNotStarted: downTime=", str12, ",initTouchY=", ",y=");
                sbM791m.append(int2);
                sbM791m.append(",h=");
                sbM791m.append(long1);
                sbM791m.append(",slop=");
                sbM791m.append(double1);
                sbM791m.append(",qsExpanded=");
                BiometricUnlockLogger$$ExternalSyntheticOutline0.m(",keyguardShowing=", ",qsExpansion=", sbM791m, bool12, bool22);
                sbM791m.append(bool32);
                return sbM791m.toString();
            case 3:
                boolean bool13 = logMessage.getBool1();
                boolean bool23 = logMessage.getBool2();
                int int12 = logMessage.getInt1();
                int int22 = logMessage.getInt2();
                boolean bool33 = logMessage.getBool3();
                StringBuilder sbM2 = BiometricUnlockLogger$$ExternalSyntheticOutline0.m("Setting keyguard status bar visibility to: ", ", isOnAod: ", "oldShadeState: ", bool13, bool23);
                ViewPager$$ExternalSyntheticOutline0.m(sbM2, int12, ", newShadeState: ", int22, ",animatingUnlockedShadeToKeyguardBypass: ");
                sbM2.append(bool33);
                return sbM2.toString();
            case 4:
                return logMessage.getStr1() + "; mPanelClosedOnDown=" + logMessage.getBool1() + "; mExpandedFraction=" + logMessage.getDouble1();
            case 5:
                boolean bool14 = logMessage.getBool1();
                boolean bool24 = logMessage.getBool2();
                boolean bool34 = logMessage.getBool3();
                StringBuilder sbM3 = BiometricUnlockLogger$$ExternalSyntheticOutline0.m("NPVC not intercepting touch, instantExpanding: ", ", !notificationsDragEnabled: ", ", touchDisabled: ", bool14, bool24);
                sbM3.append(bool34);
                return sbM3.toString();
            case 6:
                return "onQsIntercept: move action, QS tracking enabled. h = " + logMessage.getDouble1();
            case 7:
                boolean bool15 = logMessage.getBool1();
                boolean bool25 = logMessage.getBool2();
                boolean bool35 = logMessage.getBool3();
                StringBuilder sbM4 = BiometricUnlockLogger$$ExternalSyntheticOutline0.m("QS expansion not enabled expansionEnabledPolicy: ", ", expansionEnabledAmbient: ", ",remoteInputActive: ", bool15, bool25);
                sbM4.append(bool35);
                return sbM4.toString();
            case 8:
                return "hasVibratedOnOpen=" + logMessage.getBool1() + ", expansionFraction=" + logMessage.getDouble1();
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return logMessage.getStr1() + "; force=" + logMessage.getBool1() + "; expand=" + logMessage.getBool2();
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return "Split shade state changed: split shade ".concat(logMessage.getBool1() ? "enabled" : "disabled");
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                long long12 = logMessage.getLong1();
                long long2 = logMessage.getLong2();
                int int13 = logMessage.getInt1();
                double double12 = logMessage.getDouble1();
                boolean bool16 = logMessage.getBool1();
                boolean bool26 = logMessage.getBool2();
                StringBuilder sb = new StringBuilder("NPVC flingExpands called with vel: ");
                sb.append(long12);
                sb.append(", vectorVel: ");
                sb.append(long2);
                sb.append(", interactionType: ");
                sb.append(int13);
                sb.append(", minVelocityPxPerSecond: ");
                sb.append(double12);
                sb.append(" expansionOverHalf: ");
                return BiometricUnlockLogger$$ExternalSyntheticOutline0.m(sb, bool16, ", allowExpandForSmallExpansion: ", bool26);
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return "NSWVC: touch not dispatched: isTrackingBarGesture: " + logMessage.getBool1() + ", isExpandAnimationRunning: " + logMessage.getBool2();
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                boolean bool17 = logMessage.getBool1();
                boolean bool27 = logMessage.getBool2();
                boolean bool36 = logMessage.getBool3();
                StringBuilder sbM5 = BiometricUnlockLogger$$ExternalSyntheticOutline0.m("PulsingGestureListener#onSingleTapUp all of this must true for single tap to be detected: isDozing: ", ", singleTapEnabled: ", ", isNotDocked: ", bool17, bool27);
                sbM5.append(bool36);
                return sbM5.toString();
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return "PulsingGestureListener#onSingleTapUp all of this must true for single tap to be detected: proximityIsNotNear: " + logMessage.getBool1() + ", isNotFalseTap: " + logMessage.getBool2();
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                return logMessage.getStr1() + " qsExpanded=" + logMessage.getBool1() + ",qsMinExpansionHeight=" + logMessage.getInt1() + ",qsMaxExpansionHeight=" + logMessage.getInt2() + ",stackScrollerOverscrolling=" + logMessage.getBool2() + ",qsAnimatorExpand=" + logMessage.getBool3() + ",animatingQs=" + logMessage.getLong1();
            case 16:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("qsExpandImmediate=", logMessage.getBool1());
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("New panel State: ", logMessage.getStr1());
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                return logMessage.getStr1() + ": eventTime=" + logMessage.getLong1() + ",downTime=" + logMessage.getLong2() + ",action=" + logMessage.getInt1() + ",class=" + logMessage.getInt2();
            default:
                String str13 = logMessage.getStr1();
                long long13 = logMessage.getLong1();
                long long22 = logMessage.getLong2();
                double double13 = logMessage.getDouble1();
                int int14 = logMessage.getInt1();
                int int23 = logMessage.getInt2();
                return str13 + "\neventTime=" + long13 + ",downTime=" + long22 + ",y=" + double13 + ",action=" + int14 + ",statusBarState=" + (int23 != 0 ? int23 != 1 ? int23 != 2 ? SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt2(), "UNKNOWN:") : "SHADE_LOCKED" : "KEYGUARD" : "SHADE");
        }
    }
}
