package com.android.systemui.statusbar.notification.row;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationRowLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ NotificationRowLogger$$ExternalSyntheticLambda0(int i) {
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
                StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("addTransientRow to row: childKey: ", str1, " -- containerKey: ", str2, " -- index: ");
                sbM.append(int1);
                return sbM.toString();
            case 1:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("startAppearAnimation childKey: ", logMessage.getStr1(), " isAppear:", logMessage.getBool1());
            case 2:
                return MotionLayout$$ExternalSyntheticOutline0.m("Failed to set magnetic row translation for ", logMessage.getStr1(), " on state ", logMessage.getStr2(), ".");
            case 3:
                return MotionLayout$$ExternalSyntheticOutline0.m("Magnetic state changed from ", logMessage.getStr1(), " to ", logMessage.getStr2(), " on a null swiped listener, or the logging key of the listener is null");
            case 4:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Skipped an appear animation childKey: ", logMessage.getStr1(), " isAppear:", logMessage.getBool1());
            case 5:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("onAppearAnimationStarted childKey: ", logMessage.getStr1(), " isAppear:", logMessage.getBool1());
            case 6:
                String str12 = logMessage.getStr1();
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                StringBuilder sbM2 = CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("onAppearAnimationFinished childKey: ", str12, " isAppear:", bool1, " cancelled:");
                sbM2.append(bool2);
                return sbM2.toString();
            case 7:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("cancelAppearDrawing childKey: ", logMessage.getStr1(), " wasDrawing:", logMessage.getBool1());
            case 8:
                return MotionLayout$$ExternalSyntheticOutline0.m("Skipping to attach ", logMessage.getStr1(), " to ", logMessage.getStr2(), ", because it still flagged to keep in parent");
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return TraceContextElement$$ExternalSyntheticOutline0.m("RemoveTransientRow from ChildrenContainer: childKey: ", logMessage.getStr1(), " -- containerKey: ", logMessage.getStr2());
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("resetAllContentAlphas: ", logMessage.getStr1());
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("RemoveTransientRow from Nssl: childKey: ", logMessage.getStr1());
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return TraceContextElement$$ExternalSyntheticOutline0.m("RemoveTransientRow from other ViewGroup: childKey: ", logMessage.getStr1(), " -- ViewGroup: ", logMessage.getStr2());
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return TraceContextElement$$ExternalSyntheticOutline0.m("removeTransientRow from row: childKey: ", logMessage.getStr1(), " -- containerKey: ", logMessage.getStr2());
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Skip resetAllContentAlphas: ", logMessage.getStr1());
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                return TraceContextElement$$ExternalSyntheticOutline0.m("Detach child ", logMessage.getStr1(), " kept in parent ", logMessage.getStr2());
            case 16:
                String str22 = logMessage.getStr2();
                String str3 = logMessage.getStr3();
                String str13 = logMessage.getStr1();
                StringBuilder sbM3 = TrackGroup$$ExternalSyntheticOutline0.m("Magnetic state changed from ", str22, " to ", str3, " for notification: ");
                sbM3.append(str13);
                return sbM3.toString();
            default:
                return MotionLayout$$ExternalSyntheticOutline0.m("Failed to set magnetic and roundable targets for ", logMessage.getStr1(), " on state ", logMessage.getStr2(), ".");
        }
    }
}
