package com.android.systemui.shared.clocks;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ClockRegistry$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Rendering clock ", logMessage.getStr1());
            case 1:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Clock ", logMessage.getStr1(), " not loaded; using default");
            case 2:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Clock ", logMessage.getStr1(), " not found; using default");
            case 3:
                return MotionLayout$$ExternalSyntheticOutline0.m("Disconnected ", logMessage.getStr1(), " @", logMessage.getStr2(), logMessage.getBool1() ? " (Current Clock)" : "");
            case 4:
                return MotionLayout$$ExternalSyntheticOutline0.m("Unloaded ", logMessage.getStr1(), " @", logMessage.getStr2(), logMessage.getBool1() ? " (Current Clock)" : "");
            case 5:
                return MotionLayout$$ExternalSyntheticOutline0.m("Connected ", logMessage.getStr1(), " @", logMessage.getStr2(), logMessage.getBool1() ? " (Current Clock)" : "");
            case 6:
                return MotionLayout$$ExternalSyntheticOutline0.m("Loaded ", logMessage.getStr1(), " @", logMessage.getStr2(), logMessage.getBool1() ? " (Current Clock)" : "");
            case 7:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Failed to create preview clock: '", logMessage.getStr1(), "'; using default");
            case 8:
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                String str3 = logMessage.getStr3();
                String str22 = logMessage.getStr2();
                StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("Clock Id conflict on unload: ", str1, " is double registered by ", str2, " and ");
                sbM.append(str3);
                sbM.append(". Using ");
                sbM.append(str22);
                sbM.append(" since it was attached first.");
                return sbM.toString();
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                String str12 = logMessage.getStr1();
                String str23 = logMessage.getStr2();
                String str32 = logMessage.getStr3();
                String str24 = logMessage.getStr2();
                StringBuilder sbM2 = TrackGroup$$ExternalSyntheticOutline0.m("Clock Id conflict on load: ", str12, " is double registered by ", str23, " and ");
                sbM2.append(str32);
                sbM2.append(". Using ");
                sbM2.append(str24);
                sbM2.append(" since it was attached first.");
                return sbM2.toString();
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Loading unrecognized clock package: ", logMessage.getStr1());
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Skipping initial load of known clock package: ", logMessage.getStr1());
            default:
                String str13 = logMessage.getStr1();
                String str25 = logMessage.getStr2();
                String str33 = logMessage.getStr3();
                String str26 = logMessage.getStr2();
                StringBuilder sbM3 = TrackGroup$$ExternalSyntheticOutline0.m("Clock Id conflict on attach: ", str13, " is double registered by ", str25, " and ");
                sbM3.append(str33);
                sbM3.append(". Using ");
                sbM3.append(str26);
                sbM3.append(" since it was attached first.");
                return sbM3.toString();
        }
    }
}
