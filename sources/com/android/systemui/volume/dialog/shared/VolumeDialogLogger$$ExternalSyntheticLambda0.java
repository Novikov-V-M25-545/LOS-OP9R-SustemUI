package com.android.systemui.volume.dialog.shared;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricMessageDeferralLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.shared.model.RingerMode;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.volume.Events;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumeDialogLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                LogMessage logMessage = (LogMessage) obj;
                return BiometricMessageDeferralLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Showing streams: primary=", " floating=", logMessage.getStr1());
            case 1:
                return String.valueOf(((Integer) obj).intValue());
            case 2:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Ringer drawer available with modes: ", ((LogMessage) obj).getStr1());
            case 3:
                return String.valueOf(((RingerMode) obj).value);
            case 4:
                return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(((LogMessage) obj).getInt1(), "Current ringer mode: ", ", ringer mode is unsupported in ringer drawer options");
            case 5:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Show: ", Events.SHOW_REASONS[((LogMessage) obj).getInt1()]);
            case 6:
                return "Ringer drawer unavailable";
            case 7:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Dismiss: ", Events.DISMISS_REASONS[((LogMessage) obj).getInt1()]);
            case 8:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(((LogMessage) obj).getInt1(), "Ringer mode changed to: ");
            default:
                LogMessage logMessage2 = (LogMessage) obj;
                return TextFieldBuffer$$ExternalSyntheticOutline0.m("Volume adjusted: volume=", logMessage2.getInt1(), logMessage2.getInt2(), " stream=");
        }
    }
}
