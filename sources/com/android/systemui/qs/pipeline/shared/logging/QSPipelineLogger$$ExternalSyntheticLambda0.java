package com.android.systemui.qs.pipeline.shared.logging;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.keyguard.logging.BiometricMessageDeferralLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.qs.pipeline.domain.upgrade.RemoveAlreadyRemovedTiles;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSPipelineLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ QSPipelineLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                LogMessage logMessage = (LogMessage) obj;
                return BiometricMessageDeferralLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Tiles kept for not installed packages for user ", ": ", logMessage.getStr1());
            case 1:
                LogMessage logMessage2 = (LogMessage) obj;
                return BiometricMessageDeferralLogger$$ExternalSyntheticOutline0.m(logMessage2.getInt1(), "User changed to ", " for tile ", logMessage2.getStr1());
            case 2:
                LogMessage logMessage3 = (LogMessage) obj;
                String str1 = logMessage3.getStr1();
                int int1 = logMessage3.getInt1();
                int int2 = logMessage3.getInt2();
                StringBuilder sbM791m = ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(int1, "Tile ", str1, " auto added for user ", " at position ");
                sbM791m.append(int2);
                return sbM791m.toString();
            case 3:
                LogMessage logMessage4 = (LogMessage) obj;
                return TraceContextElement$$ExternalSyntheticOutline0.m("Restore ", logMessage4.getStr2(), " processed by ", logMessage4.getStr1());
            case 4:
                LogMessage logMessage5 = (LogMessage) obj;
                return BiometricMessageDeferralLogger$$ExternalSyntheticOutline0.m(logMessage5.getInt1(), "Auto-add tiles reconciled for user ", ": ", logMessage5.getStr1());
            case 5:
                LogMessage logMessage6 = (LogMessage) obj;
                return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(logMessage6.getInt1(), "Tile ", logMessage6.getStr1(), " unmarked as auto-added for user ");
            case 6:
                LogMessage logMessage7 = (LogMessage) obj;
                return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(logMessage7.getInt1(), "Tile ", logMessage7.getStr1(), " auto removed for user ");
            case 7:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(((LogMessage) obj).getInt1(), "Restored from single intent after user setup complete for user ");
            case 8:
                LogMessage logMessage8 = (LogMessage) obj;
                int int12 = logMessage8.getInt1();
                String str12 = logMessage8.getStr1();
                String str2 = logMessage8.getStr2();
                StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m(int12, "Restored settings data for user ", "\n\tRestored tiles: ", str12, "\n\tRestored auto added tiles: ");
                sbM.append(str2);
                return sbM.toString();
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Injected upgrades: ", ((LogMessage) obj).getStr1());
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return ((RemoveAlreadyRemovedTiles) obj).getClass().getName().concat("(version=2)");
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return "Using retail tiles";
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                LogMessage logMessage9 = (LogMessage) obj;
                return BiometricMessageDeferralLogger$$ExternalSyntheticOutline0.m(logMessage9.getInt1(), "Auto add tiles parsed for user ", ": ", logMessage9.getStr1());
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                LogMessage logMessage10 = (LogMessage) obj;
                return TextFieldBuffer$$ExternalSyntheticOutline0.m("Starting upgrade ", logMessage10.getInt2(), logMessage10.getInt1(), " for user ");
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                LogMessage logMessage11 = (LogMessage) obj;
                return TextFieldBuffer$$ExternalSyntheticOutline0.m("Finished upgrade ", logMessage11.getInt2(), logMessage11.getInt1(), " for user ");
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                LogMessage logMessage12 = (LogMessage) obj;
                return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(logMessage12.getInt1(), "Error performing upgrade ", logMessage12.getStr1(), " for user ");
            case 16:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Tile ", ((LogMessage) obj).getStr1(), " created");
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                LogMessage logMessage13 = (LogMessage) obj;
                return "Parsed tiles (default=" + logMessage13.getBool1() + ", user=" + logMessage13.getInt1() + "): " + logMessage13.getStr1();
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                LogMessage logMessage14 = (LogMessage) obj;
                return TraceContextElement$$ExternalSyntheticOutline0.m("Tile ", logMessage14.getStr1(), " destroyed. Reason: ", logMessage14.getStr2());
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                LogMessage logMessage15 = (LogMessage) obj;
                String str13 = logMessage15.getStr1();
                int int13 = logMessage15.getInt1();
                String str22 = logMessage15.getStr2();
                StringBuilder sbM791m2 = ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(int13, "Processing ", str13, " for user ", "\nNew list: ");
                sbM791m2.append(str22);
                return sbM791m2.toString();
            case 20:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Tile ", ((LogMessage) obj).getStr1(), " ignored as it was already destroyed.");
            case 21:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Tile ", ((LogMessage) obj).getStr1(), " not found in factory");
            case 22:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(((LogMessage) obj).getInt1(), "UserTileSpecRepository created for user ");
            default:
                LogMessage logMessage16 = (LogMessage) obj;
                int int14 = logMessage16.getInt1();
                String str14 = logMessage16.getStr1();
                String str23 = logMessage16.getStr2();
                StringBuilder sbM2 = BiometricUnlockLogger$$ExternalSyntheticOutline0.m(int14, "Tiles restored and reconciled for user: ", "\nWas: ", str14, "\nSet to: ");
                sbM2.append(str23);
                return sbM2.toString();
        }
    }
}
