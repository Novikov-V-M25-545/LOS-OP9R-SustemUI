package com.android.systemui.statusbar.connectivity;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkScoreManager;
import android.net.wifi.WifiManager;
import android.os.Handler;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WifiStatusTrackerFactory {
    public ConnectivityManager mConnectivityManager;
    public Context mContext;
    public Handler mMainHandler;
    public NetworkScoreManager mNetworkScoreManager;
    public WifiManager mWifiManager;
}
