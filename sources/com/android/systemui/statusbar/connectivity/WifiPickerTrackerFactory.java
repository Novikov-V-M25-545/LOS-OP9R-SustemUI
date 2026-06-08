package com.android.systemui.statusbar.connectivity;

import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.UserManager;
import android.util.ArraySet;
import androidx.lifecycle.Lifecycle;
import com.android.systemui.util.concurrency.ThreadFactoryImpl;
import com.android.systemui.util.time.SystemClock;
import com.android.wifitrackerlib.WifiPickerTracker;
import com.android.wifitrackerlib.WifiTrackerInjector;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.time.ZoneOffset;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WifiPickerTrackerFactory {
    public final Context applicationContext;
    public final WifiPickerTrackerFactory$clock$1 clock;
    public final ConnectivityManager connectivityManager;
    public final Handler mainHandler;
    public final SystemClock systemClock;
    public final ThreadFactoryImpl threadFactory;
    public final WifiManager wifiManager;

    public WifiPickerTrackerFactory(Context context, WifiManager wifiManager, ConnectivityManager connectivityManager, SystemClock systemClock, Handler handler, ThreadFactoryImpl threadFactoryImpl) {
        this.applicationContext = context;
        this.wifiManager = wifiManager;
        this.connectivityManager = connectivityManager;
        this.systemClock = systemClock;
        this.mainHandler = handler;
        this.threadFactory = threadFactoryImpl;
        ZoneOffset zoneOffset = ZoneOffset.UTC;
        this.clock = new WifiPickerTrackerFactory$clock$1(this);
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [com.android.systemui.statusbar.connectivity.WifiPickerTrackerFactory$clock$1, java.time.Clock] */
    public final WifiPickerTracker create(Lifecycle lifecycle, WifiPickerTracker.WifiPickerTrackerCallback wifiPickerTrackerCallback, String str) {
        WifiManager wifiManager = this.wifiManager;
        if (wifiManager == null) {
            return null;
        }
        Context context = this.applicationContext;
        ConnectivityManager connectivityManager = this.connectivityManager;
        Handler handler = this.mainHandler;
        HandlerThread handlerThread = new HandlerThread("WifiPickerTracker-".concat(str));
        handlerThread.start();
        Handler handler2 = new Handler(handlerThread.getLooper());
        ?? r8 = this.clock;
        WifiTrackerInjector wifiTrackerInjector = new WifiTrackerInjector();
        wifiTrackerInjector.mCachedWifiState = 1;
        wifiTrackerInjector.mCachedWifiManagerVerboseLoggingValue = false;
        wifiTrackerInjector.mIsVerboseLoggingDisabledByClient = false;
        wifiTrackerInjector.mContext = context;
        wifiTrackerInjector.mClock = r8;
        wifiTrackerInjector.mConnectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
        wifiTrackerInjector.mIsDemoMode = UserManager.isDeviceInDemoMode(context);
        wifiTrackerInjector.mUserManager = (UserManager) context.getSystemService(UserManager.class);
        wifiTrackerInjector.mDevicePolicyManager = (DevicePolicyManager) context.getSystemService(DevicePolicyManager.class);
        wifiTrackerInjector.mNoAttributionAnnotationPackages = new ArraySet();
        for (String str2 : context.getString(R.string.wifitrackerlib_no_attribution_annotation_packages).split(",")) {
            ((ArraySet) wifiTrackerInjector.mNoAttributionAnnotationPackages).add(str2);
        }
        wifiTrackerInjector.mIsVerboseLoggingEnabledForUserdebug = context.getResources().getBoolean(R.bool.wifitrackerlib_enable_verbose_logging_for_userdebug) && Build.TYPE.equals("userdebug");
        VarHandle.storeStoreFence();
        return new WifiPickerTracker(wifiTrackerInjector, lifecycle, context, wifiManager, connectivityManager, handler, handler2, r8, 15000L, 10000L, wifiPickerTrackerCallback);
    }
}
