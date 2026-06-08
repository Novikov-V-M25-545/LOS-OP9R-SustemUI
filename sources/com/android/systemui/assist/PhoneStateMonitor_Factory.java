package com.android.systemui.assist;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.android.systemui.BootCompleteCacheImpl;
import com.android.systemui.assist.PhoneStateMonitor;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import dagger.Lazy;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class PhoneStateMonitor_Factory implements Provider {
    public static PhoneStateMonitor newInstance(Context context, BroadcastDispatcher broadcastDispatcher, Lazy lazy, BootCompleteCacheImpl bootCompleteCacheImpl, StatusBarStateController statusBarStateController) {
        ComponentName componentName;
        PhoneStateMonitor phoneStateMonitor = new PhoneStateMonitor();
        phoneStateMonitor.mContext = context;
        phoneStateMonitor.mCentralSurfacesOptionalLazy = lazy;
        phoneStateMonitor.mStatusBarStateController = statusBarStateController;
        phoneStateMonitor.mDefaultHome = PhoneStateMonitor.getCurrentDefaultHome();
        PhoneStateMonitor$$ExternalSyntheticLambda0 phoneStateMonitor$$ExternalSyntheticLambda0 = new PhoneStateMonitor$$ExternalSyntheticLambda0();
        phoneStateMonitor$$ExternalSyntheticLambda0.f$0 = phoneStateMonitor;
        VarHandle.storeStoreFence();
        if (!bootCompleteCacheImpl.bootComplete.get()) {
            synchronized (bootCompleteCacheImpl.listeners) {
                if (!bootCompleteCacheImpl.bootComplete.get()) {
                    bootCompleteCacheImpl.listeners.add(new WeakReference(phoneStateMonitor$$ExternalSyntheticLambda0));
                }
            }
        }
        IntentFilter intentFilter = new IntentFilter();
        String[] strArr = PhoneStateMonitor.DEFAULT_HOME_CHANGE_ACTIONS;
        boolean zEquals = false;
        for (int i = 0; i < 4; i++) {
            intentFilter.addAction(strArr[i]);
        }
        broadcastDispatcher.registerReceiver(new BroadcastReceiver() { // from class: com.android.systemui.assist.PhoneStateMonitor.1
            public AnonymousClass1() {
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                PhoneStateMonitor.this.mDefaultHome = PhoneStateMonitor.getCurrentDefaultHome();
            }
        }, intentFilter);
        ActivityManager.RunningTaskInfo runningTask = ActivityManagerWrapper.sInstance.getRunningTask();
        if (runningTask != null && (componentName = runningTask.topActivity) != null) {
            zEquals = componentName.equals(phoneStateMonitor.mDefaultHome);
        }
        phoneStateMonitor.mLauncherShowing = zEquals;
        TaskStackChangeListeners taskStackChangeListeners = TaskStackChangeListeners.INSTANCE;
        PhoneStateMonitor.AnonymousClass2 anonymousClass2 = new PhoneStateMonitor.AnonymousClass2();
        anonymousClass2.this$0 = phoneStateMonitor;
        VarHandle.storeStoreFence();
        taskStackChangeListeners.registerTaskStackListener(anonymousClass2);
        VarHandle.storeStoreFence();
        return phoneStateMonitor;
    }
}
