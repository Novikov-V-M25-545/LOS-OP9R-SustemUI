package com.android.systemui.statusbar.chips.mediaprojection.domain.interactor;

import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaProjectionChipInteractor$projection$1$2 implements Function1 {
    public static final MediaProjectionChipInteractor$projection$1$2 INSTANCE = new MediaProjectionChipInteractor$projection$1$2(0);
    public static final MediaProjectionChipInteractor$projection$1$2 INSTANCE$1 = new MediaProjectionChipInteractor$projection$1$2(1);
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MediaProjectionChipInteractor$projection$1$2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return "State: NotProjecting";
            default:
                LogMessage logMessage = (LogMessage) obj;
                String str = logMessage.getBool1() ? "CastToOtherDevice" : "ShareToApp";
                String str2 = logMessage.getBool2() ? "Screen" : "Audio";
                String str1 = logMessage.getStr1();
                String str22 = logMessage.getStr2();
                StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("State: Projecting(receiver=", str, " contentType=", str2, " hostPackage=");
                sbM.append(str1);
                sbM.append(" hostDevice=");
                sbM.append(str22);
                sbM.append(")");
                return sbM.toString();
        }
    }
}
