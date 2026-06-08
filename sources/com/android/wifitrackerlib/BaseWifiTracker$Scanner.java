package com.android.wifitrackerlib;

import android.app.ActivityManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiScanner;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.core.os.BuildCompat;
import com.android.wifitrackerlib.WifiPickerTracker;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BaseWifiTracker$Scanner extends Handler {
    public final AnonymousClass1 mFirstScanListener;
    public volatile boolean mIsStartedState;
    public volatile boolean mIsWifiEnabled;
    public final /* synthetic */ WifiPickerTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseWifiTracker$Scanner(WifiPickerTracker wifiPickerTracker, Looper looper) {
        super(looper);
        this.this$0 = wifiPickerTracker;
        this.mIsStartedState = false;
        this.mIsWifiEnabled = false;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$1 = this;
        VarHandle.storeStoreFence();
        this.mFirstScanListener = anonymousClass1;
    }

    public final void possiblyStartScanning() {
        WifiPickerTracker wifiPickerTracker = this.this$0;
        String str = wifiPickerTracker.mTag;
        if (shouldScan()) {
            Log.i(str, "Scanning started");
            int i = BuildCompat.$r8$clinit;
            WifiScanner.ScanSettings scanSettings = new WifiScanner.ScanSettings();
            scanSettings.band = 3;
            scanSettings.setRnrSetting(1);
            scanSettings.reportEvents = 3;
            WifiScanner wifiScanner = (WifiScanner) wifiPickerTracker.mContext.getSystemService(WifiScanner.class);
            if (wifiScanner == null) {
                Log.e(str, "Failed to retrieve WifiScanner!");
                scanLoop();
                return;
            }
            AnonymousClass1 anonymousClass1 = this.mFirstScanListener;
            wifiScanner.stopScan(anonymousClass1);
            wifiPickerTracker.isVerboseLoggingEnabled();
            wifiScanner.startScan(scanSettings, anonymousClass1);
            WifiPickerTracker.WifiPickerTrackerCallback wifiPickerTrackerCallback = wifiPickerTracker.mListener$1;
            if (wifiPickerTrackerCallback != null) {
                Handler handler = wifiPickerTracker.mMainHandler;
                BaseWifiTracker$$ExternalSyntheticLambda4 baseWifiTracker$$ExternalSyntheticLambda4 = new BaseWifiTracker$$ExternalSyntheticLambda4(1);
                baseWifiTracker$$ExternalSyntheticLambda4.f$0 = wifiPickerTrackerCallback;
                VarHandle.storeStoreFence();
                handler.post(baseWifiTracker$$ExternalSyntheticLambda4);
            }
        }
    }

    public final void scanLoop() {
        if (!shouldScan()) {
            Log.e(this.this$0.mTag, "Scan loop called even though we shouldn't be scanning! mIsWifiEnabled=" + this.mIsWifiEnabled + " mIsStartedState=" + this.mIsStartedState + " PowerManager.isInteractive()=" + this.this$0.mPowerManager.isInteractive());
            return;
        }
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        if (runningAppProcessInfo.importance > 200) {
            Log.e(this.this$0.mTag, "Scan loop called even though app isn't visible anymore! mIsWifiEnabled=" + this.mIsWifiEnabled + " mIsStartedState=" + this.mIsStartedState + " PowerManager.isInteractive()=" + this.this$0.mPowerManager.isInteractive());
            return;
        }
        this.this$0.isVerboseLoggingEnabled();
        removeCallbacksAndMessages(null);
        try {
            this.this$0.mWifiManager.startScan();
        } catch (SecurityException e) {
            Log.e(this.this$0.mTag, "Received SecurityException while trying to start scan", e);
        }
        WifiPickerTracker wifiPickerTracker = this.this$0;
        WifiPickerTracker.WifiPickerTrackerCallback wifiPickerTrackerCallback = wifiPickerTracker.mListener$1;
        if (wifiPickerTrackerCallback != null) {
            Handler handler = wifiPickerTracker.mMainHandler;
            BaseWifiTracker$$ExternalSyntheticLambda4 baseWifiTracker$$ExternalSyntheticLambda4 = new BaseWifiTracker$$ExternalSyntheticLambda4(1);
            baseWifiTracker$$ExternalSyntheticLambda4.f$0 = wifiPickerTrackerCallback;
            VarHandle.storeStoreFence();
            handler.post(baseWifiTracker$$ExternalSyntheticLambda4);
        }
        BaseWifiTracker$Scanner$$ExternalSyntheticLambda0 baseWifiTracker$Scanner$$ExternalSyntheticLambda0 = new BaseWifiTracker$Scanner$$ExternalSyntheticLambda0(2);
        baseWifiTracker$Scanner$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        postDelayed(baseWifiTracker$Scanner$$ExternalSyntheticLambda0, this.this$0.mScanIntervalMillis);
    }

    public final boolean shouldScan() {
        return this.mIsWifiEnabled && this.mIsStartedState && !this.this$0.mIsScanningDisabled && this.this$0.mPowerManager.isInteractive();
    }

    /* JADX INFO: renamed from: com.android.wifitrackerlib.BaseWifiTracker$Scanner$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements WifiScanner.ScanListener {
        public /* synthetic */ BaseWifiTracker$Scanner this$1;

        public final void onFailure(int i, String str) {
            Handler handler = this.this$1.this$0.mWorkerHandler;
            BaseWifiTracker$Scanner$1$$ExternalSyntheticLambda0 baseWifiTracker$Scanner$1$$ExternalSyntheticLambda0 = new BaseWifiTracker$Scanner$1$$ExternalSyntheticLambda0();
            baseWifiTracker$Scanner$1$$ExternalSyntheticLambda0.f$0 = this;
            baseWifiTracker$Scanner$1$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            handler.post(baseWifiTracker$Scanner$1$$ExternalSyntheticLambda0);
        }

        public final void onResults(WifiScanner.ScanData[] scanDataArr) {
            Handler handler = this.this$1.this$0.mWorkerHandler;
            BaseWifiTracker$$ExternalSyntheticLambda1 baseWifiTracker$$ExternalSyntheticLambda1 = new BaseWifiTracker$$ExternalSyntheticLambda1(1);
            baseWifiTracker$$ExternalSyntheticLambda1.f$0 = this;
            baseWifiTracker$$ExternalSyntheticLambda1.f$1 = scanDataArr;
            VarHandle.storeStoreFence();
            handler.post(baseWifiTracker$$ExternalSyntheticLambda1);
        }

        public final void onSuccess() {
        }

        public final void onFullResult(ScanResult scanResult) {
        }

        public final void onPeriodChanged(int i) {
        }
    }
}
