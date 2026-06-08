package com.android.systemui.classifier;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.classifier.FalsingCollectorImpl;
import com.android.systemui.dock.DockManager;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.sensors.ProximitySensor;
import com.android.systemui.util.time.SystemClock;
import dagger.Lazy;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class FalsingCollectorImpl_Factory implements Provider {
    public static FalsingCollectorImpl newInstance(FalsingDataProvider falsingDataProvider, FalsingManager falsingManager, KeyguardUpdateMonitor keyguardUpdateMonitor, HistoryTracker historyTracker, ProximitySensor proximitySensor, StatusBarStateController statusBarStateController, KeyguardStateController keyguardStateController, Lazy lazy, BatteryController batteryController, DockManager dockManager, DelayableExecutor delayableExecutor, JavaAdapter javaAdapter, SystemClock systemClock, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6) {
        FalsingCollectorImpl falsingCollectorImpl = new FalsingCollectorImpl();
        falsingCollectorImpl.mAcceptedKeycodes = new HashSet(Arrays.asList(66, 111, 59, 60, 62));
        FalsingCollectorImpl$$ExternalSyntheticLambda1 falsingCollectorImpl$$ExternalSyntheticLambda1 = new FalsingCollectorImpl$$ExternalSyntheticLambda1();
        falsingCollectorImpl$$ExternalSyntheticLambda1.f$0 = falsingCollectorImpl;
        VarHandle.storeStoreFence();
        falsingCollectorImpl.mSensorEventListener = falsingCollectorImpl$$ExternalSyntheticLambda1;
        FalsingCollectorImpl.AnonymousClass1 anonymousClass1 = new FalsingCollectorImpl.AnonymousClass1();
        anonymousClass1.this$0 = falsingCollectorImpl;
        VarHandle.storeStoreFence();
        falsingCollectorImpl.mStatusBarStateListener = anonymousClass1;
        FalsingCollectorImpl.AnonymousClass2 anonymousClass2 = new FalsingCollectorImpl.AnonymousClass2();
        anonymousClass2.this$0 = falsingCollectorImpl;
        VarHandle.storeStoreFence();
        falsingCollectorImpl.mKeyguardStateControllerCallback = anonymousClass2;
        FalsingCollectorImpl.AnonymousClass3 anonymousClass3 = new FalsingCollectorImpl.AnonymousClass3();
        anonymousClass3.this$0 = falsingCollectorImpl;
        VarHandle.storeStoreFence();
        falsingCollectorImpl.mKeyguardUpdateCallback = anonymousClass3;
        FalsingCollectorImpl.AnonymousClass4 anonymousClass4 = new FalsingCollectorImpl.AnonymousClass4();
        anonymousClass4.this$0 = falsingCollectorImpl;
        VarHandle.storeStoreFence();
        falsingCollectorImpl.mBatteryListener = anonymousClass4;
        falsingCollectorImpl.mDockEventListener = new FalsingCollectorImpl.AnonymousClass5();
        falsingCollectorImpl.mFalsingDataProvider = falsingDataProvider;
        falsingCollectorImpl.mFalsingManager = falsingManager;
        falsingCollectorImpl.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        falsingCollectorImpl.mHistoryTracker = historyTracker;
        falsingCollectorImpl.mProximitySensor = proximitySensor;
        falsingCollectorImpl.mStatusBarStateController = statusBarStateController;
        falsingCollectorImpl.mKeyguardStateController = keyguardStateController;
        falsingCollectorImpl.mShadeInteractorLazy = lazy;
        falsingCollectorImpl.mBatteryController = batteryController;
        falsingCollectorImpl.mDockManager = dockManager;
        falsingCollectorImpl.mMainExecutor = delayableExecutor;
        falsingCollectorImpl.mJavaAdapter = javaAdapter;
        falsingCollectorImpl.mSystemClock = systemClock;
        falsingCollectorImpl.mUserInteractor = lazy2;
        falsingCollectorImpl.mCommunalInteractorLazy = lazy3;
        falsingCollectorImpl.mCommunalSceneInteractorLazy = lazy4;
        VarHandle.storeStoreFence();
        return falsingCollectorImpl;
    }
}
