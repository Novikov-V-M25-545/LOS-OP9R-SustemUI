package com.android.systemui.statusbar.policy;

import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ConfigurationControllerExtKt {
    public static final Flow getOnConfigChanged(ConfigurationController configurationController) {
        return FlowConflatedKt.conflatedCallbackFlow(new ConfigurationControllerExtKt$onConfigChanged$1(configurationController, null));
    }

    public static final Flow getOnDensityOrFontScaleChanged(ConfigurationController configurationController) {
        return FlowConflatedKt.conflatedCallbackFlow(new ConfigurationControllerExtKt$onDensityOrFontScaleChanged$1(configurationController, null));
    }

    public static final Flow getOnThemeChanged(ConfigurationController configurationController) {
        return FlowConflatedKt.conflatedCallbackFlow(new ConfigurationControllerExtKt$onThemeChanged$1(configurationController, null));
    }
}
