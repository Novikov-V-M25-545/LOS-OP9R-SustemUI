package com.android.systemui.statusbar.policy;

import android.app.AlarmManager;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.Trace;
import android.os.UserHandle;
import android.provider.Settings;
import android.service.notification.ZenModeConfig;
import android.text.format.DateFormat;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.policy.ZenModeController;
import com.android.systemui.util.settings.GlobalSettings;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ZenModeControllerImpl implements ZenModeController, Dumpable {
    public final AlarmManager mAlarmManager;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public final ArrayList mCallbacks = new ArrayList();
    public final Object mCallbacksLock = new Object();
    public ZenModeConfig mConfig;
    public NotificationManager.Policy mConsolidatedNotificationPolicy;
    public final Context mContext;
    public final GlobalSettings mGlobalSettings;
    public final NotificationManager mNoMan;
    public final AnonymousClass4 mReceiver;
    public boolean mRegistered;
    public final SetupObserver mSetupObserver;
    public final UserTracker.Callback mUserChangedCallback;
    public int mUserId;
    public volatile int mZenMode;
    public long mZenUpdateTime;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.ZenModeControllerImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements UserTracker.Callback {
        public /* synthetic */ ZenModeControllerImpl this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            ZenModeControllerImpl zenModeControllerImpl = this.this$0;
            AnonymousClass4 anonymousClass4 = zenModeControllerImpl.mReceiver;
            BroadcastDispatcher broadcastDispatcher = zenModeControllerImpl.mBroadcastDispatcher;
            zenModeControllerImpl.mUserId = i;
            if (zenModeControllerImpl.mRegistered) {
                broadcastDispatcher.unregisterReceiver(anonymousClass4);
            }
            broadcastDispatcher.registerReceiver(anonymousClass4, new IntentFilter("android.app.action.NEXT_ALARM_CLOCK_CHANGED"), null, UserHandle.of(zenModeControllerImpl.mUserId));
            zenModeControllerImpl.mRegistered = true;
            zenModeControllerImpl.mSetupObserver.register();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SetupObserver extends ContentObserver {
        public boolean mRegistered;
        public final ContentResolver mResolver;

        public SetupObserver(Handler handler) {
            super(handler);
            this.mResolver = ZenModeControllerImpl.this.mContext.getContentResolver();
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            if (Settings.Global.getUriFor("device_provisioned").equals(uri) || Settings.Secure.getUriFor("user_setup_complete").equals(uri)) {
                ZenModeControllerImpl zenModeControllerImpl = ZenModeControllerImpl.this;
                zenModeControllerImpl.isZenAvailable();
                ZenModeControllerImpl$$ExternalSyntheticLambda2 zenModeControllerImpl$$ExternalSyntheticLambda2 = new ZenModeControllerImpl$$ExternalSyntheticLambda2(0);
                VarHandle.storeStoreFence();
                zenModeControllerImpl.fireSafeChange(zenModeControllerImpl$$ExternalSyntheticLambda2);
            }
        }

        public final void register() {
            if (this.mRegistered) {
                this.mResolver.unregisterContentObserver(this);
            }
            this.mResolver.registerContentObserver(Settings.Global.getUriFor("device_provisioned"), false, this);
            this.mResolver.registerContentObserver(Settings.Secure.getUriFor("user_setup_complete"), false, this, ZenModeControllerImpl.this.mUserId);
            this.mRegistered = true;
            ZenModeControllerImpl zenModeControllerImpl = ZenModeControllerImpl.this;
            zenModeControllerImpl.isZenAvailable();
            ZenModeControllerImpl$$ExternalSyntheticLambda2 zenModeControllerImpl$$ExternalSyntheticLambda2 = new ZenModeControllerImpl$$ExternalSyntheticLambda2(0);
            VarHandle.storeStoreFence();
            zenModeControllerImpl.fireSafeChange(zenModeControllerImpl$$ExternalSyntheticLambda2);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.android.systemui.statusbar.policy.ZenModeControllerImpl$4] */
    public ZenModeControllerImpl(Context context, Handler handler, BroadcastDispatcher broadcastDispatcher, DumpManager dumpManager, GlobalSettings globalSettings, UserTracker userTracker) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass1;
        this.mReceiver = new BroadcastReceiver() { // from class: com.android.systemui.statusbar.policy.ZenModeControllerImpl.4
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                if ("android.app.action.NEXT_ALARM_CLOCK_CHANGED".equals(intent.getAction())) {
                    ZenModeControllerImpl zenModeControllerImpl = ZenModeControllerImpl.this;
                    zenModeControllerImpl.getClass();
                    zenModeControllerImpl.fireSafeChange(new ZenModeControllerImpl$$ExternalSyntheticLambda2(1));
                }
            }
        };
        this.mContext = context;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mGlobalSettings = globalSettings;
        final int i = 0;
        ContentObserver contentObserver = new ContentObserver(this, handler) { // from class: com.android.systemui.statusbar.policy.ZenModeControllerImpl.2
            public final /* synthetic */ ZenModeControllerImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i) {
                    case 0:
                        int i2 = this.this$0.mGlobalSettings.getInt(0, "zen_mode");
                        ExifInterface$$ExternalSyntheticOutline0.m(i2, "Zen mode setting changed to ", "ZenModeController");
                        this.this$0.updateZenMode(i2);
                        ZenModeControllerImpl zenModeControllerImpl = this.this$0;
                        ZenModeControllerImpl$$ExternalSyntheticLambda2 zenModeControllerImpl$$ExternalSyntheticLambda2 = new ZenModeControllerImpl$$ExternalSyntheticLambda2(2);
                        VarHandle.storeStoreFence();
                        zenModeControllerImpl.fireSafeChange(zenModeControllerImpl$$ExternalSyntheticLambda2);
                        return;
                    default:
                        try {
                            Trace.beginSection("updateZenModeConfig");
                            this.this$0.updateZenModeConfig();
                            return;
                        } finally {
                            Trace.endSection();
                        }
                }
            }
        };
        final int i2 = 1;
        ContentObserver contentObserver2 = new ContentObserver(this, handler) { // from class: com.android.systemui.statusbar.policy.ZenModeControllerImpl.2
            public final /* synthetic */ ZenModeControllerImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i2) {
                    case 0:
                        int i22 = this.this$0.mGlobalSettings.getInt(0, "zen_mode");
                        ExifInterface$$ExternalSyntheticOutline0.m(i22, "Zen mode setting changed to ", "ZenModeController");
                        this.this$0.updateZenMode(i22);
                        ZenModeControllerImpl zenModeControllerImpl = this.this$0;
                        ZenModeControllerImpl$$ExternalSyntheticLambda2 zenModeControllerImpl$$ExternalSyntheticLambda2 = new ZenModeControllerImpl$$ExternalSyntheticLambda2(2);
                        VarHandle.storeStoreFence();
                        zenModeControllerImpl.fireSafeChange(zenModeControllerImpl$$ExternalSyntheticLambda2);
                        return;
                    default:
                        try {
                            Trace.beginSection("updateZenModeConfig");
                            this.this$0.updateZenModeConfig();
                            return;
                        } finally {
                            Trace.endSection();
                        }
                }
            }
        };
        this.mNoMan = (NotificationManager) context.getSystemService("notification");
        globalSettings.registerContentObserverAsync("zen_mode", contentObserver);
        globalSettings.registerContentObserverAsync("zen_mode_config_etag", contentObserver2);
        updateZenMode(globalSettings.getInt(0, "zen_mode"));
        updateZenModeConfig();
        updateConsolidatedNotificationPolicy();
        this.mAlarmManager = (AlarmManager) context.getSystemService("alarm");
        SetupObserver setupObserver = new SetupObserver(handler);
        this.mSetupObserver = setupObserver;
        setupObserver.register();
        UserTrackerImpl userTrackerImpl = (UserTrackerImpl) userTracker;
        userTrackerImpl.addCallback(anonymousClass1, new HandlerExecutor(handler));
        anonymousClass1.onUserChanged(userTrackerImpl.getUserId(), context);
        dumpManager.registerDumpable("ZenModeControllerImpl", this);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        ZenModeController.Callback callback = (ZenModeController.Callback) obj;
        synchronized (this.mCallbacksLock) {
            Log.d("ZenModeController", "Added callback " + callback.getClass());
            this.mCallbacks.add(callback);
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(printWriter, "ZenModeControllerImpl:", "  mZenMode="), this.mZenMode, printWriter, "  mConfig=");
        sbM.append(this.mConfig);
        printWriter.println(sbM.toString());
        printWriter.println("  mConsolidatedNotificationPolicy=" + this.mConsolidatedNotificationPolicy);
        printWriter.println("  mZenUpdateTime=" + ((Object) DateFormat.format("MM-dd HH:mm:ss", this.mZenUpdateTime)));
    }

    public void fireConfigChanged(ZenModeConfig zenModeConfig) {
        ZenModeControllerImpl$$ExternalSyntheticLambda0 zenModeControllerImpl$$ExternalSyntheticLambda0 = new ZenModeControllerImpl$$ExternalSyntheticLambda0(0);
        zenModeControllerImpl$$ExternalSyntheticLambda0.f$0 = zenModeConfig;
        VarHandle.storeStoreFence();
        fireSafeChange(zenModeControllerImpl$$ExternalSyntheticLambda0);
    }

    public final void fireSafeChange(Consumer consumer) {
        ArrayList arrayList;
        synchronized (this.mCallbacksLock) {
            arrayList = new ArrayList(this.mCallbacks);
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            consumer.accept((ZenModeController.Callback) arrayList.get(i));
        }
    }

    public final boolean isZenAvailable() {
        SetupObserver setupObserver = this.mSetupObserver;
        return (Settings.Global.getInt(setupObserver.mResolver, "device_provisioned", 0) == 0 || Settings.Secure.getIntForUser(setupObserver.mResolver, "user_setup_complete", 0, ZenModeControllerImpl.this.mUserId) == 0) ? false : true;
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        ZenModeController.Callback callback = (ZenModeController.Callback) obj;
        synchronized (this.mCallbacksLock) {
            Log.d("ZenModeController", "Removed callback " + callback.getClass());
            this.mCallbacks.remove(callback);
        }
    }

    public void updateConsolidatedNotificationPolicy() {
        NotificationManager.Policy consolidatedNotificationPolicy = this.mNoMan.getConsolidatedNotificationPolicy();
        if (Objects.equals(consolidatedNotificationPolicy, this.mConsolidatedNotificationPolicy)) {
            return;
        }
        this.mConsolidatedNotificationPolicy = consolidatedNotificationPolicy;
        ZenModeControllerImpl$$ExternalSyntheticLambda0 zenModeControllerImpl$$ExternalSyntheticLambda0 = new ZenModeControllerImpl$$ExternalSyntheticLambda0(1);
        zenModeControllerImpl$$ExternalSyntheticLambda0.f$0 = consolidatedNotificationPolicy;
        VarHandle.storeStoreFence();
        fireSafeChange(zenModeControllerImpl$$ExternalSyntheticLambda0);
    }

    public void updateZenMode(int i) {
        this.mZenMode = i;
        this.mZenUpdateTime = System.currentTimeMillis();
    }

    public void updateZenModeConfig() {
        ZenModeConfig zenModeConfig = this.mNoMan.getZenModeConfig();
        if (Objects.equals(zenModeConfig, this.mConfig)) {
            return;
        }
        this.mConfig = zenModeConfig;
        this.mZenUpdateTime = System.currentTimeMillis();
        fireConfigChanged(zenModeConfig);
        NotificationManager.Policy consolidatedNotificationPolicy = this.mNoMan.getConsolidatedNotificationPolicy();
        if (Objects.equals(consolidatedNotificationPolicy, this.mConsolidatedNotificationPolicy)) {
            return;
        }
        this.mConsolidatedNotificationPolicy = consolidatedNotificationPolicy;
        ZenModeControllerImpl$$ExternalSyntheticLambda0 zenModeControllerImpl$$ExternalSyntheticLambda0 = new ZenModeControllerImpl$$ExternalSyntheticLambda0(1);
        zenModeControllerImpl$$ExternalSyntheticLambda0.f$0 = consolidatedNotificationPolicy;
        VarHandle.storeStoreFence();
        fireSafeChange(zenModeControllerImpl$$ExternalSyntheticLambda0);
    }
}
