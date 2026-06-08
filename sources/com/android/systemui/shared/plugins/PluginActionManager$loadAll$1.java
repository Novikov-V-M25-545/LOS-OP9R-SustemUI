package com.android.systemui.shared.plugins;

import com.android.systemui.log.core.Logger;
import com.android.systemui.shared.plugins.PluginActionManager;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PluginActionManager$loadAll$1 implements Runnable {
    public /* synthetic */ PluginActionManager this$0;

    @Override // java.lang.Runnable
    public final void run() {
        PluginActionManager pluginActionManager = this.this$0;
        Logger.d$default(pluginActionManager.logger, "queryAll", null, 2, null);
        int size = ((ArrayList) pluginActionManager.pluginInstances).size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                PluginInstance pluginInstance = (PluginInstance) ((ArrayList) pluginActionManager.pluginInstances).get(size);
                Executor executor = pluginActionManager.mainExecutor;
                PluginActionManager.AnonymousClass1 anonymousClass1 = new PluginActionManager.AnonymousClass1(2);
                anonymousClass1.this$0 = pluginActionManager;
                anonymousClass1.$plugInstance = pluginInstance;
                VarHandle.storeStoreFence();
                executor.execute(anonymousClass1);
                if (i < 0) {
                    break;
                } else {
                    size = i;
                }
            }
        }
        pluginActionManager.pluginInstances.clear();
        pluginActionManager.handleQueryPlugins(null);
    }
}
