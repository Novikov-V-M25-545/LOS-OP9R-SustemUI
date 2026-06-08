package com.android.wifitrackerlib;

import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.UserManager;
import com.android.systemui.statusbar.connectivity.WifiPickerTrackerFactory$clock$1;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WifiTrackerInjector {
    public volatile boolean mCachedWifiManagerVerboseLoggingValue;
    public volatile int mCachedWifiState;
    public WifiPickerTrackerFactory$clock$1 mClock;
    public ConnectivityManager mConnectivityManager;
    public Context mContext;
    public DevicePolicyManager mDevicePolicyManager;
    public boolean mIsDemoMode;
    public volatile boolean mIsVerboseLoggingDisabledByClient;
    public volatile boolean mIsVerboseLoggingEnabledForUserdebug;
    public Set mNoAttributionAnnotationPackages;
    public UserManager mUserManager;
}
