package com.android.systemui.shared.plugins;

import com.android.systemui.plugins.Plugin;
import com.android.systemui.shared.plugins.PluginInstance;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PluginInstance$Factory$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ PluginInstance.Factory f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return (Plugin) ((Class) obj).newInstance();
    }
}
