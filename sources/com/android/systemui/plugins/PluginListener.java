package com.android.systemui.plugins;

import android.content.Context;
import com.android.systemui.log.core.MessageBuffer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface PluginListener {
    default MessageBuffer getLogBuffer() {
        return null;
    }

    default boolean onPluginAttached(PluginLifecycleManager pluginLifecycleManager) {
        return true;
    }

    default void onPluginLoaded(Plugin plugin, Context context, PluginLifecycleManager pluginLifecycleManager) {
        onPluginConnected(plugin, context);
    }

    default void onPluginUnloaded(Plugin plugin, PluginLifecycleManager pluginLifecycleManager) {
        onPluginDisconnected(plugin);
    }

    default void onPluginDetached(PluginLifecycleManager pluginLifecycleManager) {
    }

    @Deprecated
    default void onPluginDisconnected(Plugin plugin) {
    }

    @Deprecated
    default void onPluginConnected(Plugin plugin, Context context) {
    }
}
