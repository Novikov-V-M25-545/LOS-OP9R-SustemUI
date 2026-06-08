package com.android.systemui.shared.plugins;

import android.app.ActivityThread;
import android.app.LoadedApk;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.log.core.MessageBuffer;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.PluginFragment;
import com.android.systemui.plugins.PluginLifecycleManager;
import com.android.systemui.plugins.PluginListener;
import com.android.systemui.plugins.PluginManager;
import com.android.systemui.plugins.PluginProtector;
import com.android.systemui.plugins.PluginWrapper;
import com.android.systemui.plugins.ProtectedPluginListener;
import com.android.systemui.shared.plugins.PluginActionManager;
import com.android.systemui.shared.plugins.VersionInfo;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PluginInstance implements PluginLifecycleManager, ProtectedPluginListener {
    public static final List FILTERED_PACKAGES = Arrays.asList("androidx.compose", "androidx.constraintlayout.widget", "com.android.systemui.common", "com.android.systemui.log", "com.android.systemui.plugin", "com.android.compose.animation.scene", "kotlin.jvm.functions");
    public ComponentName componentName;
    public String debugName;
    public boolean hasError;
    public Context hostContext;
    public PluginListener listener;
    public Logger logger;
    public String packageName;
    public PluginData pluginData;
    public PluginFactory pluginFactory;
    public String tag;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ClassLoaderFilter extends ClassLoader {
        public final List packages;
        public final ClassLoader target;

        public ClassLoaderFilter(ClassLoader classLoader, List list, ClassLoader classLoader2) {
            super(classLoader2);
            this.target = classLoader;
            this.packages = list;
        }

        @Override // java.lang.ClassLoader
        public final Class findClass(String str) {
            Iterator it = this.packages.iterator();
            while (it.hasNext()) {
                if (str.startsWith((String) it.next())) {
                    return this.target.loadClass(str);
                }
            }
            return super.findClass(str);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory {
        public ClassLoader baseClassLoader;
        public BuildInfo buildInfo;
        public PluginManager.Config config;
        public PluginInstance$$ExternalSyntheticLambda0 instanceFactory;
        public Logger logger;
        public VersionCheckerImpl versionChecker;

        public final PluginInstance create(Context context, ApplicationInfo applicationInfo, ComponentName componentName, Class cls, PluginListener pluginListener) {
            boolean z;
            this.buildInfo.getClass();
            if (!Build.IS_DEBUGGABLE && !this.config.isPackagePrivileged(applicationInfo.packageName)) {
                Logger logger = this.logger;
                LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.WARNING, new PluginInstance$$ExternalSyntheticLambda0(4), null);
                logMessageObtain.setStr1(applicationInfo.sourceDir);
                logMessageObtain.setStr2(applicationInfo.packageName);
                logger.getBuffer().commit(logMessageObtain);
                return null;
            }
            PluginInstance$Factory$$ExternalSyntheticLambda2 pluginInstance$Factory$$ExternalSyntheticLambda2 = new PluginInstance$Factory$$ExternalSyntheticLambda2();
            pluginInstance$Factory$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            VersionCheckerImpl versionCheckerImpl = this.versionChecker;
            ClassLoader classLoader = this.baseClassLoader;
            PluginFactory pluginFactory = new PluginFactory();
            pluginFactory.hostContext = context;
            pluginFactory.instanceFactory = pluginInstance$Factory$$ExternalSyntheticLambda2;
            pluginFactory.pluginAppInfo = applicationInfo;
            pluginFactory.componentName = componentName;
            pluginFactory.versionChecker = versionCheckerImpl;
            pluginFactory.pluginClass = cls;
            pluginFactory.baseClassLoader = classLoader;
            MessageBuffer messageBuffer = PluginManagerImpl.DEFAULT_LOGBUFFER;
            pluginFactory.logger = new Logger(messageBuffer, "PluginInstance");
            VarHandle.storeStoreFence();
            BuildInfo buildInfo = this.buildInfo;
            PluginInstance pluginInstance = new PluginInstance();
            pluginInstance.hostContext = context;
            pluginInstance.listener = pluginListener;
            pluginInstance.componentName = componentName;
            pluginInstance.pluginFactory = pluginFactory;
            String shortClassName = componentName.getShortClassName();
            pluginInstance.debugName = shortClassName;
            String strM = CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(pluginInstance.hashCode(), "PluginInstance[", shortClassName, "]@");
            pluginInstance.tag = strM;
            MessageBuffer logBuffer = pluginListener.getLogBuffer();
            if (logBuffer != null) {
                messageBuffer = logBuffer;
            }
            Logger logger2 = new Logger(messageBuffer, strM);
            pluginInstance.logger = logger2;
            pluginInstance.packageName = componentName.getPackageName();
            synchronized (pluginInstance) {
                z = false;
                SharedPreferences sharedPreferences = context.getSharedPreferences("PluginFailure_" + shortClassName, 0);
                if (buildInfo.isEng) {
                    pluginInstance.hasError = false;
                } else if (sharedPreferences.getLong("FailureTime", 0L) < System.currentTimeMillis() - 86400000) {
                    pluginInstance.hasError = false;
                } else {
                    LogMessage logMessageObtain2 = logger2.getBuffer().obtain(logger2.getTag(), LogLevel.ERROR, new PluginInstance$$ExternalSyntheticLambda0(2), null);
                    logMessageObtain2.setStr1(shortClassName);
                    logMessageObtain2.setStr2(sharedPreferences.getString("ErrorMessage", "Unknown"));
                    logger2.getBuffer().commit(logMessageObtain2);
                    z = true;
                    pluginInstance.hasError = true;
                }
            }
            pluginInstance.hasError = z;
            VarHandle.storeStoreFence();
            return pluginInstance;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PluginData {
        public PluginActionManager.PluginContextWrapper context;
        public Plugin plugin;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PluginData)) {
                return false;
            }
            PluginData pluginData = (PluginData) obj;
            return Intrinsics.areEqual(this.plugin, pluginData.plugin) && Intrinsics.areEqual(this.context, pluginData.context);
        }

        public final int hashCode() {
            Plugin plugin = this.plugin;
            return this.context.hashCode() + ((plugin == null ? 0 : plugin.hashCode()) * 31);
        }

        public final String toString() {
            return "PluginData(plugin=" + this.plugin + ", context=" + this.context + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PluginFactory {
        public ClassLoader baseClassLoader;
        public ComponentName componentName;
        public Context hostContext;
        public PluginInstance$Factory$$ExternalSyntheticLambda2 instanceFactory;
        public Logger logger;
        public ApplicationInfo pluginAppInfo;
        public Class pluginClass;
        public VersionCheckerImpl versionChecker;

        public final boolean checkVersion(Plugin plugin) {
            if (plugin != null || (plugin = createPlugin(null)) != null) {
                if (plugin instanceof PluginWrapper) {
                    plugin = (Plugin) ((PluginWrapper) plugin).getPlugin();
                }
                Class<?> cls = plugin.getClass();
                Class cls2 = this.pluginClass;
                VersionInfo versionInfo = new VersionInfo();
                if (versionInfo.mDefault == null) {
                    versionInfo.mDefault = cls2;
                }
                versionInfo.addClass(cls2, false);
                VersionInfo versionInfo2 = new VersionInfo();
                if (versionInfo2.mDefault == null) {
                    versionInfo2.mDefault = cls;
                }
                versionInfo2.addClass(cls, false);
                if (!versionInfo2.mVersions.isEmpty()) {
                    ArrayMap arrayMap = new ArrayMap(versionInfo.mVersions);
                    ArrayMap arrayMap2 = versionInfo2.mVersions;
                    VersionInfo.AnonymousClass1 anonymousClass1 = new VersionInfo.AnonymousClass1();
                    anonymousClass1.this$0 = versionInfo;
                    anonymousClass1.val$versions = arrayMap;
                    VarHandle.storeStoreFence();
                    arrayMap2.forEach(anonymousClass1);
                    arrayMap.forEach(new VersionInfo.AnonymousClass2());
                    return true;
                }
                if (plugin.getVersion() == ((VersionInfo.Version) versionInfo.mVersions.get(versionInfo.mDefault)).mVersion) {
                    return true;
                }
            }
            return false;
        }

        public final ClassLoader createClassLoader() {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            LoadedApk.makePaths((ActivityThread) null, true, this.pluginAppInfo, arrayList, arrayList2);
            ClassLoaderFilter classLoaderFilter = new ClassLoaderFilter(this.baseClassLoader, PluginInstance.FILTERED_PACKAGES, ClassLoader.getSystemClassLoader());
            String str = File.pathSeparator;
            return new PathClassLoader(TextUtils.join(str, arrayList), TextUtils.join(str, arrayList2), classLoaderFilter);
        }

        public final Plugin createPlugin(PluginInstance pluginInstance) {
            Logger logger = this.logger;
            try {
                Plugin plugin = (Plugin) Class.forName(this.componentName.getClassName(), true, createClassLoader()).newInstance();
                PluginInstance$$ExternalSyntheticLambda0 pluginInstance$$ExternalSyntheticLambda0 = new PluginInstance$$ExternalSyntheticLambda0(5);
                LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.VERBOSE, pluginInstance$$ExternalSyntheticLambda0, null);
                logMessageObtain.setStr1(String.valueOf(plugin));
                logger.getBuffer().commit(logMessageObtain);
                return (Plugin) PluginProtector.protectIfAble(plugin, pluginInstance);
            } catch (ReflectiveOperationException e) {
                logger.wtf("Failed to load plugin", e);
                return null;
            }
        }

        public final PluginActionManager.PluginContextWrapper createPluginContext() {
            try {
                ClassLoader classLoaderCreateClassLoader = createClassLoader();
                PluginActionManager.PluginContextWrapper pluginContextWrapper = new PluginActionManager.PluginContextWrapper(this.hostContext.createApplicationContext(this.pluginAppInfo, 0));
                pluginContextWrapper.classLoader = classLoaderCreateClassLoader;
                PluginActionManager$PluginContextWrapper$$ExternalSyntheticLambda0 pluginActionManager$PluginContextWrapper$$ExternalSyntheticLambda0 = new PluginActionManager$PluginContextWrapper$$ExternalSyntheticLambda0();
                pluginActionManager$PluginContextWrapper$$ExternalSyntheticLambda0.f$0 = pluginContextWrapper;
                VarHandle.storeStoreFence();
                pluginContextWrapper.inflater$delegate = LazyKt__LazyJVMKt.lazy(pluginActionManager$PluginContextWrapper$$ExternalSyntheticLambda0);
                VarHandle.storeStoreFence();
                return pluginContextWrapper;
            } catch (PackageManager.NameNotFoundException e) {
                this.logger.e("Failed to create plugin context", e);
                return null;
            }
        }
    }

    public final synchronized boolean checkVersion(Plugin plugin) {
        if (this.hasError) {
            return false;
        }
        if (this.pluginFactory.checkVersion(plugin)) {
            return true;
        }
        Logger logger = this.logger;
        PluginInstance$$ExternalSyntheticLambda0 pluginInstance$$ExternalSyntheticLambda0 = new PluginInstance$$ExternalSyntheticLambda0(1);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.WTF, pluginInstance$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(this.debugName);
        logger.getBuffer().commit(logMessageObtain);
        this.hasError = true;
        unloadPlugin();
        this.listener.onPluginDetached(this);
        return false;
    }

    @Override // com.android.systemui.plugins.PluginLifecycleManager
    public final ComponentName getComponentName() {
        return this.componentName;
    }

    @Override // com.android.systemui.plugins.PluginLifecycleManager
    public final String getPackageName() {
        return this.packageName;
    }

    @Override // com.android.systemui.plugins.PluginLifecycleManager
    public final Plugin getPlugin() {
        PluginData pluginData;
        if (this.hasError || (pluginData = this.pluginData) == null) {
            return null;
        }
        return pluginData.plugin;
    }

    @Override // com.android.systemui.plugins.PluginLifecycleManager
    public final synchronized void loadPlugin() {
        if (this.hasError) {
            Logger.w$default(this.logger, "Previous Fatal Exception detected for plugin class", null, 2, null);
            return;
        }
        if (this.pluginData != null) {
            Logger.d$default(this.logger, "Load request when already loaded", null, 2, null);
            return;
        }
        Plugin pluginCreatePlugin = this.pluginFactory.createPlugin(this);
        PluginActionManager.PluginContextWrapper pluginContextWrapperCreatePluginContext = this.pluginFactory.createPluginContext();
        if (pluginCreatePlugin != null && pluginContextWrapperCreatePluginContext != null) {
            if (!checkVersion(pluginCreatePlugin)) {
                Logger.e$default(this.logger, "loadPlugin: version check failed", null, 2, null);
                return;
            }
            PluginData pluginData = new PluginData();
            pluginData.plugin = pluginCreatePlugin;
            pluginData.context = pluginContextWrapperCreatePluginContext;
            VarHandle.storeStoreFence();
            this.pluginData = pluginData;
            Logger.e$default(this.logger, "Loaded plugin; running callbacks", null, 2, null);
            if (!(pluginCreatePlugin instanceof PluginFragment)) {
                pluginCreatePlugin.onCreate(this.hostContext, pluginContextWrapperCreatePluginContext);
            }
            this.listener.onPluginLoaded(pluginCreatePlugin, pluginContextWrapperCreatePluginContext, this);
            return;
        }
        Logger.e$default(this.logger, "Requested load, but failed", null, 2, null);
    }

    @Override // com.android.systemui.plugins.ProtectedPluginListener
    public final synchronized boolean onFail(String str, String str2, Throwable th) {
        Logger logger = this.logger;
        PluginInstance$$ExternalSyntheticLambda0 pluginInstance$$ExternalSyntheticLambda0 = new PluginInstance$$ExternalSyntheticLambda0(0);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, pluginInstance$$ExternalSyntheticLambda0, th);
        logMessageObtain.setStr1(this.debugName);
        logger.getBuffer().commit(logMessageObtain);
        storeFailure(th);
        this.hasError = true;
        unloadPlugin();
        this.listener.onPluginDetached(this);
        return true;
    }

    public final synchronized void storeFailure(Throwable th) {
        try {
            SharedPreferences.Editor editorEdit = this.hostContext.getSharedPreferences("PluginFailure_" + this.debugName, 0).edit();
            editorEdit.clear();
            editorEdit.putLong("FailureTime", System.currentTimeMillis());
            editorEdit.putString("ErrorMessage", th.getMessage());
            for (int i = 0; i < th.getStackTrace().length && i < 20; i++) {
                editorEdit.putString("Stack[" + i + "]", String.valueOf(th.getStackTrace()[i]));
            }
            editorEdit.commit();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final String toString() {
        return this.tag;
    }

    @Override // com.android.systemui.plugins.PluginLifecycleManager
    public final synchronized void unloadPlugin() {
        PluginData pluginData = this.pluginData;
        if (pluginData == null) {
            Logger.d$default(this.logger, "Unload request when already unloaded", null, 2, null);
            return;
        }
        Plugin plugin = pluginData.plugin;
        Logger.i$default(this.logger, "Unloading plugin, running callbacks", null, 2, null);
        this.listener.onPluginUnloaded(plugin, this);
        if (!(plugin instanceof PluginFragment)) {
            plugin.onDestroy();
        }
        this.pluginData = null;
    }
}
