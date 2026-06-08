package com.android.systemui.communal.shared.log;

import androidx.concurrent.futures.AbstractResolvableFuture$$ExternalSyntheticOutline0;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalSceneLogger {
    public LogBuffer logBuffer;

    public final void logSceneChangeRejection(ContentKey contentKey, SceneKey sceneKey, String str, String str2) {
        String str3;
        String str4;
        LogBuffer logBuffer = this.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("CommunalSceneLogger", LogLevel.INFO, new CommunalSceneLogger$$ExternalSyntheticLambda0(3), null);
        String str5 = "<none>";
        if (contentKey == null || (str3 = contentKey.debugName) == null) {
            str3 = "<none>";
        }
        if (sceneKey != null && (str4 = sceneKey.debugName) != null) {
            str5 = str4;
        }
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = AbstractResolvableFuture$$ExternalSyntheticOutline0.m(str3, " → ", str5);
        logMessageImpl.str2 = str2;
        logMessageImpl.str3 = str;
        logBuffer.commit(logMessageObtain);
    }

    public final void logSceneChangeRequested(SceneKey sceneKey, SceneKey sceneKey2, String str, boolean z) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.INFO;
        CommunalSceneLogger$$ExternalSyntheticLambda3 communalSceneLogger$$ExternalSyntheticLambda3 = new CommunalSceneLogger$$ExternalSyntheticLambda3();
        communalSceneLogger$$ExternalSyntheticLambda3.f$0 = z;
        VarHandle.storeStoreFence();
        LogMessage logMessageObtain = logBuffer.obtain("CommunalSceneLogger", logLevel, communalSceneLogger$$ExternalSyntheticLambda3, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = sceneKey.toString();
        logMessageImpl.str2 = sceneKey2.toString();
        logMessageImpl.str3 = str;
        logMessageImpl.bool1 = z;
        logBuffer.commit(logMessageObtain);
    }
}
