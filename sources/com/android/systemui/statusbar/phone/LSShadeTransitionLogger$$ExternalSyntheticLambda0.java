package com.android.systemui.statusbar.phone;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LSShadeTransitionLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ LSShadeTransitionLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return "Pulse Expansion has started";
            case 1:
                return "The shade was disabled when trying to go to the locked shade";
            case 2:
                return "Pulse height stuck and reset after shade was fully collapsed";
            case 3:
                return "Drag down amount stuck and reset after shade was fully collapsed";
            case 4:
                return "The drag down was aborted and reset to 0f.";
            case 5:
                return "The drag down amount has been reset to 0f.";
            case 6:
                return "Drag down amount animating to " + logMessage.getDouble1();
            case 7:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("The drag down has started on ", logMessage.getStr1());
            case 8:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Drag down succeeded on ", logMessage.getStr1());
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Dragged down in locked down shade on ", logMessage.getStr1());
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Tried to drag down but can't drag down on ", logMessage.getStr1());
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return "Pulse Expansion is requested to cancel";
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return "Going to the Locked Shade has been aborted";
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return "Pulse Expansion is requested to finish";
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return "Default animation started to full shade with delay " + logMessage.getLong1();
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                return "Pulse animation cancelled";
            case 16:
                return "drag down animation cancelled";
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                return "Notified that the keyguard is being hidden";
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                return "Showing bouncer when trying to go to the locked shade";
            default:
                return "Trying to go to locked shade ".concat(logMessage.getBool1() ? "from keyguard" : "not from keyguard");
        }
    }
}
