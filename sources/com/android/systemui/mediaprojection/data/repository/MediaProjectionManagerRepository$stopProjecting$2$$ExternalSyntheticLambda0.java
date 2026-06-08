package com.android.systemui.mediaprojection.data.repository;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return "Requesting MediaProjectionManager#stopActiveProjection";
            case 1:
                int i = MediaProjectionManagerRepository$callbackEventsFlow$1$callback$1.$r8$clinit;
                return "Callback#onStop";
            case 2:
                int i2 = MediaProjectionManagerRepository$callbackEventsFlow$1$callback$1.$r8$clinit;
                return "Callback#onStart";
            case 3:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Callback#onMediaProjectionEvent : ", logMessage.getStr1());
            default:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Callback#onSessionSet: ", logMessage.getStr1());
        }
    }
}
