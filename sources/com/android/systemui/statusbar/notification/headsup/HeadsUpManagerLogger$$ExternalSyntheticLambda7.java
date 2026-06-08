package com.android.systemui.statusbar.notification.headsup;

import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HeadsUpManagerLogger$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;

    public /* synthetic */ HeadsUpManagerLogger$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        boolean z = this.f$0;
        LogMessage logMessage = (LogMessage) obj;
        switch (i) {
            case 0:
                StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("request: ", logMessage.getStr2(), " => remove entry ", logMessage.getStr1(), " isWaiting: ");
                sbM.append(z);
                return sbM.toString();
            default:
                return logMessage.getStr2() + " => remove entry " + logMessage.getStr1() + " isWaiting: " + z;
        }
    }
}
