package com.android.systemui.qs.tiles.base.shared.logging;

import androidx.compose.animation.core.TransitionKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.StatusBarState;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSTileLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return "tile data initial update";
            case 1:
                return "tile data force update";
            case 2:
                String str1 = logMessage.getStr1();
                String string = StatusBarState.toString(logMessage.getInt1());
                return BiometricUnlockLogger$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("tile ", str1, ": statusBarState=", string, ", hasState="), logMessage.getBool1(), ", hasData=", logMessage.getBool2());
            case 3:
                String str12 = logMessage.getStr1();
                String string2 = StatusBarState.toString(logMessage.getInt1());
                return TransitionKt$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("tile ", str12, " pipeline: statusBarState=", string2, ", state="), logMessage.getStr2(), ", data=", logMessage.getStr3());
            case 4:
                return TraceContextElement$$ExternalSyntheticOutline0.m("tile state update: state=", logMessage.getStr1(), ", data=", logMessage.getStr2());
            case 5:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("tile ", logMessage.getStr1(), ": rejected by falsing");
            case 6:
                String str13 = logMessage.getStr1();
                str13.getClass();
                return str13;
            default:
                String str14 = logMessage.getStr1();
                str14.getClass();
                return str14;
        }
    }
}
