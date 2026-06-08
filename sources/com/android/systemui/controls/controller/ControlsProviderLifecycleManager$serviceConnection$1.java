package com.android.systemui.controls.controller;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.service.controls.IControlsProvider;
import android.util.ArraySet;
import android.util.Log;
import com.android.systemui.controls.controller.ControlsProviderLifecycleManager;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsProviderLifecycleManager$serviceConnection$1 implements ServiceConnection {
    public AtomicBoolean connected;
    public /* synthetic */ ControlsProviderLifecycleManager this$0;

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        super.onBindingDied(componentName);
        Log.d(this.this$0.TAG, "onBindingDied " + componentName);
        ControlsProviderLifecycleManager controlsProviderLifecycleManager = this.this$0;
        DelayableExecutor delayableExecutor = controlsProviderLifecycleManager.executor;
        ControlsProviderLifecycleManager$ServiceMethod$run$1 controlsProviderLifecycleManager$ServiceMethod$run$1 = new ControlsProviderLifecycleManager$ServiceMethod$run$1(3);
        controlsProviderLifecycleManager$ServiceMethod$run$1.this$0 = controlsProviderLifecycleManager;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(controlsProviderLifecycleManager$ServiceMethod$run$1);
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        Log.d(this.this$0.TAG, "onNullBinding " + componentName);
        ControlsProviderLifecycleManager controlsProviderLifecycleManager = this.this$0;
        controlsProviderLifecycleManager.wrapper = null;
        DelayableExecutor delayableExecutor = controlsProviderLifecycleManager.executor;
        ControlsProviderLifecycleManager$ServiceMethod$run$1 controlsProviderLifecycleManager$ServiceMethod$run$1 = new ControlsProviderLifecycleManager$ServiceMethod$run$1(4);
        controlsProviderLifecycleManager$ServiceMethod$run$1.this$0 = controlsProviderLifecycleManager;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(controlsProviderLifecycleManager$ServiceMethod$run$1);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ArraySet arraySet;
        Log.d(this.this$0.TAG, "onServiceConnected " + componentName);
        ControlsProviderLifecycleManager controlsProviderLifecycleManager = this.this$0;
        IControlsProvider iControlsProviderAsInterface = IControlsProvider.Stub.asInterface(iBinder);
        ServiceWrapper serviceWrapper = new ServiceWrapper();
        serviceWrapper.service = iControlsProviderAsInterface;
        VarHandle.storeStoreFence();
        controlsProviderLifecycleManager.wrapper = serviceWrapper;
        PackageUpdateMonitor packageUpdateMonitor = this.this$0.packageUpdateMonitor;
        if (packageUpdateMonitor.monitoring.compareAndSet(false, true)) {
            packageUpdateMonitor.register(packageUpdateMonitor.context, packageUpdateMonitor.user, packageUpdateMonitor.bgHandler);
        }
        ControlsProviderLifecycleManager controlsProviderLifecycleManager2 = this.this$0;
        synchronized (controlsProviderLifecycleManager2.queuedServiceMethods) {
            arraySet = new ArraySet(controlsProviderLifecycleManager2.queuedServiceMethods);
            ((ArraySet) controlsProviderLifecycleManager2.queuedServiceMethods).clear();
        }
        Iterator it = arraySet.iterator();
        while (it.hasNext()) {
            ((ControlsProviderLifecycleManager.ServiceMethod) it.next()).run();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Log.d(this.this$0.TAG, "onServiceDisconnected " + componentName);
        this.this$0.wrapper = null;
    }
}
