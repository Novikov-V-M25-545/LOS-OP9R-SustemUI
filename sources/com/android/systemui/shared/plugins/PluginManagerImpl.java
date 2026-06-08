package com.android.systemui.shared.plugins;

import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.SystemProperties;
import android.util.ArraySet;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.log.LogcatOnlyMessageBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.log.core.MessageBuffer;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.PluginListener;
import com.android.systemui.plugins.PluginManager;
import com.android.systemui.shared.plugins.PluginActionManager;
import com.android.systemui.shared.plugins.PluginEnabler;
import com.android.systemui.shared.plugins.PluginInstance;
import java.io.PrintWriter;
import java.lang.Thread;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.ArrayIterator;
import kotlin.jvm.internal.ArrayIteratorKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PluginManagerImpl extends BroadcastReceiver implements PluginManager, Dumpable {
    public static final LogcatOnlyMessageBuffer DEFAULT_LOGBUFFER = new LogcatOnlyMessageBuffer(LogLevel.INFO);
    public static final String TAG = "PluginManagerImpl";
    public PluginActionManager.Factory actionManagerFactory;
    public PluginManager.Config config;
    public Context hostContext;
    public boolean isListening;
    public Logger logger;
    public PluginEnabler pluginEnabler;
    public Map pluginMap;
    public PluginPrefs pluginPrefs;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PluginExceptionHandler implements Thread.UncaughtExceptionHandler {
        public /* synthetic */ PluginManagerImpl this$0;

        public final boolean checkStack(Throwable th) {
            boolean z;
            if (th != null) {
                PluginManagerImpl pluginManagerImpl = this.this$0;
                synchronized (this) {
                    ArrayIterator it = ArrayIteratorKt.iterator(th.getStackTrace());
                    z = false;
                    while (it.hasNext()) {
                        StackTraceElement stackTraceElement = (StackTraceElement) it.next();
                        Iterator it2 = pluginManagerImpl.pluginMap.entrySet().iterator();
                        while (it2.hasNext()) {
                            PluginActionManager pluginActionManager = (PluginActionManager) ((Map.Entry) it2.next()).getValue();
                            if (!z) {
                                String className = stackTraceElement.getClassName();
                                pluginActionManager.getClass();
                                ArrayList arrayList = new ArrayList(pluginActionManager.pluginInstances);
                                int size = arrayList.size();
                                boolean z2 = false;
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    PluginInstance pluginInstance = (PluginInstance) obj;
                                    if (className.startsWith(pluginInstance.packageName)) {
                                        z2 = z2 || pluginActionManager.disable(pluginInstance, PluginEnabler.DisableReason.DISABLED_FROM_EXPLICIT_CRASH);
                                    }
                                }
                                if (!z2) {
                                    z = false;
                                }
                            }
                            z = true;
                        }
                    }
                }
                if (z || checkStack(th.getCause())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th) {
            if (SystemProperties.getBoolean("plugin.debugging", false)) {
                return;
            }
            if (checkStack(th)) {
                this.this$0.logger.e("Uncaught plugin error", th);
                return;
            }
            PluginManagerImpl pluginManagerImpl = this.this$0;
            synchronized (this) {
                pluginManagerImpl.logger.e("System Crash; Disabling all plugins", th);
                Iterator it = pluginManagerImpl.pluginMap.entrySet().iterator();
                while (it.hasNext()) {
                    PluginActionManager pluginActionManager = (PluginActionManager) ((Map.Entry) it.next()).getValue();
                    pluginActionManager.getClass();
                    ArrayList arrayList = new ArrayList(pluginActionManager.pluginInstances);
                    int size = arrayList.size();
                    boolean z = false;
                    for (int i = 0; i < size; i++) {
                        z = z || pluginActionManager.disable((PluginInstance) arrayList.get(i), PluginEnabler.DisableReason.DISABLED_FROM_SYSTEM_CRASH);
                    }
                }
            }
        }
    }

    @Override // com.android.systemui.plugins.PluginManager
    public final void addPluginListener(PluginListener pluginListener, Class cls, boolean z) {
        addPluginListener(PluginManager.Companion.getAction(cls), pluginListener, cls, z);
    }

    @Override // com.android.systemui.plugins.PluginManager
    public final synchronized boolean dependsOn(Plugin plugin, Class cls) {
        Iterator it = this.pluginMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((PluginActionManager) ((Map.Entry) it.next()).getValue()).dependsOn(plugin, cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.systemui.Dumpable
    public final synchronized void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("  plugin map (" + this.pluginMap.size() + "):");
        for (Map.Entry entry : this.pluginMap.entrySet()) {
            printWriter.println("    " + ((PluginListener) entry.getKey()) + " -> " + ((PluginActionManager) entry.getValue()));
        }
    }

    @Override // com.android.systemui.plugins.PluginManager
    public final PluginManager.Config getConfig() {
        return this.config;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String encodedSchemeSpecificPart;
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != 502255875) {
                if (iHashCode == 833559602 && action.equals("android.intent.action.USER_UNLOCKED")) {
                    synchronized (this) {
                        Iterator it = this.pluginMap.entrySet().iterator();
                        while (it.hasNext()) {
                            PluginActionManager pluginActionManager = (PluginActionManager) ((Map.Entry) it.next()).getValue();
                            Logger.d$default(pluginActionManager.logger, "startListening", null, 2, null);
                            Executor executor = pluginActionManager.bgExecutor;
                            PluginActionManager$loadAll$1 pluginActionManager$loadAll$1 = new PluginActionManager$loadAll$1();
                            pluginActionManager$loadAll$1.this$0 = pluginActionManager;
                            VarHandle.storeStoreFence();
                            executor.execute(pluginActionManager$loadAll$1);
                        }
                    }
                    return;
                }
            } else if (action.equals("com.android.systemui.action.DISABLE_PLUGIN")) {
                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(String.valueOf(intent.getData()).substring(10));
                if (componentNameUnflattenFromString == null) {
                    throw new IllegalStateException("Received invalid URI: " + intent.getData());
                }
                if (this.config.isPrivileged(componentNameUnflattenFromString)) {
                    return;
                }
                this.pluginEnabler.setDisabled(componentNameUnflattenFromString, PluginEnabler.DisableReason.DISABLED_INVALID_VERSION);
                NotificationManager notificationManager = (NotificationManager) this.hostContext.getSystemService(NotificationManager.class);
                if (notificationManager != null) {
                    notificationManager.cancel(componentNameUnflattenFromString.getClassName(), 6);
                    return;
                }
                return;
            }
        }
        Uri data = intent.getData();
        if (data == null || (encodedSchemeSpecificPart = data.getEncodedSchemeSpecificPart()) == null) {
            throw new IllegalStateException("Received invalid URI: " + intent.getData());
        }
        ComponentName componentNameUnflattenFromString2 = ComponentName.unflattenFromString(encodedSchemeSpecificPart);
        if ("android.intent.action.PACKAGE_REPLACED".equals(intent.getAction()) && componentNameUnflattenFromString2 != null && this.pluginEnabler.getDisableReason(componentNameUnflattenFromString2).getAutoEnable()) {
            Logger logger = this.logger;
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, new PluginManagerImpl$$ExternalSyntheticLambda0(), null);
            logMessageObtain.setStr1(componentNameUnflattenFromString2.flattenToShortString());
            logger.getBuffer().commit(logMessageObtain);
            this.pluginEnabler.setEnabled(componentNameUnflattenFromString2);
        }
        int i = 1;
        int i2 = 0;
        boolean z = "android.intent.action.PACKAGE_ADDED".equals(intent.getAction()) || "android.intent.action.PACKAGE_CHANGED".equals(intent.getAction()) || "android.intent.action.PACKAGE_REPLACED".equals(intent.getAction());
        synchronized (this) {
            for (PluginActionManager pluginActionManager2 : this.pluginMap.values()) {
                if (z) {
                    Executor executor2 = pluginActionManager2.bgExecutor;
                    PluginActionManager$reloadPackage$1 pluginActionManager$reloadPackage$1 = new PluginActionManager$reloadPackage$1(i2);
                    pluginActionManager$reloadPackage$1.this$0 = pluginActionManager2;
                    pluginActionManager$reloadPackage$1.$pkg = encodedSchemeSpecificPart;
                    VarHandle.storeStoreFence();
                    executor2.execute(pluginActionManager$reloadPackage$1);
                } else {
                    Executor executor3 = pluginActionManager2.bgExecutor;
                    PluginActionManager$reloadPackage$1 pluginActionManager$reloadPackage$12 = new PluginActionManager$reloadPackage$1(i);
                    pluginActionManager$reloadPackage$12.this$0 = pluginActionManager2;
                    pluginActionManager$reloadPackage$12.$pkg = encodedSchemeSpecificPart;
                    VarHandle.storeStoreFence();
                    executor3.execute(pluginActionManager$reloadPackage$12);
                }
            }
        }
    }

    @Override // com.android.systemui.plugins.PluginManager
    public final synchronized void removePluginListener(PluginListener pluginListener) {
        try {
            if (this.pluginMap.containsKey(pluginListener)) {
                PluginActionManager pluginActionManager = (PluginActionManager) this.pluginMap.remove(pluginListener);
                if (pluginActionManager != null) {
                    pluginActionManager.destroy();
                }
                if (this.pluginMap.isEmpty() && this.isListening) {
                    this.isListening = false;
                    this.hostContext.unregisterReceiver(this);
                }
            }
        } finally {
        }
    }

    public final void addPluginListener(String str, PluginListener pluginListener, Class cls, boolean z) {
        PluginPrefs pluginPrefs = this.pluginPrefs;
        synchronized (pluginPrefs) {
            if (((ArraySet) pluginPrefs.mPluginActions).add(str)) {
                pluginPrefs.mSharedPrefs.edit().putStringSet("actions", pluginPrefs.mPluginActions).apply();
            }
        }
        PluginActionManager.Factory factory = this.actionManagerFactory;
        Context context = factory.context;
        PackageManager packageManager = factory.packageManager;
        Executor executor = factory.mainExecutor;
        Executor executor2 = factory.bgExecutor;
        BuildInfo buildInfo = factory.buildInfo;
        NotificationManager notificationManager = factory.notificationManager;
        PluginEnabler pluginEnabler = factory.pluginEnabler;
        PluginManager.Config config = factory.config;
        PluginInstance.Factory factory2 = factory.pluginInstanceFactory;
        PluginActionManager pluginActionManager = new PluginActionManager();
        pluginActionManager.hostContext = context;
        pluginActionManager.packageManager = packageManager;
        pluginActionManager.action = str;
        pluginActionManager.listener = pluginListener;
        pluginActionManager.pluginClass = cls;
        pluginActionManager.allowMultiple = z;
        pluginActionManager.mainExecutor = executor;
        pluginActionManager.bgExecutor = executor2;
        pluginActionManager.buildInfo = buildInfo;
        pluginActionManager.notificationManager = notificationManager;
        pluginActionManager.pluginEnabler = pluginEnabler;
        pluginActionManager.config = config;
        pluginActionManager.pluginInstanceFactory = factory2;
        pluginActionManager.pluginInstances = new ArrayList();
        MessageBuffer logBuffer = pluginListener.getLogBuffer();
        if (logBuffer == null) {
            logBuffer = DEFAULT_LOGBUFFER;
        }
        Logger logger = new Logger(logBuffer, ContentInViewNode$Request$$ExternalSyntheticOutline0.m("PluginActionManager[", str, "]"));
        pluginActionManager.logger = logger;
        VarHandle.storeStoreFence();
        Logger.d$default(logger, "startListening", null, 2, null);
        PluginActionManager$loadAll$1 pluginActionManager$loadAll$1 = new PluginActionManager$loadAll$1();
        pluginActionManager$loadAll$1.this$0 = pluginActionManager;
        VarHandle.storeStoreFence();
        executor2.execute(pluginActionManager$loadAll$1);
        synchronized (this) {
        }
        if (this.isListening) {
            return;
        }
        this.isListening = true;
        Context context2 = this.hostContext;
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addDataScheme("package");
        context2.registerReceiver(this, intentFilter);
        Context context3 = this.hostContext;
        IntentFilter intentFilter2 = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter2.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter2.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter2.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter2.addAction("com.android.systemui.action.PLUGIN_CHANGED");
        intentFilter2.addAction("com.android.systemui.action.DISABLE_PLUGIN");
        intentFilter2.addDataScheme("package");
        context3.registerReceiver(this, intentFilter2, "com.android.systemui.permission.PLUGIN", null, 2);
        this.hostContext.registerReceiver(this, new IntentFilter("android.intent.action.USER_UNLOCKED"));
    }
}
