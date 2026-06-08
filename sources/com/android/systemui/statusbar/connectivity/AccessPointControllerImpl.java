package com.android.systemui.statusbar.connectivity;

import android.os.UserHandle;
import android.os.UserManager;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.android.systemui.qs.tiles.dialog.InternetDetailsContentController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.wifitrackerlib.MergedCarrierEntry;
import com.android.wifitrackerlib.WifiEntry;
import com.android.wifitrackerlib.WifiPickerTracker;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AccessPointControllerImpl implements WifiPickerTracker.WifiPickerTrackerCallback, LifecycleOwner {
    public static final boolean DEBUG = Log.isLoggable("AccessPointController", 3);
    public ArrayList mCallbacks;
    public int mCurrentUser;
    public LifecycleRegistry mLifecycle;
    public Executor mMainExecutor;
    public UserManager mUserManager;
    public UserTracker mUserTracker;
    public WifiPickerTracker mWifiPickerTracker;
    public WifiPickerTrackerFactory mWifiPickerTrackerFactory;

    static {
        int[] iArr = WifiIcons.WIFI_FULL_ICONS;
    }

    public final boolean canConfigMobileData() {
        return !this.mUserManager.hasUserRestriction("no_config_mobile_networks", UserHandle.of(this.mCurrentUser)) && ((UserTrackerImpl) this.mUserTracker).getUserInfo().isAdmin();
    }

    public final boolean canConfigWifi() {
        if (this.mWifiPickerTrackerFactory.wifiManager != null) {
            return !this.mUserManager.hasUserRestriction("no_config_wifi", new UserHandle(this.mCurrentUser));
        }
        return false;
    }

    public final void finalize() throws Throwable {
        Executor executor = this.mMainExecutor;
        AccessPointControllerImpl$$ExternalSyntheticLambda0 accessPointControllerImpl$$ExternalSyntheticLambda0 = new AccessPointControllerImpl$$ExternalSyntheticLambda0(3);
        accessPointControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(accessPointControllerImpl$$ExternalSyntheticLambda0);
        super.finalize();
    }

    public final void fireAccessPointsCallback(List list) {
        ArrayList arrayList = this.mCallbacks;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((InternetDetailsContentController) obj).onAccessPointsChanged(list);
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.mLifecycle;
    }

    public final MergedCarrierEntry getMergedCarrierEntry() {
        WifiPickerTracker wifiPickerTracker = this.mWifiPickerTracker;
        if (wifiPickerTracker == null) {
            Log.w("AccessPointController", "WifiPickerTracker is null!");
            fireAccessPointsCallback(Collections.EMPTY_LIST);
            return null;
        }
        MergedCarrierEntry mergedCarrierEntry = wifiPickerTracker.getMergedCarrierEntry();
        if (this.mWifiPickerTracker.isVerboseLoggingEnabled()) {
            Log.d("AccessPointController", "WifiPickerTracker: getMergedCarrierEntry()=" + mergedCarrierEntry);
        }
        return mergedCarrierEntry;
    }

    @Override // com.android.wifitrackerlib.WifiPickerTracker.WifiPickerTrackerCallback
    public final void onScanRequested() {
        ArrayList arrayList = this.mCallbacks;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((InternetDetailsContentController) obj).onWifiScan(true);
        }
    }

    @Override // com.android.wifitrackerlib.WifiPickerTracker.WifiPickerTrackerCallback
    public final void onWifiEntriesChanged() {
        scanForAccessPoints();
    }

    @Override // com.android.wifitrackerlib.WifiPickerTracker.WifiPickerTrackerCallback
    public final void onWifiStateChanged() {
        scanForAccessPoints();
    }

    public final void scanForAccessPoints() {
        WifiPickerTracker wifiPickerTracker = this.mWifiPickerTracker;
        if (wifiPickerTracker == null) {
            fireAccessPointsCallback(Collections.EMPTY_LIST);
            return;
        }
        ArrayList arrayList = new ArrayList(wifiPickerTracker.mWifiEntries);
        WifiEntry wifiEntry = this.mWifiPickerTracker.mConnectedWifiEntry;
        if (wifiEntry != null) {
            arrayList.add(0, wifiEntry);
        }
        fireAccessPointsCallback(arrayList);
    }

    @Override // com.android.wifitrackerlib.WifiPickerTracker.WifiPickerTrackerCallback
    public final void onWifiEntriesChanged(int i) {
        scanForAccessPoints();
        if (i == 1) {
            ArrayList arrayList = this.mCallbacks;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((InternetDetailsContentController) obj).onWifiScan(false);
            }
        }
    }
}
