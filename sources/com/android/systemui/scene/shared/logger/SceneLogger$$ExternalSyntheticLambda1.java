package com.android.systemui.scene.shared.logger;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SceneLogger$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return TraceContextElement$$ExternalSyntheticOutline0.m("Scene transition started: ", logMessage.getStr1(), " → ", logMessage.getStr2());
            case 1:
                return TraceContextElement$$ExternalSyntheticOutline0.m("Scene transition idle on: ", logMessage.getStr1(), ", overlays: ", logMessage.getStr2());
            case 2:
                StringBuilder sb = new StringBuilder("Overlay change requested: ");
                if (logMessage.getStr1() != null) {
                    sb.append(logMessage.getStr1());
                    sb.append(logMessage.getStr2() == null ? " (hidden)" : AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m(" → ", logMessage.getStr2()));
                } else {
                    sb.append(logMessage.getStr2() + " (shown)");
                }
                sb.append(", reason: " + logMessage.getStr3());
                return sb.toString();
            case 3:
                return "Scene framework is ".concat(logMessage.getBool1() ? "enabled" : "disabled");
            case 4:
                StringBuilder sb2 = new StringBuilder("REJECTED ");
                sb2.append(logMessage.getBool1() ? "overlay " : "scene ");
                sb2.append(MotionLayout$$ExternalSyntheticOutline0.m("change ", logMessage.getStr1(), " because \"", logMessage.getStr2(), "\""));
                if (logMessage.getStr3() != null) {
                    sb2.append(" (original change reason: \"" + logMessage.getStr3() + "\")");
                }
                return sb2.toString();
            default:
                return TraceContextElement$$ExternalSyntheticOutline0.m("CANCELED scene change. scene: ", logMessage.getStr1(), ", sceneState: ", logMessage.getStr2());
        }
    }
}
