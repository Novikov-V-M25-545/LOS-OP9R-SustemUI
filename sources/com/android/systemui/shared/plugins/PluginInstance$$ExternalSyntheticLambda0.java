package com.android.systemui.shared.plugins;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PluginInstance$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ PluginInstance$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Failure from '", ((LogMessage) obj).getStr1(), "'. Disabling Plugin.");
            case 1:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Version check failed for '", ((LogMessage) obj).getStr1(), "'");
            case 2:
                LogMessage logMessage = (LogMessage) obj;
                return MotionLayout$$ExternalSyntheticOutline0.m("Disabling Plugin '", logMessage.getStr1(), "' due to persisted failure '", logMessage.getStr2(), "'");
            case 3:
                return ((Class) obj).newInstance();
            case 4:
                LogMessage logMessage2 = (LogMessage) obj;
                return TraceContextElement$$ExternalSyntheticOutline0.m("Cannot build non-privileged plugin. Src: ", logMessage2.getStr1(), ", pkg: ", logMessage2.getStr2());
            default:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Created plugin: ", ((LogMessage) obj).getStr1());
        }
    }
}
