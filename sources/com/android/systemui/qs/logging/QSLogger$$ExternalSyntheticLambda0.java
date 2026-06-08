package com.android.systemui.qs.logging;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.TransitionKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.concurrent.futures.AbstractResolvableFuture$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import androidx.room.TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ QSLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return TransitionKt$$ExternalSyntheticOutline0.m(ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(logMessage.getInt1(), "[", logMessage.getStr1(), "][", "] Tile secondary clicked. StatusBarState="), logMessage.getStr2(), ". TileState=", logMessage.getStr3());
            case 1:
                return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Adding ", logMessage.getStr1(), " to page number ");
            case 2:
                return "Tiles listening=" + logMessage.getBool1() + " in " + logMessage.getStr1() + ". " + logMessage.getStr2();
            case 3:
                String str1 = logMessage.getStr1();
                int int1 = logMessage.getInt1();
                boolean bool1 = logMessage.getBool1();
                int int2 = logMessage.getInt2();
                StringBuilder sbM791m = ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(int1, "[", str1, "] state=", ", disabledByPolicy=");
                sbM791m.append(bool1);
                sbM791m.append(", color=");
                sbM791m.append(int2);
                sbM791m.append(".");
                return sbM791m.toString();
            case 4:
                return ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "[", logMessage.getStr1(), "][", "] Tile handling secondary click.");
            case 5:
                return ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "[", logMessage.getStr1(), "][", "] Tile handling long click.");
            case 6:
                return ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "[", logMessage.getStr1(), "][", "] Tile handling click.");
            case 7:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("[", logMessage.getStr1(), "] Tile listening=", logMessage.getBool1());
            case 8:
                return TraceContextElement$$ExternalSyntheticOutline0.m("[", logMessage.getStr1(), "] Tile destroyed. Reason: ", logMessage.getStr2());
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                String str12 = logMessage.getStr1();
                int int22 = logMessage.getInt2();
                String str = "undefined";
                String str2 = int22 != 1 ? int22 != 2 ? "undefined" : "land" : "port";
                int int12 = logMessage.getInt1();
                String str3 = int12 != 1 ? int12 != 2 ? "undefined" : "land" : "port";
                int long1 = (int) logMessage.getLong1();
                String str4 = long1 != 16 ? long1 != 32 ? "undefined" : "long" : "notlong";
                int long2 = (int) logMessage.getLong2();
                if (long2 == 16) {
                    str = "notlong";
                } else if (long2 == 32) {
                    str = "long";
                }
                boolean bool2 = logMessage.getBool2();
                boolean bool12 = logMessage.getBool1();
                StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("config change: ", str12, " orientation=", str2, " (was ");
                TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sbM, str3, "), screen layout=", str4, " (was ");
                sbM.append(str);
                sbM.append("), splitShade=");
                sbM.append(bool2);
                sbM.append(" (was ");
                return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, bool12, ")");
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return logMessage.getStr1() + " expanded=" + logMessage.getBool1();
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return TransitionKt$$ExternalSyntheticOutline0.m(ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(logMessage.getInt1(), "[", logMessage.getStr1(), "][", "] Tile clicked. StatusBarState="), logMessage.getStr2(), ". TileState=", logMessage.getStr3());
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return MutableVectorKt$$ExternalSyntheticOutline0.m(logMessage.getInt1(), logMessage.getInt2(), "Distributing tiles: [tilesPerPageCount=", "] [totalTilesCount=", "]");
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return BiometricUnlockLogger$$ExternalSyntheticOutline0.m(CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("change tile layout: ", logMessage.getStr1(), " horizontal=", logMessage.getBool1(), " (was "), logMessage.getBool2(), "), force? ", logMessage.getBool3());
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "onViewAttached: ", logMessage.getStr1(), " orientation ");
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "onViewDetached: ", logMessage.getStr1(), " orientation ");
            case 16:
                return AbstractResolvableFuture$$ExternalSyntheticOutline0.m(logMessage.getStr1(), " visibility: ", logMessage.getStr2());
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                String str13 = logMessage.getStr1();
                String str22 = logMessage.getStr2();
                int int13 = logMessage.getInt1();
                String str32 = logMessage.getStr3();
                StringBuilder sbM2 = TrackGroup$$ExternalSyntheticOutline0.m("[", str13, "] Tile updated. Label=", str22, ". State=");
                sbM2.append(int13);
                sbM2.append(". Icon=");
                sbM2.append(str32);
                sbM2.append(".");
                return sbM2.toString();
            default:
                return TransitionKt$$ExternalSyntheticOutline0.m(ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(logMessage.getInt1(), "[", logMessage.getStr1(), "][", "] Tile long clicked. StatusBarState="), logMessage.getStr2(), ". TileState=", logMessage.getStr3());
        }
    }
}
