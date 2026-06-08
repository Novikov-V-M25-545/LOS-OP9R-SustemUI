package com.android.systemui.demomode.dagger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.UserHandle;
import android.provider.Settings;
import android.util.Log;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.demomode.DemoMode;
import com.android.systemui.demomode.DemoModeAvailabilityTracker;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.GlobalSettingsImpl;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DemoModeModule_ProvideDemoModeControllerFactory implements Provider {
    /* JADX WARN: Type inference failed for: r10v4, types: [com.android.systemui.demomode.DemoModeAvailabilityTracker, com.android.systemui.demomode.DemoModeController$tracker$1] */
    public static DemoModeController provideDemoModeController(Context context, DumpManager dumpManager, GlobalSettings globalSettings, BroadcastDispatcher broadcastDispatcher) {
        final DemoModeController demoModeController = new DemoModeController();
        demoModeController.context = context;
        demoModeController.dumpManager = dumpManager;
        demoModeController.globalSettings = globalSettings;
        demoModeController.broadcastDispatcher = broadcastDispatcher;
        demoModeController.receivers = new ArrayList();
        Settings.Global.putString(((GlobalSettingsImpl) globalSettings).mContentResolver, "sysui_tuner_demo_on", String.valueOf(0));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<String> list = DemoMode.COMMANDS;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (String str : list) {
            str.getClass();
            arrayList.add((List) linkedHashMap.put(str, new ArrayList()));
        }
        demoModeController.receiverMap = linkedHashMap;
        final Context context2 = demoModeController.context;
        final GlobalSettings globalSettings2 = demoModeController.globalSettings;
        ?? r10 = new DemoModeAvailabilityTracker(context2, globalSettings2) { // from class: com.android.systemui.demomode.DemoModeController$tracker$1
            @Override // com.android.systemui.demomode.DemoModeAvailabilityTracker
            public final void onDemoModeAvailabilityChanged() {
                boolean z = this.isDemoModeAvailable;
                DemoModeController demoModeController2 = demoModeController;
                if (!demoModeController2.isInDemoMode || z) {
                    return;
                }
                GlobalSettings globalSettings3 = demoModeController2.globalSettings;
                Settings.Global.putString(((GlobalSettingsImpl) globalSettings3).mContentResolver, "sysui_tuner_demo_on", String.valueOf(0));
            }

            @Override // com.android.systemui.demomode.DemoModeAvailabilityTracker
            public final void onDemoModeFinished() {
                DemoModeController demoModeController2 = demoModeController;
                if (demoModeController2.isInDemoMode != this.isInDemoMode) {
                    demoModeController2.exitDemoMode$1();
                }
            }

            @Override // com.android.systemui.demomode.DemoModeAvailabilityTracker
            public final void onDemoModeStarted() {
                DemoModeController demoModeController2 = demoModeController;
                if (demoModeController2.isInDemoMode != this.isInDemoMode) {
                    demoModeController2.enterDemoMode();
                }
            }
        };
        demoModeController.tracker = r10;
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.demomode.DemoModeController$broadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context3, Intent intent) {
                Bundle extras;
                if ("com.android.systemui.demo".equals(intent.getAction()) && (extras = intent.getExtras()) != null) {
                    String lowerCase = StringsKt.trim(extras.getString("command", "")).toString().toLowerCase(Locale.ROOT);
                    if (lowerCase.length() == 0) {
                        return;
                    }
                    try {
                        demoModeController.dispatchDemoCommand(extras, lowerCase);
                    } catch (Throwable th) {
                        Log.w("DemoModeController", "Error running demo command, intent=" + intent + " " + th);
                    }
                }
            }
        };
        VarHandle.storeStoreFence();
        if (demoModeController.initialized) {
            throw new IllegalStateException("Already initialized");
        }
        demoModeController.initialized = true;
        demoModeController.dumpManager.registerNormalDumpable("DemoModeController", demoModeController);
        r10.startTracking();
        demoModeController.isInDemoMode = r10.isInDemoMode;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.android.systemui.demo");
        BroadcastDispatcher.registerReceiver$default(demoModeController.broadcastDispatcher, broadcastReceiver, intentFilter, null, UserHandle.ALL, 0, 20);
        return demoModeController;
    }
}
