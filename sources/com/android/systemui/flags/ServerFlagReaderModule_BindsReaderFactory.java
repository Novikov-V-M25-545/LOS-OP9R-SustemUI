package com.android.systemui.flags;

import com.android.systemui.util.DeviceConfigProxy;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ServerFlagReaderModule_BindsReaderFactory implements Provider {
    public static ServerFlagReaderImpl bindsReader(DeviceConfigProxy deviceConfigProxy, Executor executor, boolean z) {
        ServerFlagReaderImpl serverFlagReaderImpl = new ServerFlagReaderImpl();
        serverFlagReaderImpl.deviceConfig = deviceConfigProxy;
        serverFlagReaderImpl.executor = executor;
        serverFlagReaderImpl.isTestHarness = z;
        serverFlagReaderImpl.listeners = new ArrayList();
        ServerFlagReaderImpl$onPropertiesChangedListener$1 serverFlagReaderImpl$onPropertiesChangedListener$1 = new ServerFlagReaderImpl$onPropertiesChangedListener$1();
        serverFlagReaderImpl$onPropertiesChangedListener$1.this$0 = serverFlagReaderImpl;
        VarHandle.storeStoreFence();
        serverFlagReaderImpl.onPropertiesChangedListener = serverFlagReaderImpl$onPropertiesChangedListener$1;
        VarHandle.storeStoreFence();
        return serverFlagReaderImpl;
    }
}
