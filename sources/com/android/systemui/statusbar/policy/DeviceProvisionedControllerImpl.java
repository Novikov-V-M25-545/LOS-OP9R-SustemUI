package com.android.systemui.statusbar.policy;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.provider.Settings;
import android.util.ArraySet;
import android.util.SparseBooleanArray;
import com.android.keyguard.ActiveUnlockConfig$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SecureSettingsImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceProvisionedControllerImpl implements DeviceProvisionedController, DeviceProvisionedController.DeviceProvisionedListener, Dumpable {
    public final HandlerExecutor backgroundExecutor;
    public final AtomicBoolean deviceProvisioned;
    public final Uri deviceProvisionedUri = Settings.Global.getUriFor("device_provisioned");
    public final DumpManager dumpManager;
    public final GlobalSettings globalSettings;
    public final AtomicBoolean initted;
    public final ArraySet listeners;
    public final Object lock;
    public final Executor mainExecutor;
    public final DeviceProvisionedControllerImpl$observer$1 observer;
    public final SecureSettings secureSettings;
    public final DeviceProvisionedControllerImpl$userChangedCallback$1 userChangedCallback;
    public final SparseBooleanArray userSetupComplete;
    public final Uri userSetupUri;
    public final UserTracker userTracker;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl$dispatchChange$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Function1 $callback;
        public /* synthetic */ ArrayList $listenersCopy;

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.$listenersCopy;
            Function1 function1 = this.$callback;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                function1.invoke(obj);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl$onDeviceProvisionedChanged$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class C08001 extends FunctionReferenceImpl implements Function1 {
        public static final C08001 INSTANCE = new C08001();

        public C08001() {
            super(1, DeviceProvisionedController.DeviceProvisionedListener.class, "onDeviceProvisionedChanged", "onDeviceProvisionedChanged()V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((DeviceProvisionedController.DeviceProvisionedListener) obj).onDeviceProvisionedChanged();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl$onUserSetupChanged$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class C08011 extends FunctionReferenceImpl implements Function1 {
        public static final C08011 INSTANCE = new C08011();

        public C08011() {
            super(1, DeviceProvisionedController.DeviceProvisionedListener.class, "onUserSetupChanged", "onUserSetupChanged()V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((DeviceProvisionedController.DeviceProvisionedListener) obj).onUserSetupChanged();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl$onUserSwitched$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class C08021 extends FunctionReferenceImpl implements Function1 {
        public static final C08021 INSTANCE = new C08021();

        public C08021() {
            super(1, DeviceProvisionedController.DeviceProvisionedListener.class, "onUserSwitched", "onUserSwitched()V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((DeviceProvisionedController.DeviceProvisionedListener) obj).onUserSwitched();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl$observer$1] */
    public DeviceProvisionedControllerImpl(SecureSettings secureSettings, GlobalSettings globalSettings, UserTracker userTracker, DumpManager dumpManager, final Handler handler, Executor executor) {
        this.secureSettings = secureSettings;
        this.globalSettings = globalSettings;
        this.userTracker = userTracker;
        this.dumpManager = dumpManager;
        this.mainExecutor = executor;
        ((SecureSettingsImpl) secureSettings).getClass();
        this.userSetupUri = Settings.Secure.getUriFor("user_setup_complete");
        this.deviceProvisioned = new AtomicBoolean(false);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.userSetupComplete = sparseBooleanArray;
        this.listeners = new ArraySet();
        this.lock = new Object();
        this.backgroundExecutor = new HandlerExecutor(handler);
        this.initted = new AtomicBoolean(false);
        this.observer = new ContentObserver(handler) { // from class: com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl$observer$1
            public final void onChange(boolean z, Collection collection, int i, int i2) {
                boolean zContains = collection.contains(this.this$0.deviceProvisionedUri);
                if (!collection.contains(this.this$0.userSetupUri)) {
                    i2 = -2;
                }
                this.this$0.updateValues(i2, zContains);
                if (zContains) {
                    this.this$0.onDeviceProvisionedChanged();
                }
                if (i2 != -2) {
                    this.this$0.onUserSetupChanged();
                }
            }
        };
        DeviceProvisionedControllerImpl$userChangedCallback$1 deviceProvisionedControllerImpl$userChangedCallback$1 = new DeviceProvisionedControllerImpl$userChangedCallback$1();
        deviceProvisionedControllerImpl$userChangedCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userChangedCallback = deviceProvisionedControllerImpl$userChangedCallback$1;
        sparseBooleanArray.put(((UserTrackerImpl) userTracker).getUserId(), false);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        DeviceProvisionedController.DeviceProvisionedListener deviceProvisionedListener = (DeviceProvisionedController.DeviceProvisionedListener) obj;
        synchronized (this.lock) {
            this.listeners.add(deviceProvisionedListener);
        }
    }

    public final void dispatchChange(Function1 function1) {
        ArrayList arrayList;
        synchronized (this.lock) {
            arrayList = new ArrayList(this.listeners);
        }
        Executor executor = this.mainExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$listenersCopy = arrayList;
        anonymousClass1.$callback = function1;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "Device provisioned: ", this.deviceProvisioned.get());
        synchronized (this.lock) {
            printWriter.println("User setup complete: " + this.userSetupComplete);
            printWriter.println("Listeners: " + this.listeners);
        }
    }

    public final boolean isCurrentUserSetup() {
        return isUserSetup(((UserTrackerImpl) this.userTracker).getUserId());
    }

    public final boolean isUserSetup(int i) {
        int iIndexOfKey;
        boolean z;
        synchronized (this.lock) {
            iIndexOfKey = this.userSetupComplete.indexOfKey(i);
        }
        if (iIndexOfKey >= 0) {
            synchronized (this.lock) {
                z = this.userSetupComplete.get(i, false);
            }
            return z;
        }
        boolean z2 = this.secureSettings.getIntForUser(0, "user_setup_complete", i) != 0;
        synchronized (this.lock) {
            this.userSetupComplete.put(i, z2);
        }
        return z2;
    }

    @Override // com.android.systemui.statusbar.policy.DeviceProvisionedController.DeviceProvisionedListener
    public final void onDeviceProvisionedChanged() {
        dispatchChange(C08001.INSTANCE);
    }

    @Override // com.android.systemui.statusbar.policy.DeviceProvisionedController.DeviceProvisionedListener
    public final void onUserSetupChanged() {
        dispatchChange(C08011.INSTANCE);
    }

    @Override // com.android.systemui.statusbar.policy.DeviceProvisionedController.DeviceProvisionedListener
    public final void onUserSwitched() {
        dispatchChange(C08021.INSTANCE);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        DeviceProvisionedController.DeviceProvisionedListener deviceProvisionedListener = (DeviceProvisionedController.DeviceProvisionedListener) obj;
        synchronized (this.lock) {
            this.listeners.remove(deviceProvisionedListener);
        }
    }

    public final void updateValues(int i, boolean z) {
        boolean z2 = true;
        if (z) {
            this.deviceProvisioned.set(this.globalSettings.getInt(0, "device_provisioned") != 0);
        }
        synchronized (this.lock) {
            try {
                if (i == -1) {
                    int size = this.userSetupComplete.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        int iKeyAt = this.userSetupComplete.keyAt(i2);
                        this.userSetupComplete.put(iKeyAt, this.secureSettings.getIntForUser(0, "user_setup_complete", iKeyAt) != 0);
                    }
                } else if (i != -2) {
                    if (this.secureSettings.getIntForUser(0, "user_setup_complete", i) == 0) {
                        z2 = false;
                    }
                    this.userSetupComplete.put(i, z2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
