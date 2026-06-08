package com.android.systemui.controls.controller;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.UserHandle;
import android.service.controls.IControlsActionCallback;
import android.service.controls.IControlsSubscription;
import android.service.controls.actions.ControlAction;
import android.service.controls.actions.ControlActionWrapper;
import android.util.ArraySet;
import android.util.Log;
import com.android.systemui.controls.controller.ControlsBindingControllerImpl;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsProviderLifecycleManager {
    public String TAG;
    public IControlsActionCallback.Stub actionCallbackService;
    public ComponentName componentName;
    public Context context;
    public DelayableExecutor executor;
    public Intent intent;
    public boolean lastForPanel;
    public ExecutorImpl.ExecutionToken onLoadCanceller;
    public PackageUpdateMonitor packageUpdateMonitor;
    public Set queuedServiceMethods;
    public boolean requiresBound;
    public ControlsProviderLifecycleManager$serviceConnection$1 serviceConnection;
    public IBinder token;
    public UserHandle user;
    public ServiceWrapper wrapper;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Action extends ServiceMethod {
        public final /* synthetic */ int $r8$classId;
        public final Object action;
        public final Object id;
        public final /* synthetic */ ControlsProviderLifecycleManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Action(ControlsProviderLifecycleManager controlsProviderLifecycleManager, Object obj, Object obj2, int i) {
            super();
            this.$r8$classId = i;
            this.this$0 = controlsProviderLifecycleManager;
            this.id = obj;
            this.action = obj2;
        }

        @Override // com.android.systemui.controls.controller.ControlsProviderLifecycleManager.ServiceMethod
        public final boolean callWrapper$frameworks__base__packages__SystemUI__android_common__SystemUI_core() {
            switch (this.$r8$classId) {
                case 0:
                    ControlsProviderLifecycleManager controlsProviderLifecycleManager = this.this$0;
                    String str = controlsProviderLifecycleManager.TAG;
                    ComponentName componentName = controlsProviderLifecycleManager.componentName;
                    String str2 = (String) this.id;
                    Log.d(str, "onAction " + componentName + " - " + str2);
                    ServiceWrapper serviceWrapper = controlsProviderLifecycleManager.wrapper;
                    if (serviceWrapper != null) {
                        try {
                            serviceWrapper.service.action(str2, new ControlActionWrapper((ControlAction) this.action), controlsProviderLifecycleManager.actionCallbackService);
                        } catch (Exception e) {
                            Log.e("ServiceWrapper", "Caught exception from ControlsProviderService", e);
                            return false;
                        }
                    }
                    break;
                default:
                    ControlsProviderLifecycleManager controlsProviderLifecycleManager2 = this.this$0;
                    Log.d(controlsProviderLifecycleManager2.TAG, "subscribe " + controlsProviderLifecycleManager2.componentName + " - " + ((List) this.id));
                    ServiceWrapper serviceWrapper2 = controlsProviderLifecycleManager2.wrapper;
                    if (serviceWrapper2 != null) {
                        try {
                            serviceWrapper2.service.subscribe((List) this.id, (StatefulControlSubscriber) this.action);
                        } catch (Exception e2) {
                            Log.e("ServiceWrapper", "Caught exception from ControlsProviderService", e2);
                            return false;
                        }
                    }
                    break;
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Load extends ServiceMethod {
        public final /* synthetic */ int $r8$classId;
        public final ControlsBindingControllerImpl.LoadSubscriber subscriber;
        public final /* synthetic */ ControlsProviderLifecycleManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Load(ControlsProviderLifecycleManager controlsProviderLifecycleManager, ControlsBindingControllerImpl.LoadSubscriber loadSubscriber, int i) {
            super();
            this.$r8$classId = i;
            this.this$0 = controlsProviderLifecycleManager;
            this.subscriber = loadSubscriber;
        }

        @Override // com.android.systemui.controls.controller.ControlsProviderLifecycleManager.ServiceMethod
        public final boolean callWrapper$frameworks__base__packages__SystemUI__android_common__SystemUI_core() {
            switch (this.$r8$classId) {
                case 0:
                    ControlsProviderLifecycleManager controlsProviderLifecycleManager = this.this$0;
                    Log.d(controlsProviderLifecycleManager.TAG, "load " + controlsProviderLifecycleManager.componentName);
                    ServiceWrapper serviceWrapper = controlsProviderLifecycleManager.wrapper;
                    if (serviceWrapper != null) {
                        try {
                            serviceWrapper.service.load(this.subscriber);
                        } catch (Exception e) {
                            Log.e("ServiceWrapper", "Caught exception from ControlsProviderService", e);
                            return false;
                        }
                    }
                    break;
                default:
                    ControlsProviderLifecycleManager controlsProviderLifecycleManager2 = this.this$0;
                    Log.d(controlsProviderLifecycleManager2.TAG, "suggest " + controlsProviderLifecycleManager2.componentName);
                    ServiceWrapper serviceWrapper2 = controlsProviderLifecycleManager2.wrapper;
                    if (serviceWrapper2 != null) {
                        try {
                            serviceWrapper2.service.loadSuggested(this.subscriber);
                        } catch (Exception e2) {
                            Log.e("ServiceWrapper", "Caught exception from ControlsProviderService", e2);
                            return false;
                        }
                    }
                    break;
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class ServiceMethod {
        public ServiceMethod() {
        }

        public abstract boolean callWrapper$frameworks__base__packages__SystemUI__android_common__SystemUI_core();

        public final void run() {
            ControlsProviderLifecycleManager controlsProviderLifecycleManager = ControlsProviderLifecycleManager.this;
            if (callWrapper$frameworks__base__packages__SystemUI__android_common__SystemUI_core()) {
                return;
            }
            synchronized (controlsProviderLifecycleManager.queuedServiceMethods) {
                ((ArraySet) controlsProviderLifecycleManager.queuedServiceMethods).add(this);
            }
            DelayableExecutor delayableExecutor = controlsProviderLifecycleManager.executor;
            ControlsProviderLifecycleManager$ServiceMethod$run$1 controlsProviderLifecycleManager$ServiceMethod$run$1 = new ControlsProviderLifecycleManager$ServiceMethod$run$1(0);
            controlsProviderLifecycleManager$ServiceMethod$run$1.this$0 = controlsProviderLifecycleManager;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(controlsProviderLifecycleManager$ServiceMethod$run$1);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.controls.controller.ControlsProviderLifecycleManager$bindService$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ boolean $bind;
        public /* synthetic */ boolean $forPanel;
        public /* synthetic */ ControlsProviderLifecycleManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ControlsProviderLifecycleManager controlsProviderLifecycleManager = this.this$0;
            boolean z = this.$bind;
            boolean z2 = this.$forPanel;
            ControlsProviderLifecycleManager$serviceConnection$1 controlsProviderLifecycleManager$serviceConnection$1 = controlsProviderLifecycleManager.serviceConnection;
            String str = controlsProviderLifecycleManager.TAG;
            controlsProviderLifecycleManager.requiresBound = z;
            if (!z) {
                controlsProviderLifecycleManager.unbindAndCleanup("unbind requested");
                PackageUpdateMonitor packageUpdateMonitor = controlsProviderLifecycleManager.packageUpdateMonitor;
                if (packageUpdateMonitor.monitoring.compareAndSet(true, false)) {
                    packageUpdateMonitor.unregister();
                    return;
                }
                return;
            }
            if (controlsProviderLifecycleManager.wrapper == null) {
                Log.d(str, "Binding service " + controlsProviderLifecycleManager.intent);
                try {
                    controlsProviderLifecycleManager.lastForPanel = z2;
                    if (controlsProviderLifecycleManager$serviceConnection$1.connected.compareAndSet(false, true) ? controlsProviderLifecycleManager.context.bindServiceAsUser(controlsProviderLifecycleManager.intent, controlsProviderLifecycleManager$serviceConnection$1, z2 ? 257 : 67109121, controlsProviderLifecycleManager.user) : false) {
                        return;
                    }
                    Log.d(str, "Couldn't bind to " + controlsProviderLifecycleManager.intent);
                    if (controlsProviderLifecycleManager$serviceConnection$1.connected.compareAndSet(true, false)) {
                        controlsProviderLifecycleManager.context.unbindService(controlsProviderLifecycleManager$serviceConnection$1);
                    }
                } catch (SecurityException e) {
                    Log.e(str, "Failed to bind to service", e);
                    controlsProviderLifecycleManager$serviceConnection$1.connected.set(false);
                }
            }
        }
    }

    public final void bindService(boolean z, boolean z2) {
        DelayableExecutor delayableExecutor = this.executor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$bind = z;
        anonymousClass1.$forPanel = z2;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
    }

    public final void cancelSubscription(IControlsSubscription iControlsSubscription) {
        Log.d(this.TAG, "cancelSubscription: " + iControlsSubscription);
        if (this.wrapper != null) {
            try {
                iControlsSubscription.cancel();
            } catch (Exception e) {
                Log.e("ServiceWrapper", "Caught exception from ControlsProviderService", e);
            }
        }
    }

    public final void invokeOrQueue(ServiceMethod serviceMethod) {
        if (this.wrapper != null) {
            serviceMethod.run();
            return;
        }
        synchronized (this.queuedServiceMethods) {
            ((ArraySet) this.queuedServiceMethods).add(serviceMethod);
        }
        bindService(true, false);
    }

    public final void startSubscription(IControlsSubscription iControlsSubscription, long j) {
        Log.d(this.TAG, "startSubscription: " + iControlsSubscription);
        if (this.wrapper != null) {
            try {
                iControlsSubscription.request(j);
            } catch (Exception e) {
                Log.e("ServiceWrapper", "Caught exception from ControlsProviderService", e);
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControlsProviderLifecycleManager(");
        sb.append("component=" + this.componentName);
        sb.append(", user=" + this.user);
        sb.append(")");
        return sb.toString();
    }

    public final void unbindAndCleanup(String str) {
        String str2 = this.TAG;
        Log.d(str2, "Unbinding service " + this.intent + ". Reason: " + str);
        this.wrapper = null;
        try {
            ControlsProviderLifecycleManager$serviceConnection$1 controlsProviderLifecycleManager$serviceConnection$1 = this.serviceConnection;
            if (controlsProviderLifecycleManager$serviceConnection$1.connected.compareAndSet(true, false)) {
                this.context.unbindService(controlsProviderLifecycleManager$serviceConnection$1);
            }
        } catch (IllegalArgumentException e) {
            Log.e(str2, "Failed to unbind service", e);
        }
    }
}
