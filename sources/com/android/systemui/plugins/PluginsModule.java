package com.android.systemui.plugins;

import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.PackageManager;
import com.android.systemui.dagger.PluginModule;
import com.android.systemui.plugins.PluginManager;
import com.android.systemui.shared.plugins.BuildInfo;
import com.android.systemui.shared.plugins.PluginActionManager;
import com.android.systemui.shared.plugins.PluginEnabler;
import com.android.systemui.shared.plugins.PluginInstance;
import com.android.systemui.shared.plugins.PluginManagerImpl;
import com.android.systemui.shared.plugins.PluginPrefs;
import com.android.systemui.shared.plugins.VersionChecker;
import com.android.systemui.shared.plugins.VersionCheckerImpl;
import com.android.systemui.util.concurrency.ThreadFactory;
import com.android.systemui.util.concurrency.ThreadFactoryImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PluginsModule {
    public static ClassLoader provideClassLoader() {
        return PluginModule.class.getClassLoader();
    }

    public static PluginActionManager.Factory providePluginInstanceManagerFactory(Context context, PackageManager packageManager, Executor executor, Executor executor2, NotificationManager notificationManager, PluginEnabler pluginEnabler, PluginManager.Config config, PluginInstance.Factory factory) {
        BuildInfo buildInfo = BuildInfo.CURRENT;
        PluginActionManager.Factory factory2 = new PluginActionManager.Factory();
        factory2.context = context;
        factory2.packageManager = packageManager;
        factory2.mainExecutor = executor;
        factory2.bgExecutor = executor2;
        factory2.notificationManager = notificationManager;
        factory2.pluginEnabler = pluginEnabler;
        factory2.config = config;
        factory2.pluginInstanceFactory = factory;
        factory2.buildInfo = buildInfo;
        VarHandle.storeStoreFence();
        return factory2;
    }

    public static PluginManager.Config providesPluginConfig(Context context) {
        return new PluginManager.Config(Arrays.asList(context.getResources().getStringArray(R.array.config_pluginAllowlist)));
    }

    public static Executor providesPluginExecutor(ThreadFactory threadFactory) {
        return ((ThreadFactoryImpl) threadFactory).buildExecutorOnNewThread("plugin");
    }

    public static PluginPrefs providesPluginPrefs(Context context) {
        return new PluginPrefs(context);
    }

    public abstract VersionChecker bindVersionCheckerImpl(VersionCheckerImpl versionCheckerImpl);

    public abstract PluginEnabler bindsPluginEnablerImpl(PluginEnablerImpl pluginEnablerImpl);

    public abstract PluginManager providesPluginManager(PluginManagerImpl pluginManagerImpl);
}
