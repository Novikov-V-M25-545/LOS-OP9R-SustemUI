package com.android.systemui.classifier;

import android.provider.DeviceConfig;
import com.android.systemui.classifier.FalsingManagerProxy;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.FalsingPlugin;
import com.android.systemui.plugins.PluginManager;
import com.android.systemui.util.DeviceConfigProxy;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class FalsingManagerProxy_Factory implements Provider {
    public static FalsingManagerProxy newInstance(PluginManager pluginManager, Executor executor, DeviceConfigProxy deviceConfigProxy, DumpManager dumpManager, Provider provider) {
        FalsingManagerProxy falsingManagerProxy = new FalsingManagerProxy();
        FalsingManagerProxy$$ExternalSyntheticLambda0 falsingManagerProxy$$ExternalSyntheticLambda0 = new FalsingManagerProxy$$ExternalSyntheticLambda0();
        falsingManagerProxy$$ExternalSyntheticLambda0.f$0 = falsingManagerProxy;
        VarHandle.storeStoreFence();
        falsingManagerProxy.mDeviceConfigListener = falsingManagerProxy$$ExternalSyntheticLambda0;
        falsingManagerProxy.mPluginManager = pluginManager;
        falsingManagerProxy.mDumpManager = dumpManager;
        falsingManagerProxy.mDeviceConfig = deviceConfigProxy;
        falsingManagerProxy.mBrightLineFalsingManagerProvider = provider;
        falsingManagerProxy.cleanupAndReattachListeners(falsingManagerProxy.mInternalFalsingManager, (FalsingManager) provider.get());
        deviceConfigProxy.getClass();
        DeviceConfig.addOnPropertiesChangedListener("systemui", executor, falsingManagerProxy$$ExternalSyntheticLambda0);
        FalsingManagerProxy.AnonymousClass1 anonymousClass1 = new FalsingManagerProxy.AnonymousClass1();
        anonymousClass1.this$0 = falsingManagerProxy;
        VarHandle.storeStoreFence();
        falsingManagerProxy.mPluginListener = anonymousClass1;
        pluginManager.addPluginListener(anonymousClass1, FalsingPlugin.class, false);
        dumpManager.registerDumpable("FalsingManager", falsingManagerProxy);
        VarHandle.storeStoreFence();
        return falsingManagerProxy;
    }
}
