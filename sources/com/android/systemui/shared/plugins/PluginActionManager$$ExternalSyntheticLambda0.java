package com.android.systemui.shared.plugins;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PluginActionManager$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Ignoring request to disable privileged plugin: ", logMessage.getStr1());
            case 1:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Disabling plugin: ", logMessage.getStr1());
            case 2:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("queryPkg(", logMessage.getStr1(), ")");
            case 3:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Plugin cannot be loaded in production: ", logMessage.getStr1());
            case 4:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Plugin is not enabled, aborting load: ", logMessage.getStr1());
            case 5:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Plugin doesn't have permission: ", logMessage.getStr1());
            case 6:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("createPlugin: ", logMessage.getStr1());
            default:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Couldn't load plugin: ", logMessage.getStr1());
        }
    }
}
