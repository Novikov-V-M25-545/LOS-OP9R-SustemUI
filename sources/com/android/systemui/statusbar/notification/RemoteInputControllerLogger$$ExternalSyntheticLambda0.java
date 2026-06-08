package com.android.systemui.statusbar.notification;

import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RemoteInputControllerLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ RemoteInputControllerLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str2 = logMessage.getStr2();
                String str1 = logMessage.getStr1();
                String str3 = logMessage.getStr3();
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                boolean bool3 = logMessage.getBool3();
                boolean bool4 = logMessage.getBool4();
                StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("removeRemoteInput reason: ", str2, " entry: ", str1, ", style: ");
                sbM.append(str3);
                sbM.append(", remoteEditImeVisible: ");
                sbM.append(bool1);
                sbM.append(", remoteEditImeAnimatingAway: ");
                BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", isRemoteInputActiveForEntry: ", ", isRemoteInputActive: ", sbM, bool2, bool3);
                sbM.append(bool4);
                return sbM.toString();
            case 1:
                String str22 = logMessage.getStr2();
                String str12 = logMessage.getStr1();
                return MediaType$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("removeRemoteInput[apply is skipped] reason: ", str22, "for entry: ", str12, ", style: "), logMessage.getStr3(), " ");
            default:
                String str23 = logMessage.getStr2();
                String str13 = logMessage.getStr1();
                String str32 = logMessage.getStr3();
                boolean bool12 = logMessage.getBool1();
                boolean bool22 = logMessage.getBool2();
                StringBuilder sbM2 = TrackGroup$$ExternalSyntheticOutline0.m("addRemoteInput reason:", str23, " entry: ", str13, ", style:");
                sbM2.append(str32);
                sbM2.append(", isAlreadyActive: ");
                sbM2.append(bool12);
                sbM2.append(", isFound:");
                sbM2.append(bool22);
                return sbM2.toString();
        }
    }
}
