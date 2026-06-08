package com.android.systemui.controls.controller;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.UserHandle;
import android.service.controls.Control;
import android.service.controls.IControlsActionCallback;
import android.service.controls.IControlsSubscriber;
import android.service.controls.IControlsSubscription;
import android.util.ArraySet;
import android.util.Log;
import com.android.systemui.controls.controller.ControlsBindingControllerImpl.OnActionResponseRunnable;
import com.android.systemui.controls.controller.StatefulControlSubscriber;
import com.android.systemui.controls.ui.ControlKey;
import com.android.systemui.controls.ui.ControlsUiControllerImpl;
import com.android.systemui.controls.ui.ControlsUiControllerImpl$onActionResponse$1;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class ControlsBindingControllerImpl {
    public static final ControlsBindingControllerImpl$Companion$emptyCallback$1 emptyCallback = new ControlsBindingControllerImpl$Companion$emptyCallback$1();
    public final ControlsBindingControllerImpl$actionCallbackService$1 actionCallbackService = new IControlsActionCallback.Stub() { // from class: com.android.systemui.controls.controller.ControlsBindingControllerImpl$actionCallbackService$1
        public final void accept(IBinder iBinder, String str, int i) {
            ControlsBindingControllerImpl controlsBindingControllerImpl = this.this$0;
            ((ExecutorImpl) controlsBindingControllerImpl.backgroundExecutor).execute(controlsBindingControllerImpl.new OnActionResponseRunnable(iBinder, str, i));
        }
    };
    public final DelayableExecutor backgroundExecutor;
    public final Context context;
    public ControlsProviderLifecycleManager currentProvider;
    public UserHandle currentUser;
    public final Lazy lazyController;
    public LoadSubscriber loadSubscriber;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass35 packageUpdateMonitorFactory;
    public StatefulControlSubscriber statefulControlSubscriber;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class CallbackRunnable implements Runnable {
        public final ControlsProviderLifecycleManager provider;
        public final IBinder token;

        public CallbackRunnable(IBinder iBinder) {
            this.token = iBinder;
            this.provider = ControlsBindingControllerImpl.this.currentProvider;
        }

        public abstract void doRun();

        @Override // java.lang.Runnable
        public final void run() {
            ControlsProviderLifecycleManager controlsProviderLifecycleManager = this.provider;
            if (controlsProviderLifecycleManager == null) {
                Log.e("ControlsBindingControllerImpl", "No current provider set");
                return;
            }
            if (!Intrinsics.areEqual(controlsProviderLifecycleManager.user, ControlsBindingControllerImpl.this.currentUser)) {
                Log.e("ControlsBindingControllerImpl", "User " + this.provider.user + " is not current user");
                return;
            }
            if (Intrinsics.areEqual(this.token, this.provider.token)) {
                doRun();
                return;
            }
            Log.e("ControlsBindingControllerImpl", "Provider for token:" + this.token + " does not exist anymore");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LoadSubscriber extends IControlsSubscriber.Stub {
        public static final /* synthetic */ int $r8$clinit = 0;
        public Function0 _loadCancelInternal;
        public ControlsBindingController$LoadCallback callback;
        public final long requestLimit;
        public IControlsSubscription subscription;
        public final ArrayList loadedControls = new ArrayList();
        public final AtomicBoolean isTerminated = new AtomicBoolean(false);

        public LoadSubscriber(ControlsBindingController$LoadCallback controlsBindingController$LoadCallback, long j) {
            this.callback = controlsBindingController$LoadCallback;
            this.requestLimit = j;
        }

        public final void maybeTerminateAndRun(CallbackRunnable callbackRunnable) {
            if (this.isTerminated.get()) {
                return;
            }
            this._loadCancelInternal = new ControlsBindingControllerImpl$LoadSubscriber$$ExternalSyntheticLambda1();
            this.callback = ControlsBindingControllerImpl.emptyCallback;
            ControlsProviderLifecycleManager controlsProviderLifecycleManager = ControlsBindingControllerImpl.this.currentProvider;
            if (controlsProviderLifecycleManager != null) {
                ExecutorImpl.ExecutionToken executionToken = controlsProviderLifecycleManager.onLoadCanceller;
                if (executionToken != null) {
                    executionToken.run();
                }
                controlsProviderLifecycleManager.onLoadCanceller = null;
            }
            DelayableExecutor delayableExecutor = ControlsBindingControllerImpl.this.backgroundExecutor;
            ControlsBindingControllerImpl$onComponentRemoved$1 controlsBindingControllerImpl$onComponentRemoved$1 = new ControlsBindingControllerImpl$onComponentRemoved$1(1);
            controlsBindingControllerImpl$onComponentRemoved$1.this$0 = this;
            controlsBindingControllerImpl$onComponentRemoved$1.$componentName = callbackRunnable;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(controlsBindingControllerImpl$onComponentRemoved$1);
        }

        public final void onComplete(IBinder iBinder) {
            ControlsBindingControllerImpl controlsBindingControllerImpl = ControlsBindingControllerImpl.this;
            ArrayList arrayList = this.loadedControls;
            ControlsBindingController$LoadCallback controlsBindingController$LoadCallback = this.callback;
            OnLoadRunnable onLoadRunnable = new OnLoadRunnable(controlsBindingControllerImpl, iBinder, 0);
            onLoadRunnable.list = arrayList;
            onLoadRunnable.callback = controlsBindingController$LoadCallback;
            VarHandle.storeStoreFence();
            maybeTerminateAndRun(onLoadRunnable);
        }

        public final void onError(IBinder iBinder, String str) {
            ControlsBindingControllerImpl controlsBindingControllerImpl = ControlsBindingControllerImpl.this;
            ControlsBindingController$LoadCallback controlsBindingController$LoadCallback = this.callback;
            OnLoadRunnable onLoadRunnable = new OnLoadRunnable(controlsBindingControllerImpl, iBinder, 1);
            onLoadRunnable.list = str;
            onLoadRunnable.callback = controlsBindingController$LoadCallback;
            VarHandle.storeStoreFence();
            maybeTerminateAndRun(onLoadRunnable);
        }

        public final void onNext(IBinder iBinder, Control control) {
            ControlsBindingControllerImpl controlsBindingControllerImpl = ControlsBindingControllerImpl.this;
            DelayableExecutor delayableExecutor = controlsBindingControllerImpl.backgroundExecutor;
            ControlsBindingControllerImpl$LoadSubscriber$onNext$1 controlsBindingControllerImpl$LoadSubscriber$onNext$1 = new ControlsBindingControllerImpl$LoadSubscriber$onNext$1();
            controlsBindingControllerImpl$LoadSubscriber$onNext$1.this$0 = this;
            controlsBindingControllerImpl$LoadSubscriber$onNext$1.$c = control;
            controlsBindingControllerImpl$LoadSubscriber$onNext$1.this$1 = controlsBindingControllerImpl;
            controlsBindingControllerImpl$LoadSubscriber$onNext$1.$token = iBinder;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(controlsBindingControllerImpl$LoadSubscriber$onNext$1);
        }

        public final void onSubscribe(IBinder iBinder, IControlsSubscription iControlsSubscription) {
            this.subscription = iControlsSubscription;
            ControlsBindingControllerImpl controlsBindingControllerImpl = ControlsBindingControllerImpl.this;
            ControlsBindingControllerImpl$LoadSubscriber$$ExternalSyntheticLambda0 controlsBindingControllerImpl$LoadSubscriber$$ExternalSyntheticLambda0 = new ControlsBindingControllerImpl$LoadSubscriber$$ExternalSyntheticLambda0();
            controlsBindingControllerImpl$LoadSubscriber$$ExternalSyntheticLambda0.f$0 = controlsBindingControllerImpl;
            controlsBindingControllerImpl$LoadSubscriber$$ExternalSyntheticLambda0.f$1 = this;
            VarHandle.storeStoreFence();
            this._loadCancelInternal = controlsBindingControllerImpl$LoadSubscriber$$ExternalSyntheticLambda0;
            DelayableExecutor delayableExecutor = controlsBindingControllerImpl.backgroundExecutor;
            long j = this.requestLimit;
            OnSubscribeRunnable onSubscribeRunnable = controlsBindingControllerImpl.new OnSubscribeRunnable(iBinder);
            onSubscribeRunnable.subscription = iControlsSubscription;
            onSubscribeRunnable.requestLimit = j;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(onSubscribeRunnable);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class OnActionResponseRunnable extends CallbackRunnable {
        public final String controlId;
        public final int response;

        public OnActionResponseRunnable(IBinder iBinder, String str, int i) {
            super(iBinder);
            this.controlId = str;
            this.response = i;
        }

        @Override // com.android.systemui.controls.controller.ControlsBindingControllerImpl.CallbackRunnable
        public final void doRun() {
            ControlsProviderLifecycleManager controlsProviderLifecycleManager = this.provider;
            if (controlsProviderLifecycleManager != null) {
                ControlsController controlsController = (ControlsController) ControlsBindingControllerImpl.this.lazyController.get();
                ComponentName componentName = controlsProviderLifecycleManager.componentName;
                String str = this.controlId;
                int i = this.response;
                ControlsControllerImpl controlsControllerImpl = (ControlsControllerImpl) controlsController;
                if (controlsControllerImpl.confirmAvailability()) {
                    ControlsUiControllerImpl controlsUiControllerImpl = (ControlsUiControllerImpl) controlsControllerImpl.uiController;
                    controlsUiControllerImpl.getClass();
                    ControlKey controlKey = new ControlKey(componentName, str);
                    DelayableExecutor delayableExecutor = controlsUiControllerImpl.uiExecutor;
                    ControlsUiControllerImpl$onActionResponse$1 controlsUiControllerImpl$onActionResponse$1 = new ControlsUiControllerImpl$onActionResponse$1();
                    controlsUiControllerImpl$onActionResponse$1.this$0 = controlsUiControllerImpl;
                    controlsUiControllerImpl$onActionResponse$1.$key = controlKey;
                    controlsUiControllerImpl$onActionResponse$1.$response = i;
                    VarHandle.storeStoreFence();
                    ((ExecutorImpl) delayableExecutor).execute(controlsUiControllerImpl$onActionResponse$1);
                }
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class OnCancelAndLoadRunnable extends CallbackRunnable {
        public ControlsBindingController$LoadCallback callback;
        public List list;
        public IControlsSubscription subscription;

        @Override // com.android.systemui.controls.controller.ControlsBindingControllerImpl.CallbackRunnable
        public final void doRun() {
            Log.d("ControlsBindingControllerImpl", "LoadSubscription: Canceling and loading controls");
            ControlsProviderLifecycleManager controlsProviderLifecycleManager = this.provider;
            if (controlsProviderLifecycleManager != null) {
                controlsProviderLifecycleManager.cancelSubscription(this.subscription);
            }
            this.callback.accept(this.list);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class OnLoadRunnable extends CallbackRunnable {
        public final /* synthetic */ int $r8$classId;
        public ControlsBindingController$LoadCallback callback;
        public Object list;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ OnLoadRunnable(ControlsBindingControllerImpl controlsBindingControllerImpl, IBinder iBinder, int i) {
            super(iBinder);
            this.$r8$classId = i;
        }

        @Override // com.android.systemui.controls.controller.ControlsBindingControllerImpl.CallbackRunnable
        public final void doRun() {
            switch (this.$r8$classId) {
                case 0:
                    Log.d("ControlsBindingControllerImpl", "LoadSubscription: Complete and loading controls");
                    this.callback.accept((List) this.list);
                    break;
                default:
                    this.callback.error((String) this.list);
                    ControlsProviderLifecycleManager controlsProviderLifecycleManager = this.provider;
                    if (controlsProviderLifecycleManager != null) {
                        Log.e("ControlsBindingControllerImpl", "onError receive from '" + controlsProviderLifecycleManager.componentName + "': " + ((String) this.list));
                    }
                    break;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class OnSubscribeRunnable extends CallbackRunnable {
        public long requestLimit;
        public IControlsSubscription subscription;

        @Override // com.android.systemui.controls.controller.ControlsBindingControllerImpl.CallbackRunnable
        public final void doRun() {
            Log.d("ControlsBindingControllerImpl", "LoadSubscription: Starting subscription");
            ControlsProviderLifecycleManager controlsProviderLifecycleManager = this.provider;
            if (controlsProviderLifecycleManager != null) {
                controlsProviderLifecycleManager.startSubscription(this.subscription, this.requestLimit);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.android.systemui.controls.controller.ControlsBindingControllerImpl$actionCallbackService$1] */
    public ControlsBindingControllerImpl(Context context, DelayableExecutor delayableExecutor, Lazy lazy, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass35 anonymousClass35, UserTracker userTracker) {
        this.context = context;
        this.backgroundExecutor = delayableExecutor;
        this.lazyController = lazy;
        this.packageUpdateMonitorFactory = anonymousClass35;
        this.currentUser = ((UserTrackerImpl) userTracker).getUserHandle();
    }

    public ControlsProviderLifecycleManager createProviderManager$frameworks__base__packages__SystemUI__android_common__SystemUI_core(ComponentName componentName) {
        Context context = this.context;
        UserHandle userHandle = this.currentUser;
        ControlsProviderLifecycleManager controlsProviderLifecycleManager = new ControlsProviderLifecycleManager();
        controlsProviderLifecycleManager.context = context;
        controlsProviderLifecycleManager.executor = this.backgroundExecutor;
        controlsProviderLifecycleManager.actionCallbackService = this.actionCallbackService;
        controlsProviderLifecycleManager.user = userHandle;
        controlsProviderLifecycleManager.componentName = componentName;
        Binder binder = new Binder();
        controlsProviderLifecycleManager.token = binder;
        controlsProviderLifecycleManager.queuedServiceMethods = new ArraySet();
        controlsProviderLifecycleManager.TAG = "ControlsProviderLifecycleManager";
        Intent intent = new Intent("android.service.controls.ControlsProviderService");
        intent.setComponent(componentName);
        Bundle bundle = new Bundle();
        bundle.putBinder("CALLBACK_TOKEN", binder);
        intent.putExtra("CALLBACK_BUNDLE", bundle);
        controlsProviderLifecycleManager.intent = intent;
        String packageName = componentName.getPackageName();
        ControlsProviderLifecycleManager$ServiceMethod$run$1 controlsProviderLifecycleManager$ServiceMethod$run$1 = new ControlsProviderLifecycleManager$ServiceMethod$run$1(2);
        controlsProviderLifecycleManager$ServiceMethod$run$1.this$0 = controlsProviderLifecycleManager;
        VarHandle.storeStoreFence();
        controlsProviderLifecycleManager.packageUpdateMonitor = this.packageUpdateMonitorFactory.create(userHandle, packageName, controlsProviderLifecycleManager$ServiceMethod$run$1);
        ControlsProviderLifecycleManager$serviceConnection$1 controlsProviderLifecycleManager$serviceConnection$1 = new ControlsProviderLifecycleManager$serviceConnection$1();
        controlsProviderLifecycleManager$serviceConnection$1.this$0 = controlsProviderLifecycleManager;
        controlsProviderLifecycleManager$serviceConnection$1.connected = new AtomicBoolean(false);
        VarHandle.storeStoreFence();
        controlsProviderLifecycleManager.serviceConnection = controlsProviderLifecycleManager$serviceConnection$1;
        VarHandle.storeStoreFence();
        return controlsProviderLifecycleManager;
    }

    public final ControlsProviderLifecycleManager retrieveLifecycleManager(ComponentName componentName) {
        ControlsProviderLifecycleManager controlsProviderLifecycleManager = this.currentProvider;
        if (controlsProviderLifecycleManager != null) {
            if (!Intrinsics.areEqual(controlsProviderLifecycleManager != null ? controlsProviderLifecycleManager.componentName : null, componentName)) {
                unbind();
            }
        }
        ControlsProviderLifecycleManager controlsProviderLifecycleManagerCreateProviderManager$frameworks__base__packages__SystemUI__android_common__SystemUI_core = this.currentProvider;
        if (controlsProviderLifecycleManagerCreateProviderManager$frameworks__base__packages__SystemUI__android_common__SystemUI_core == null) {
            controlsProviderLifecycleManagerCreateProviderManager$frameworks__base__packages__SystemUI__android_common__SystemUI_core = createProviderManager$frameworks__base__packages__SystemUI__android_common__SystemUI_core(componentName);
        }
        this.currentProvider = controlsProviderLifecycleManagerCreateProviderManager$frameworks__base__packages__SystemUI__android_common__SystemUI_core;
        return controlsProviderLifecycleManagerCreateProviderManager$frameworks__base__packages__SystemUI__android_common__SystemUI_core;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("  ControlsBindingController:\n");
        sb.append("    currentUser=" + this.currentUser + "\n");
        sb.append("    StatefulControlSubscriber=" + this.statefulControlSubscriber);
        sb.append("    Providers=" + this.currentProvider + "\n");
        return sb.toString();
    }

    public final void unbind() {
        unsubscribe();
        this.loadSubscriber = null;
        ControlsProviderLifecycleManager controlsProviderLifecycleManager = this.currentProvider;
        if (controlsProviderLifecycleManager != null) {
            ExecutorImpl.ExecutionToken executionToken = controlsProviderLifecycleManager.onLoadCanceller;
            if (executionToken != null) {
                executionToken.run();
            }
            controlsProviderLifecycleManager.onLoadCanceller = null;
            controlsProviderLifecycleManager.bindService(false, false);
        }
        this.currentProvider = null;
    }

    public final void unsubscribe() {
        StatefulControlSubscriber statefulControlSubscriber = this.statefulControlSubscriber;
        if (statefulControlSubscriber != null && statefulControlSubscriber.subscriptionOpen) {
            DelayableExecutor delayableExecutor = statefulControlSubscriber.bgExecutor;
            StatefulControlSubscriber.AnonymousClass1 anonymousClass1 = new StatefulControlSubscriber.AnonymousClass1(1);
            anonymousClass1.$f = statefulControlSubscriber;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
        }
        this.statefulControlSubscriber = null;
    }
}
