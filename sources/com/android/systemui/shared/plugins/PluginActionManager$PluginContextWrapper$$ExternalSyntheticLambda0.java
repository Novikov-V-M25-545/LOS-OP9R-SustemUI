package com.android.systemui.shared.plugins;

import android.view.LayoutInflater;
import com.android.systemui.shared.plugins.PluginActionManager;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PluginActionManager$PluginContextWrapper$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ PluginActionManager.PluginContextWrapper f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PluginActionManager.PluginContextWrapper pluginContextWrapper = this.f$0;
        return LayoutInflater.from(pluginContextWrapper.getBaseContext()).cloneInContext(pluginContextWrapper);
    }
}
