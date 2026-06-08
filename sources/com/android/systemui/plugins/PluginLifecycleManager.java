package com.android.systemui.plugins;

import android.content.ComponentName;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface PluginLifecycleManager {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DefaultImpls {
        @Deprecated
        public static boolean isLoaded(PluginLifecycleManager pluginLifecycleManager) {
            return PluginLifecycleManager.super.isLoaded();
        }
    }

    ComponentName getComponentName();

    String getPackageName();

    Plugin getPlugin();

    default boolean isLoaded() {
        return getPlugin() != null;
    }

    void loadPlugin();

    void unloadPlugin();
}
