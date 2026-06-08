package com.android.systemui.shared.plugins;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.view.LayoutInflater;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.PluginFragment;
import com.android.systemui.plugins.PluginListener;
import com.android.systemui.plugins.PluginManager;
import com.android.systemui.plugins.PluginWrapper;
import com.android.systemui.shared.plugins.PluginEnabler;
import com.android.systemui.shared.plugins.PluginInstance;
import com.android.systemui.shared.plugins.VersionInfo;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PluginActionManager {
    public String action;
    public boolean allowMultiple;
    public Executor bgExecutor;
    public BuildInfo buildInfo;
    public PluginManager.Config config;
    public Context hostContext;
    public PluginListener listener;
    public Logger logger;
    public Executor mainExecutor;
    public NotificationManager notificationManager;
    public PackageManager packageManager;
    public Class pluginClass;
    public PluginEnabler pluginEnabler;
    public PluginInstance.Factory pluginInstanceFactory;
    public List pluginInstances;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory {
        public Executor bgExecutor;
        public BuildInfo buildInfo;
        public PluginManager.Config config;
        public Context context;
        public Executor mainExecutor;
        public NotificationManager notificationManager;
        public PackageManager packageManager;
        public PluginEnabler pluginEnabler;
        public PluginInstance.Factory pluginInstanceFactory;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PluginContextWrapper extends ContextWrapper {
        public ClassLoader classLoader;
        public Lazy inflater$delegate;

        @Override // android.content.ContextWrapper, android.content.Context
        public final ClassLoader getClassLoader() {
            return this.classLoader;
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public final Object getSystemService(String str) {
            return "layout_inflater".equals(str) ? (LayoutInflater) this.inflater$delegate.getValue() : getBaseContext().getSystemService(str);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shared.plugins.PluginActionManager$destroy$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ PluginInstance $plugInstance;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ PluginActionManager this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    PluginActionManager pluginActionManager = this.this$0;
                    PluginInstance pluginInstance = this.$plugInstance;
                    pluginInstance.getClass();
                    PluginActionManager.access$onPluginDisconnected(pluginActionManager, pluginInstance);
                    return;
                case 1:
                    PluginActionManager pluginActionManager2 = this.this$0;
                    PluginInstance pluginInstance2 = this.$plugInstance;
                    Logger.d$default(pluginActionManager2.logger, "onPluginConnected", null, 2, null);
                    pluginActionManager2.hostContext.getSharedPreferences("plugin_prefs", 0).edit().putBoolean("plugins", true).apply();
                    synchronized (pluginInstance2) {
                        if (pluginInstance2.hasError) {
                            Logger.w$default(pluginInstance2.logger, "Previous Fatal Exception detected for plugin class", null, 2, null);
                            return;
                        }
                        if (!pluginInstance2.listener.onPluginAttached(pluginInstance2)) {
                            if (pluginInstance2.pluginData != null) {
                                Logger.d$default(pluginInstance2.logger, "onCreate: auto-unload", null, 2, null);
                                pluginInstance2.unloadPlugin();
                            }
                            return;
                        }
                        PluginInstance.PluginData pluginData = pluginInstance2.pluginData;
                        if (pluginData == null) {
                            Logger.d$default(pluginInstance2.logger, "onCreate: auto-load", null, 2, null);
                            pluginInstance2.loadPlugin();
                            return;
                        }
                        Plugin plugin = pluginData.plugin;
                        PluginContextWrapper pluginContextWrapper = pluginData.context;
                        if (!pluginInstance2.checkVersion(plugin)) {
                            Logger.d$default(pluginInstance2.logger, "onCreate: version check failed", null, 2, null);
                            return;
                        }
                        Logger.i$default(pluginInstance2.logger, "onCreate: load callbacks", null, 2, null);
                        if (!(plugin instanceof PluginFragment)) {
                            plugin.onCreate(pluginInstance2.hostContext, pluginContextWrapper);
                        }
                        pluginInstance2.listener.onPluginLoaded(plugin, pluginContextWrapper, pluginInstance2);
                        return;
                    }
                case 2:
                    PluginActionManager.access$onPluginDisconnected(this.this$0, this.$plugInstance);
                    return;
                default:
                    PluginActionManager.access$onPluginDisconnected(this.this$0, this.$plugInstance);
                    return;
            }
        }
    }

    public static final void access$onPluginDisconnected(PluginActionManager pluginActionManager, PluginInstance pluginInstance) {
        Logger.d$default(pluginActionManager.logger, "onPluginDisconnected", null, 2, null);
        synchronized (pluginInstance) {
            if (pluginInstance.hasError) {
                Logger.d$default(pluginInstance.logger, "onDestroy - no-op", null, 2, null);
                return;
            }
            Logger.i$default(pluginInstance.logger, "onDestroy", null, 2, null);
            pluginInstance.unloadPlugin();
            pluginInstance.listener.onPluginDetached(pluginInstance);
        }
    }

    public static final void access$removePkg(PluginActionManager pluginActionManager, String str) {
        int size = ((ArrayList) pluginActionManager.pluginInstances).size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            PluginInstance pluginInstance = (PluginInstance) ((ArrayList) pluginActionManager.pluginInstances).get(size);
            if (Intrinsics.areEqual(pluginInstance.packageName, str)) {
                Executor executor = pluginActionManager.mainExecutor;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(3);
                anonymousClass1.this$0 = pluginActionManager;
                anonymousClass1.$plugInstance = pluginInstance;
                VarHandle.storeStoreFence();
                executor.execute(anonymousClass1);
                pluginActionManager.pluginInstances.remove(size);
            }
            if (i < 0) {
                return;
            } else {
                size = i;
            }
        }
    }

    public final boolean dependsOn(Plugin plugin, Class cls) {
        ArrayList arrayList = new ArrayList(this.pluginInstances);
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            PluginInstance pluginInstance = (PluginInstance) obj;
            if (Intrinsics.areEqual(pluginInstance.componentName.getClassName(), plugin.getClass().getName())) {
                PluginInstance.PluginFactory pluginFactory = pluginInstance.pluginFactory;
                Plugin plugin2 = pluginInstance.getPlugin();
                VersionInfo versionInfo = null;
                if (plugin2 != null || (plugin2 = pluginFactory.createPlugin(null)) != null) {
                    if (plugin2 instanceof PluginWrapper) {
                        plugin2 = (Plugin) ((PluginWrapper) plugin2).getPlugin();
                    }
                    Class<?> cls2 = plugin2.getClass();
                    VersionInfo versionInfo2 = new VersionInfo();
                    if (versionInfo2.mDefault == null) {
                        versionInfo2.mDefault = cls2;
                    }
                    versionInfo2.addClass(cls2, false);
                    if (!versionInfo2.mVersions.isEmpty()) {
                        versionInfo = versionInfo2;
                    }
                }
                if (versionInfo != null) {
                    return versionInfo.mVersions.containsKey(cls);
                }
            }
        }
        return false;
    }

    public final void destroy() {
        Logger.d$default(this.logger, "stopListening", null, 2, null);
        for (PluginInstance pluginInstance : new ArrayList(this.pluginInstances)) {
            Executor executor = this.mainExecutor;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.this$0 = this;
            anonymousClass1.$plugInstance = pluginInstance;
            VarHandle.storeStoreFence();
            executor.execute(anonymousClass1);
        }
    }

    public final boolean disable(PluginInstance pluginInstance, PluginEnabler.DisableReason disableReason) {
        Logger logger = this.logger;
        ComponentName componentName = pluginInstance.componentName;
        if (this.config.isPrivileged(componentName)) {
            PluginActionManager$$ExternalSyntheticLambda0 pluginActionManager$$ExternalSyntheticLambda0 = new PluginActionManager$$ExternalSyntheticLambda0(0);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, pluginActionManager$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(componentName.flattenToShortString());
            logger.getBuffer().commit(logMessageObtain);
            return false;
        }
        PluginActionManager$$ExternalSyntheticLambda0 pluginActionManager$$ExternalSyntheticLambda02 = new PluginActionManager$$ExternalSyntheticLambda0(1);
        LogMessage logMessageObtain2 = logger.getBuffer().obtain(logger.getTag(), LogLevel.WARNING, pluginActionManager$$ExternalSyntheticLambda02, null);
        logMessageObtain2.setStr1(componentName.flattenToShortString());
        logger.getBuffer().commit(logMessageObtain2);
        this.pluginEnabler.setDisabled(componentName, disableReason);
        return true;
    }

    public final void handleQueryPlugins(String str) {
        Logger logger = this.logger;
        Intent intent = new Intent(this.action);
        if (str != null) {
            intent.setPackage(str);
        }
        List<ResolveInfo> listQueryIntentServices = this.packageManager.queryIntentServices(intent, 0);
        LogLevel logLevel = LogLevel.INFO;
        StringBuilder sb = new StringBuilder("Found ");
        sb.append(listQueryIntentServices.size());
        sb.append(" plugins");
        int i = 1;
        if (listQueryIntentServices.size() <= 1 || this.allowMultiple) {
            Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
            while (it.hasNext()) {
                ServiceInfo serviceInfo = it.next().serviceInfo;
                ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                sb.append("\n  " + componentName);
                this.buildInfo.getClass();
                PluginInstance pluginInstanceCreate = null;
                if (!Build.IS_DEBUGGABLE && !this.config.isPrivileged(componentName)) {
                    LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, new PluginActionManager$$ExternalSyntheticLambda0(3), null);
                    logMessageObtain.setStr1(String.valueOf(componentName));
                    logger.getBuffer().commit(logMessageObtain);
                } else if (this.pluginEnabler.isEnabled(componentName)) {
                    try {
                        String packageName = componentName.getPackageName();
                        if (this.packageManager.checkPermission("com.android.systemui.permission.PLUGIN", packageName) != 0) {
                            LogMessage logMessageObtain2 = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, new PluginActionManager$$ExternalSyntheticLambda0(5), null);
                            logMessageObtain2.setStr1(packageName);
                            logger.getBuffer().commit(logMessageObtain2);
                        } else {
                            ApplicationInfo applicationInfo = this.packageManager.getApplicationInfo(packageName, 0);
                            LogMessage logMessageObtain3 = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, new PluginActionManager$$ExternalSyntheticLambda0(6), null);
                            logMessageObtain3.setStr1(String.valueOf(componentName));
                            logger.getBuffer().commit(logMessageObtain3);
                            try {
                                pluginInstanceCreate = this.pluginInstanceFactory.create(this.hostContext, applicationInfo, componentName, this.pluginClass, this.listener);
                            } catch (VersionInfo.InvalidVersionException e) {
                                reportInvalidVersion(componentName, componentName.getClassName(), e);
                            }
                        }
                    } catch (Throwable th) {
                        LogMessage logMessageObtain4 = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, new PluginActionManager$$ExternalSyntheticLambda0(7), th);
                        logMessageObtain4.setStr1(String.valueOf(componentName));
                        logger.getBuffer().commit(logMessageObtain4);
                    }
                } else {
                    LogMessage logMessageObtain5 = logger.getBuffer().obtain(logger.getTag(), LogLevel.WARNING, new PluginActionManager$$ExternalSyntheticLambda0(4), null);
                    logMessageObtain5.setStr1(String.valueOf(componentName));
                    logger.getBuffer().commit(logMessageObtain5);
                }
                if (pluginInstanceCreate != null) {
                    this.pluginInstances.add(pluginInstanceCreate);
                    Executor executor = this.mainExecutor;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
                    anonymousClass1.this$0 = this;
                    anonymousClass1.$plugInstance = pluginInstanceCreate;
                    VarHandle.storeStoreFence();
                    executor.execute(anonymousClass1);
                }
            }
        } else {
            sb.append(", but multiple plugins are disallowed.");
            logLevel = LogLevel.WARNING;
        }
        Logger.log$default(logger, logLevel, sb.toString(), null, 4, null);
    }

    public final void reportInvalidVersion(ComponentName componentName, String str, VersionInfo.InvalidVersionException invalidVersionException) {
        Notification.Builder color = new Notification.Builder(this.hostContext, "ALR").setStyle(new Notification.BigTextStyle()).setSmallIcon(Resources.getSystem().getIdentifier("stat_sys_warning", "drawable", "android")).setWhen(0L).setShowWhen(false).setVisibility(1).setColor(this.hostContext.getColor(Resources.getSystem().getIdentifier("system_notification_accent_color", "color", "android")));
        try {
            str = String.valueOf(this.packageManager.getServiceInfo(componentName, 0).loadLabel(this.packageManager));
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (invalidVersionException.isTooNew()) {
            color.setContentTitle("Plugin '" + str + "' is too new").setContentText("Check to see if an OTA is available. " + invalidVersionException.getMessage());
        } else {
            color.setContentTitle("Plugin '" + str + "' is too old").setContentText("Contact plugin developer to get an updated version. " + invalidVersionException.getMessage());
        }
        color.addAction(new Notification.Action.Builder((Icon) null, "Disable plugin", PendingIntent.getBroadcast(this.hostContext, 0, new Intent("com.android.systemui.action.DISABLE_PLUGIN").setData(Uri.parse("package://" + componentName.flattenToString())), 67108864)).build());
        this.notificationManager.notify(6, color.build());
        this.logger.e("Error loading plugin", invalidVersionException);
    }

    public final String toString() {
        return Reflection.getOrCreateKotlinClass(PluginActionManager.class).getSimpleName() + "@" + hashCode() + " (action=" + this.action + ")";
    }
}
