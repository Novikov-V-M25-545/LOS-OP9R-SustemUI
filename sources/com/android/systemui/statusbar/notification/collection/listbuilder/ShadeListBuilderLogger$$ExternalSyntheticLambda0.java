package com.android.systemui.statusbar.notification.collection.listbuilder;

import androidx.compose.animation.core.TransitionKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import androidx.room.TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShadeListBuilderLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Request received from NotifCollection for ", logMessage.getStr1());
            case 1:
                return "(Build " + logMessage.getLong1() + ")     Group pruning suppressed; keeping parent '" + logMessage.getStr1() + "'";
            case 2:
                long long1 = logMessage.getLong1();
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                StringBuilder sb = new StringBuilder("(Build ");
                sb.append(long1);
                sb.append(")     Change of parent to '");
                sb.append(str1);
                return TransitionKt$$ExternalSyntheticOutline0.m(sb, "' no longer suppressed; replaced parent '", str2, "'");
            case 3:
                return "(Build " + logMessage.getLong1() + ") Build complete (" + logMessage.getInt1() + " top-level entries, " + logMessage.getInt2() + " children, " + logMessage.getLong2() + " bundled, " + ((int) logMessage.getDouble1()) + " bundled children) enforcedVisualStability=" + logMessage.getBool1();
            case 4:
                String str = (logMessage.getStr2() != null || logMessage.getStr3() == null) ? (logMessage.getStr2() == null || logMessage.getStr3() != null) ? (logMessage.getStr2() == null && logMessage.getStr3() == null) ? "MODIFIED (DETACHED)" : "MODIFIED (ATTACHED)" : "DETACHED" : "ATTACHED";
                long long12 = logMessage.getLong1();
                String str12 = logMessage.getStr1();
                StringBuilder sb2 = new StringBuilder("(Build ");
                sb2.append(long12);
                sb2.append(") ");
                sb2.append(str);
                return TransitionKt$$ExternalSyntheticOutline0.m(sb2, " {", str12, "}");
            case 5:
                if (logMessage.getStr1() == null) {
                    return "(Build " + logMessage.getLong1() + ")     Section assigned: " + logMessage.getStr2();
                }
                long long13 = logMessage.getLong1();
                String str13 = logMessage.getStr1();
                String str22 = logMessage.getStr2();
                StringBuilder sb3 = new StringBuilder("(Build ");
                sb3.append(long13);
                sb3.append(")     Section changed: ");
                sb3.append(str13);
                return MediaType$$ExternalSyntheticOutline0.m(sb3, " -> ", str22);
            case 6:
                long long14 = logMessage.getLong1();
                String str14 = logMessage.getStr1();
                String str23 = logMessage.getStr2();
                StringBuilder sb4 = new StringBuilder("(Build ");
                sb4.append(long14);
                sb4.append(")     Promoter changed: ");
                sb4.append(str14);
                return MediaType$$ExternalSyntheticOutline0.m(sb4, " -> ", str23);
            case 7:
                long long15 = logMessage.getLong1();
                String str15 = logMessage.getStr1();
                String str24 = logMessage.getStr2();
                String str3 = logMessage.getStr3();
                StringBuilder sb5 = new StringBuilder("(Build ");
                sb5.append(long15);
                sb5.append(") Duplicate summary for group \"");
                sb5.append(str15);
                TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sb5, "\": \"", str24, "\" vs. \"", str3);
                sb5.append("\"");
                return sb5.toString();
            case 8:
                return TransitionKt$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("Invalidated while ", PipelineState.getStateName(logMessage.getInt1()), " by ", logMessage.getStr1(), " \""), logMessage.getStr2(), "\" because ", logMessage.getStr3());
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                long long16 = logMessage.getLong1();
                String str16 = logMessage.getStr1();
                String str25 = logMessage.getStr2();
                StringBuilder sb6 = new StringBuilder("(Build ");
                sb6.append(long16);
                sb6.append(")     Suppressing section change to ");
                sb6.append(str16);
                return TransitionKt$$ExternalSyntheticOutline0.m(sb6, " (staying at ", str25, ")");
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                long long17 = logMessage.getLong1();
                String str17 = logMessage.getStr1();
                String str26 = logMessage.getStr2();
                StringBuilder sb7 = new StringBuilder("(Build ");
                sb7.append(long17);
                sb7.append(")     Filter changed: ");
                sb7.append(str17);
                return MediaType$$ExternalSyntheticOutline0.m(sb7, " -> ", str26);
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return "(Build " + logMessage.getLong1() + ") Duplicate top-level key: " + logMessage.getStr1();
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return "(empty list)";
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                long long18 = logMessage.getLong1();
                String str18 = logMessage.getStr1();
                String str27 = logMessage.getStr2();
                StringBuilder sb8 = new StringBuilder("(Build ");
                sb8.append(long18);
                sb8.append(")     Change of parent to '");
                sb8.append(str18);
                return TransitionKt$$ExternalSyntheticOutline0.m(sb8, "' suppressed; keeping parent '", str27, "'");
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return "Suppressing pipeline run during animation.";
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                if (logMessage.getStr1() == null && logMessage.getStr2() != null) {
                    return "(Build " + logMessage.getLong1() + ")     Parent is {" + logMessage.getStr2() + "}";
                }
                if (logMessage.getStr1() == null || logMessage.getStr2() != null) {
                    long long19 = logMessage.getLong1();
                    String str19 = logMessage.getStr1();
                    String str28 = logMessage.getStr2();
                    StringBuilder sb9 = new StringBuilder("(Build ");
                    sb9.append(long19);
                    sb9.append(")     Reparent: {");
                    sb9.append(str19);
                    return TransitionKt$$ExternalSyntheticOutline0.m(sb9, "} -> {", str28, "}");
                }
                return "(Build " + logMessage.getLong1() + ")     Parent was {" + logMessage.getStr1() + "}";
            default:
                long long110 = logMessage.getLong1();
                String str110 = logMessage.getStr1();
                String str29 = logMessage.getStr2();
                StringBuilder sb10 = new StringBuilder("(Build ");
                sb10.append(long110);
                sb10.append(")     Pruned reason changed: ");
                sb10.append(str110);
                return MediaType$$ExternalSyntheticOutline0.m(sb10, " -> ", str29);
        }
    }
}
