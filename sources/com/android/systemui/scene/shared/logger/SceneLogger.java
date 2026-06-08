package com.android.systemui.scene.shared.logger;

import androidx.concurrent.futures.AbstractResolvableFuture$$ExternalSyntheticOutline0;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SceneLogger {
    public LogBuffer logBuffer;

    public static void logOverlayChangeRequested$default(SceneLogger sceneLogger, OverlayKey overlayKey, OverlayKey overlayKey2, String str, int i) {
        if ((i & 1) != 0) {
            overlayKey = null;
        }
        if ((i & 2) != 0) {
            overlayKey2 = null;
        }
        LogBuffer logBuffer = sceneLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("SceneFramework", LogLevel.INFO, new SceneLogger$$ExternalSyntheticLambda1(2), null);
        ((LogMessageImpl) logMessageObtain).str1 = overlayKey != null ? overlayKey.toString() : null;
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str2 = overlayKey2 != null ? overlayKey2.toString() : null;
        logMessageImpl.str3 = str;
        logBuffer.commit(logMessageObtain);
    }

    public final void logSceneChangeRejection(ContentKey contentKey, ContentKey contentKey2, String str, String str2) {
        String str3;
        String str4;
        LogBuffer logBuffer = this.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("SceneFramework", LogLevel.INFO, new SceneLogger$$ExternalSyntheticLambda1(4), null);
        String str5 = "<none>";
        if (contentKey == null || (str3 = contentKey.debugName) == null) {
            str3 = "<none>";
        }
        if (contentKey2 != null && (str4 = contentKey2.debugName) != null) {
            str5 = str4;
        }
        String strM = AbstractResolvableFuture$$ExternalSyntheticOutline0.m(str3, " → ", str5);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = strM;
        logMessageImpl.str2 = str2;
        logMessageImpl.str3 = str;
        logMessageImpl.bool1 = contentKey2 instanceof OverlayKey;
        logBuffer.commit(logMessageObtain);
    }

    public final void logSceneChanged(SceneKey sceneKey, SceneKey sceneKey2, Object obj, String str, boolean z) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.INFO;
        SceneLogger$$ExternalSyntheticLambda0 sceneLogger$$ExternalSyntheticLambda0 = new SceneLogger$$ExternalSyntheticLambda0();
        sceneLogger$$ExternalSyntheticLambda0.f$0 = z;
        VarHandle.storeStoreFence();
        LogMessage logMessageObtain = logBuffer.obtain("SceneFramework", logLevel, sceneLogger$$ExternalSyntheticLambda0, null);
        String strM = AbstractResolvableFuture$$ExternalSyntheticOutline0.m(sceneKey.debugName, " → ", sceneKey2.debugName);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = strM;
        logMessageImpl.str2 = str;
        logMessageImpl.str3 = obj != null ? obj.toString() : null;
        logMessageImpl.bool1 = z;
        logBuffer.commit(logMessageObtain);
    }
}
