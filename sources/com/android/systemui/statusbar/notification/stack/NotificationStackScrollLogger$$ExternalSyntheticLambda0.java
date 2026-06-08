package com.android.systemui.statusbar.notification.stack;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationStackScrollLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ NotificationStackScrollLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("addTransientRowToNssl from onViewRemovedInternal: childKey: ", logMessage.getStr1());
            case 1:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "setMaxDisplayedNotifications: ");
            case 2:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("addSwipedOutView from NSSL: childKey = ", logMessage.getStr1(), " -- clearAllInProgress:", logMessage.getBool1());
            case 3:
                String str2 = logMessage.getStr2();
                String str1 = logMessage.getStr1();
                boolean bool1 = logMessage.getBool1();
                StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("onSwipeEnd from ", str2, ": childKey = ", str1, " -- clearAllInProgress:");
                sbM.append(bool1);
                return sbM.toString();
            case 4:
                int int1 = logMessage.getInt1();
                boolean bool12 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                String str12 = logMessage.getStr1();
                StringBuilder sbM2 = KeyguardLogger$$ExternalSyntheticOutline0.m("handleEmptySpaceClick: statusBarState: ", int1, " isTouchAClick: ", bool12, " isTouchBelowNotification: ");
                sbM2.append(bool2);
                sbM2.append(" motionEvent: ");
                sbM2.append(str12);
                return sbM2.toString();
            case 5:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("removeSwipedOutView from NSSL: childKey = ", logMessage.getStr1(), " -- clearAllInProgress:", logMessage.getBool1());
            case 6:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("onChildDismissed from NSSL: childKey = ", logMessage.getStr1(), " -- clearAllInProgress:", logMessage.getBool1());
            case 7:
                String str22 = logMessage.getStr2();
                String str13 = logMessage.getStr1();
                boolean bool13 = logMessage.getBool1();
                StringBuilder sbM3 = TrackGroup$$ExternalSyntheticOutline0.m("onSwipeBegin from ", str22, ": childKey = ", str13, " -- clearAllInProgress:");
                sbM3.append(bool13);
                return sbM3.toString();
            case 8:
                String str14 = logMessage.getStr1();
                boolean bool14 = logMessage.getBool1();
                boolean bool22 = logMessage.getBool2();
                StringBuilder sbM4 = CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("onChildNotDismissed (ERROR) childKey = ", str14, " -- animationCancelled:", bool14, " -- viewWasRemoved:");
                sbM4.append(bool22);
                return sbM4.toString();
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                boolean bool15 = logMessage.getBool1();
                boolean bool23 = logMessage.getBool2();
                return BiometricUnlockLogger$$ExternalSyntheticOutline0.m(BiometricUnlockLogger$$ExternalSyntheticOutline0.m("updateSensitivenessWithAnimation from NSSL: shouldAnimate=", " isSensitive(hideSensitive)=", " isSensitiveContentProtectionActive=", bool15, bool23), logMessage.getBool3(), " isAnyProfilePublic=", logMessage.getBool4());
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                String str15 = logMessage.getStr1();
                boolean bool16 = logMessage.getBool1();
                boolean bool24 = logMessage.getBool2();
                StringBuilder sbM5 = CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("HUN animation skipped for unexpected hun state: key: ", str15, " expected: ", bool16, " actual: ");
                sbM5.append(bool24);
                return sbM5.toString();
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("removeTransientRow from NSSL: childKey: ", logMessage.getStr1());
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return TraceContextElement$$ExternalSyntheticOutline0.m("heads up animation skipped: key: ", logMessage.getStr1(), " reason: ", logMessage.getStr2());
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return TraceContextElement$$ExternalSyntheticOutline0.m("heads up animation added: ", logMessage.getStr1(), " with type ", logMessage.getStr2());
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return TraceContextElement$$ExternalSyntheticOutline0.m("addTransientChildToContainer from onViewRemovedInternal: childKey: ", logMessage.getStr1(), " -- containerKey: ", logMessage.getStr2());
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "addTransientRow to NSSL: childKey: ", logMessage.getStr1(), " -- index: ");
            case 16:
                return TraceContextElement$$ExternalSyntheticOutline0.m("addTransientRowTo unhandled ViewGroup from onViewRemovedInternal: childKey: ", logMessage.getStr1(), " -- ViewGroup: ", logMessage.getStr2());
            default:
                return TraceContextElement$$ExternalSyntheticOutline0.m("transientNotificationRowTraversalCleaned: key: ", logMessage.getStr1(), " reason: ", logMessage.getStr2());
        }
    }
}
