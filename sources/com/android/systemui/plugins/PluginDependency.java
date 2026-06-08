package com.android.systemui.plugins;

import com.android.systemui.plugins.annotations.ProvidesInterface;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
@ProvidesInterface(version = 1)
public class PluginDependency {
    public static final int VERSION = 1;
    static DependencyProvider sProvider;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    abstract class DependencyProvider {
        public abstract Object get(Plugin plugin, Class cls);
    }

    public static Object get(Plugin plugin, Class cls) {
        return sProvider.get(plugin, cls);
    }
}
