package com.android.systemui.statusbar.lockscreen;

import android.app.smartspace.SmartspaceAction;
import android.app.smartspace.SmartspaceSession;
import android.app.smartspace.SmartspaceTarget;
import android.content.Intent;
import android.os.Bundle;
import android.os.UserHandle;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticLambda21;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.plugins.keyguard.data.model.WeatherData;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LockscreenSmartspaceController$sessionListener$1 implements SmartspaceSession.OnTargetsAvailableListener {
    public /* synthetic */ LockscreenSmartspaceController this$0;

    public final void onTargetsAvailable(List list) {
        WeatherData weatherDataFromBundle;
        Object next;
        Bundle extras;
        this.this$0.execution.assertIsMainThread();
        BcSmartspaceDataPlugin bcSmartspaceDataPlugin = this.this$0.weatherPlugin;
        if (bcSmartspaceDataPlugin != null) {
            bcSmartspaceDataPlugin.onTargetsAvailable(list);
        }
        ((SystemClockImpl) this.this$0.systemClock).getClass();
        Instant instantOfEpochMilli = Instant.ofEpochMilli(System.currentTimeMillis());
        Iterator it = list.iterator();
        while (true) {
            weatherDataFromBundle = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            SmartspaceTarget smartspaceTarget = (SmartspaceTarget) next;
            if (smartspaceTarget.getFeatureType() == 1 && instantOfEpochMilli.isAfter(Instant.ofEpochMilli(smartspaceTarget.getCreationTimeMillis())) && instantOfEpochMilli.isBefore(Instant.ofEpochMilli(smartspaceTarget.getExpiryTimeMillis()))) {
                break;
            }
        }
        SmartspaceTarget smartspaceTarget2 = (SmartspaceTarget) next;
        if (smartspaceTarget2 != null) {
            SmartspaceAction headerAction = smartspaceTarget2.getHeaderAction();
            Intent intent = headerAction != null ? headerAction.getIntent() : null;
            SmartspaceAction baseAction = smartspaceTarget2.getBaseAction();
            if (baseAction != null && (extras = baseAction.getExtras()) != null) {
                LockscreenSmartspaceController lockscreenSmartspaceController = this.this$0;
                WeatherData.Companion companion = WeatherData.Companion;
                LockscreenSmartspaceController$sessionListener$1$$ExternalSyntheticLambda0 lockscreenSmartspaceController$sessionListener$1$$ExternalSyntheticLambda0 = new LockscreenSmartspaceController$sessionListener$1$$ExternalSyntheticLambda0();
                lockscreenSmartspaceController$sessionListener$1$$ExternalSyntheticLambda0.f$0 = lockscreenSmartspaceController;
                lockscreenSmartspaceController$sessionListener$1$$ExternalSyntheticLambda0.f$1 = intent;
                VarHandle.storeStoreFence();
                weatherDataFromBundle = companion.fromBundle(extras, lockscreenSmartspaceController$sessionListener$1$$ExternalSyntheticLambda0);
            }
            if (weatherDataFromBundle != null) {
                KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0.keyguardUpdateMonitor;
                KeyguardUpdateMonitor.AnonymousClass13 anonymousClass13 = keyguardUpdateMonitor.mHandler;
                KeyguardUpdateMonitor$$ExternalSyntheticLambda21 keyguardUpdateMonitor$$ExternalSyntheticLambda21 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda21(2);
                keyguardUpdateMonitor$$ExternalSyntheticLambda21.f$0 = keyguardUpdateMonitor;
                keyguardUpdateMonitor$$ExternalSyntheticLambda21.f$1 = weatherDataFromBundle;
                VarHandle.storeStoreFence();
                anonymousClass13.post(keyguardUpdateMonitor$$ExternalSyntheticLambda21);
            }
        }
        LockscreenSmartspaceController lockscreenSmartspaceController2 = this.this$0;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            SmartspaceTarget smartspaceTarget3 = (SmartspaceTarget) obj;
            UserTracker userTracker = lockscreenSmartspaceController2.userTracker;
            if (!lockscreenSmartspaceController2.isDateWeatherDecoupled || smartspaceTarget3.getFeatureType() != 1) {
                if (lockscreenSmartspaceController2.showNotifications) {
                    UserHandle userHandle = smartspaceTarget3.getUserHandle();
                    UserTrackerImpl userTrackerImpl = (UserTrackerImpl) userTracker;
                    if (Intrinsics.areEqual(userHandle, userTrackerImpl.getUserHandle())) {
                        if (!smartspaceTarget3.isSensitive() || lockscreenSmartspaceController2.showSensitiveContentForCurrentUser) {
                            arrayList.add(obj);
                        }
                    } else if (Intrinsics.areEqual(userHandle, lockscreenSmartspaceController2.managedUserHandle) && userTrackerImpl.getUserHandle().getIdentifier() == 0 && (!smartspaceTarget3.isSensitive() || lockscreenSmartspaceController2.showSensitiveContentForManagedUser)) {
                        arrayList.add(obj);
                    }
                } else if (smartspaceTarget3.getFeatureType() == 1) {
                    arrayList.add(obj);
                }
            }
        }
        LockscreenSmartspaceController lockscreenSmartspaceController3 = this.this$0;
        synchronized (lockscreenSmartspaceController3.recentSmartspaceData) {
            ((LinkedList) lockscreenSmartspaceController3.recentSmartspaceData).offerLast(arrayList);
            if (((LinkedList) lockscreenSmartspaceController3.recentSmartspaceData).size() > 5) {
                ((LinkedList) lockscreenSmartspaceController3.recentSmartspaceData).pollFirst();
            }
        }
        BcSmartspaceDataPlugin bcSmartspaceDataPlugin2 = this.this$0.plugin;
        if (bcSmartspaceDataPlugin2 != null) {
            bcSmartspaceDataPlugin2.onTargetsAvailable(arrayList);
        }
    }
}
