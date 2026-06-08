package com.android.systemui.plugins;

import android.content.ComponentName;
import android.text.TextUtils;
import com.android.systemui.plugins.annotations.ProvidesInterface;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface PluginManager {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String NOTIFICATION_CHANNEL_ID = "ALR";
    public static final String PLUGIN_CHANGED = "com.android.systemui.action.PLUGIN_CHANGED";

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String NOTIFICATION_CHANNEL_ID = "ALR";
        public static final String PLUGIN_CHANGED = "com.android.systemui.action.PLUGIN_CHANGED";

        private Companion() {
        }

        public static void addPluginListener$default(Companion companion, PluginManager pluginManager, PluginListener pluginListener, boolean z, int i, Object obj) {
            throw new UnsupportedOperationException("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
        }

        public final void addPluginListener(PluginManager pluginManager, PluginListener pluginListener, boolean z) {
            throw new UnsupportedOperationException("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
        }

        public final String getAction(Class cls) {
            ProvidesInterface providesInterface = (ProvidesInterface) cls.getDeclaredAnnotation(ProvidesInterface.class);
            if (providesInterface == null) {
                throw new RuntimeException(cls + " doesn't provide an interface");
            }
            if (!TextUtils.isEmpty(providesInterface.action())) {
                return providesInterface.action();
            }
            throw new RuntimeException(cls + " doesn't provide an action");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Config {
        private final Set privilegedComponents;
        private final Set privilegedPackages;

        public Config() {
            this(null, 1, null);
        }

        public final boolean isPackagePrivileged(String str) {
            return this.privilegedPackages.contains(str);
        }

        public final boolean isPrivileged(ComponentName componentName) {
            return this.privilegedComponents.contains(componentName) || isPackagePrivileged(componentName.getPackageName());
        }

        public Config(List list) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                if (componentNameUnflattenFromString != null) {
                    linkedHashSet2.add(componentNameUnflattenFromString);
                    linkedHashSet.add(componentNameUnflattenFromString.getPackageName());
                } else {
                    linkedHashSet.add(str);
                }
            }
            this.privilegedPackages = linkedHashSet;
            this.privilegedComponents = linkedHashSet2;
        }

        public Config(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? EmptyList.INSTANCE : list);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DefaultImpls {
    }

    static /* synthetic */ void addPluginListener$default(PluginManager pluginManager, PluginListener pluginListener, Class cls, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPluginListener");
        }
        if ((i & 4) != 0) {
            z = false;
        }
        pluginManager.addPluginListener(pluginListener, cls, z);
    }

    void addPluginListener(PluginListener pluginListener, Class cls, boolean z);

    boolean dependsOn(Plugin plugin, Class cls);

    Config getConfig();

    void removePluginListener(PluginListener pluginListener);
}
