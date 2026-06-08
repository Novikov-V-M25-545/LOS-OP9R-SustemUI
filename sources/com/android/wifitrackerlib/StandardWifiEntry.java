package com.android.wifitrackerlib;

import android.app.ActivityManager;
import android.app.admin.DevicePolicyManager;
import android.app.admin.WifiSsidPolicy;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiEnterpriseConfig;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.net.wifi.WifiSsid;
import android.os.Handler;
import android.os.SystemClock;
import android.os.UserHandle;
import android.os.UserManager;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import androidx.core.os.BuildCompat;
import com.android.app.viewcapture.data.ViewNode;
import com.android.systemui.qs.tiles.dialog.InternetDetailsContentController;
import com.android.wifitrackerlib.WifiEntry;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.StringJoiner;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class StandardWifiEntry extends WifiEntry {
    static final long USER_RECENTLY_DISCONNECTED_TIMEOUT_MS = 10000;
    public final DevicePolicyManager mDevicePolicyManager;
    public boolean mHasAddConfigUserRestriction;
    public boolean mIsAdminRestricted;
    public final boolean mIsEnhancedOpenSupported;
    public boolean mIsUserShareable;
    public final boolean mIsWpa3SaeSupported;
    public final boolean mIsWpa3SuiteBSupported;
    public final StandardWifiEntryKey mKey;
    public final long mLastUserDisconnectTimestampMs;
    public final Map mMatchingScanResults;
    public final Map mMatchingWifiConfigs;
    public boolean mShouldAutoOpenCaptivePortal;
    public final List mTargetScanResults;
    public final List mTargetSecurityTypes;
    public WifiConfiguration mTargetWifiConfig;
    public final UserManager mUserManager;

    public StandardWifiEntry(WifiTrackerInjector wifiTrackerInjector, Handler handler, StandardWifiEntryKey standardWifiEntryKey, WifiManager wifiManager) {
        super(wifiTrackerInjector, handler, wifiManager);
        this.mMatchingScanResults = new ArrayMap();
        this.mMatchingWifiConfigs = new ArrayMap();
        this.mTargetScanResults = new ArrayList();
        this.mTargetSecurityTypes = new ArrayList();
        this.mIsUserShareable = false;
        this.mShouldAutoOpenCaptivePortal = false;
        this.mIsAdminRestricted = false;
        this.mHasAddConfigUserRestriction = false;
        this.mLastUserDisconnectTimestampMs = Long.MIN_VALUE;
        this.mKey = standardWifiEntryKey;
        this.mIsWpa3SaeSupported = wifiManager.isWpa3SaeSupported();
        this.mIsWpa3SuiteBSupported = wifiManager.isWpa3SuiteBSupported();
        this.mIsEnhancedOpenSupported = wifiManager.isEnhancedOpenSupported();
        this.mUserManager = wifiTrackerInjector.mUserManager;
        this.mDevicePolicyManager = wifiTrackerInjector.mDevicePolicyManager;
        updateSecurityTypes();
        updateAdminRestrictions();
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public synchronized boolean canConnect() {
        WifiConfiguration wifiConfiguration;
        WifiEnterpriseConfig wifiEnterpriseConfig;
        if (this.mScanResultLevel == -1 && this.mInjector.mClock.millis() >= this.mLastUserDisconnectTimestampMs + USER_RECENTLY_DISCONNECTED_TIMEOUT_MS) {
            return false;
        }
        if (getConnectedState() != 0) {
            return false;
        }
        if (hasAdminRestrictions()) {
            return false;
        }
        if (!this.mTargetSecurityTypes.contains(3) || (wifiConfiguration = this.mTargetWifiConfig) == null || (wifiEnterpriseConfig = wifiConfiguration.enterpriseConfig) == null) {
            return true;
        }
        if (!wifiEnterpriseConfig.isAuthenticationSimBased()) {
            return true;
        }
        List<SubscriptionInfo> activeSubscriptionInfoList = ((SubscriptionManager) this.mContext.getSystemService(SubscriptionManager.class)).getActiveSubscriptionInfoList();
        if (activeSubscriptionInfoList != null && activeSubscriptionInfoList.size() != 0) {
            if (this.mTargetWifiConfig.carrierId == -1) {
                return true;
            }
            Iterator<SubscriptionInfo> it = activeSubscriptionInfoList.iterator();
            while (it.hasNext()) {
                if (it.next().getCarrierId() == this.mTargetWifiConfig.carrierId) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final boolean canDisconnect() {
        return getConnectedState() == 2;
    }

    public boolean canSetAutoJoinEnabled() {
        return isSaved() || isSuggestion();
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public boolean canSetMeteredChoice() {
        return getWifiConfiguration() != null;
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public synchronized boolean canShare() {
        if (this.mInjector.mIsDemoMode) {
            return false;
        }
        WifiConfiguration wifiConfiguration = getWifiConfiguration();
        if (wifiConfiguration == null) {
            return false;
        }
        int i = BuildCompat.$r8$clinit;
        if (this.mUserManager.hasUserRestrictionForUser("no_sharing_admin_configured_wifi", UserHandle.getUserHandleForUid(wifiConfiguration.creatorUid))) {
            int i2 = wifiConfiguration.creatorUid;
            if (Utils.isDeviceOrProfileOwner(this.mContext, wifiConfiguration.creatorName, i2)) {
                return false;
            }
        }
        Iterator it = this.mTargetSecurityTypes.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            if (iIntValue == 0 || iIntValue == 1 || iIntValue == 2 || iIntValue == 4 || iIntValue == 6) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0015  */
    @Override // com.android.wifitrackerlib.WifiEntry
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized boolean canSignIn() {
        /*
            r2 = this;
            monitor-enter(r2)
            android.net.Network r0 = r2.mNetwork     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L15
            android.net.NetworkCapabilities r0 = r2.mNetworkCapabilities     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L15
            r1 = 17
            boolean r0 = r0.hasCapability(r1)     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L15
            r0 = 1
            goto L16
        L13:
            r0 = move-exception
            goto L18
        L15:
            r0 = 0
        L16:
            monitor-exit(r2)
            return r0
        L18:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L13
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wifitrackerlib.StandardWifiEntry.canSignIn():boolean");
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public synchronized void connect(InternetDetailsContentController.WifiEntryConnectCallback wifiEntryConnectCallback) {
        connect(wifiEntryConnectCallback, this.mContext.getResources().getBoolean(R.bool.wifitrackerlib_config_saveOpenNetworksAsShared));
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public synchronized boolean connectionInfoMatches(WifiInfo wifiInfo) {
        if (!wifiInfo.isPasspointAp() && !wifiInfo.isOsuAp()) {
            Iterator it = ((ArrayMap) this.mMatchingWifiConfigs).values().iterator();
            while (it.hasNext()) {
                if (((WifiConfiguration) it.next()).networkId == wifiInfo.getNetworkId()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final String getKey() {
        return this.mKey.toString();
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public synchronized int getMeteredChoice() {
        WifiConfiguration wifiConfiguration;
        if (!isSuggestion() && (wifiConfiguration = this.mTargetWifiConfig) != null) {
            int i = wifiConfiguration.meteredOverride;
            if (i == 1) {
                return 1;
            }
            if (i == 2) {
                return 2;
            }
        }
        return 0;
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final String getNetworkSelectionDescription() {
        return Utils.getNetworkSelectionDescription(getWifiConfiguration());
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final synchronized String getScanResultDescription() {
        if (((ArrayMap) this.mMatchingScanResults).size() == 0) {
            return "";
        }
        return "[" + getScanResultDescription(2400, 2500) + ";" + getScanResultDescription(4900, 5900) + ";" + getScanResultDescription(5925, 7125) + ";" + getScanResultDescription(58320, 70200) + "]";
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final synchronized String getSecurityString() {
        return Utils.getSecurityString(this.mContext, this.mTargetSecurityTypes, true);
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final synchronized List getSecurityTypes() {
        return new ArrayList(this.mTargetSecurityTypes);
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final String getSsid() {
        return this.mKey.mScanResultKey.mSsid;
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final synchronized String getStandardString() {
        WifiInfo wifiInfo = this.mWifiInfo;
        if (wifiInfo != null) {
            return Utils.getStandardString(wifiInfo.getWifiStandard(), this.mContext);
        }
        if (this.mTargetScanResults.isEmpty()) {
            return "";
        }
        return Utils.getStandardString(((ScanResult) ((ArrayList) this.mTargetScanResults).get(0)).getWifiStandard(), this.mContext);
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public synchronized String getSummary(boolean z) {
        StringJoiner stringJoiner;
        String disconnectedDescription;
        NetworkInfo.DetailedState detailedState;
        try {
            stringJoiner = new StringJoiner(this.mContext.getString(R.string.wifitrackerlib_summary_separator));
            int connectedState = getConnectedState();
            boolean z2 = true;
            if (connectedState == 0) {
                WifiConfiguration wifiConfiguration = this.mTargetWifiConfig;
                if (wifiConfiguration != null && wifiConfiguration.getNetworkSelectionStatus().getNetworkSelectionDisableReason() == 13) {
                    for (Integer num : List.of(4, 6)) {
                        num.getClass();
                        if (((ArrayMap) this.mMatchingScanResults).containsKey(num) && ((ArrayMap) this.mMatchingWifiConfigs).containsKey(num)) {
                            wifiConfiguration = (WifiConfiguration) ((ArrayMap) this.mMatchingWifiConfigs).get(num);
                        }
                    }
                }
                disconnectedDescription = Utils.getDisconnectedDescription(this.mInjector, this.mContext, wifiConfiguration, z);
            } else if (connectedState != 1) {
                disconnectedDescription = null;
                if (connectedState != 2) {
                    Log.e("StandardWifiEntry", "getConnectedState() returned unknown state: " + connectedState);
                } else {
                    NetworkCapabilities networkCapabilities = this.mNetworkCapabilities;
                    if (networkCapabilities == null) {
                        Log.e("StandardWifiEntry", "Tried to get CONNECTED description, but mNetworkCapabilities was unexpectedly null!");
                    } else {
                        disconnectedDescription = Utils.getConnectedDescription(this.mContext, this.mTargetWifiConfig, networkCapabilities, this.mWifiInfo, isDefaultNetwork(), isLowQuality(), this.mConnectivityReport);
                    }
                }
            } else {
                Context context = this.mContext;
                NetworkInfo networkInfo = this.mNetworkInfo;
                if (context != null && networkInfo != null && (detailedState = networkInfo.getDetailedState()) != null) {
                    String[] stringArray = context.getResources().getStringArray(R.array.wifitrackerlib_wifi_status);
                    int iOrdinal = detailedState.ordinal();
                    disconnectedDescription = iOrdinal >= stringArray.length ? "" : stringArray[iOrdinal];
                }
            }
            if (!TextUtils.isEmpty(disconnectedDescription)) {
                stringJoiner.add(disconnectedDescription);
            }
            Context context2 = this.mContext;
            String string = "";
            if (context2 != null && canSetAutoJoinEnabled() && !isAutoJoinEnabled()) {
                string = context2.getString(R.string.wifitrackerlib_auto_connect_disable);
            }
            if (!TextUtils.isEmpty(string)) {
                stringJoiner.add(string);
            }
            String meteredDescription = Utils.getMeteredDescription(this.mContext, this);
            if (!TextUtils.isEmpty(meteredDescription)) {
                stringJoiner.add(meteredDescription);
            }
            if (!z) {
                WifiTrackerInjector wifiTrackerInjector = this.mInjector;
                if (wifiTrackerInjector.mIsVerboseLoggingDisabledByClient || !wifiTrackerInjector.mCachedWifiManagerVerboseLoggingValue) {
                    z2 = false;
                }
                if (z2) {
                    String verboseSummary = Utils.getVerboseSummary(this);
                    if (!TextUtils.isEmpty(verboseSummary)) {
                        stringJoiner.add(verboseSummary);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return stringJoiner.toString();
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final String getTitle() {
        return this.mKey.mScanResultKey.mSsid;
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public synchronized WifiConfiguration getWifiConfiguration() {
        if (!isSaved()) {
            return null;
        }
        return this.mTargetWifiConfig;
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final synchronized boolean hasAdminRestrictions() {
        try {
            if (!this.mHasAddConfigUserRestriction || isSaved() || isSuggestion()) {
                if (!this.mIsAdminRestricted) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public synchronized boolean isAutoJoinEnabled() {
        WifiConfiguration wifiConfiguration = this.mTargetWifiConfig;
        if (wifiConfiguration == null) {
            return false;
        }
        return wifiConfiguration.allowAutojoin;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0013  */
    @Override // com.android.wifitrackerlib.WifiEntry
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean isMetered() {
        /*
            r2 = this;
            monitor-enter(r2)
            int r0 = r2.getMeteredChoice()     // Catch: java.lang.Throwable -> L11
            r1 = 1
            if (r0 == r1) goto L14
            android.net.wifi.WifiConfiguration r0 = r2.mTargetWifiConfig     // Catch: java.lang.Throwable -> L11
            if (r0 == 0) goto L13
            boolean r0 = r0.meteredHint     // Catch: java.lang.Throwable -> L11
            if (r0 == 0) goto L13
            goto L14
        L11:
            r0 = move-exception
            goto L16
        L13:
            r1 = 0
        L14:
            monitor-exit(r2)
            return r1
        L16:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L11
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wifitrackerlib.StandardWifiEntry.isMetered():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0013  */
    @Override // com.android.wifitrackerlib.WifiEntry
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean isSaved() {
        /*
            r2 = this;
            monitor-enter(r2)
            android.net.wifi.WifiConfiguration r0 = r2.mTargetWifiConfig     // Catch: java.lang.Throwable -> L11
            if (r0 == 0) goto L13
            boolean r1 = r0.fromWifiNetworkSuggestion     // Catch: java.lang.Throwable -> L11
            if (r1 != 0) goto L13
            boolean r0 = r0.isEphemeral()     // Catch: java.lang.Throwable -> L11
            if (r0 != 0) goto L13
            r0 = 1
            goto L14
        L11:
            r0 = move-exception
            goto L16
        L13:
            r0 = 0
        L14:
            monitor-exit(r2)
            return r0
        L16:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L11
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wifitrackerlib.StandardWifiEntry.isSaved():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x000d  */
    @Override // com.android.wifitrackerlib.WifiEntry
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean isSuggestion() {
        /*
            r1 = this;
            monitor-enter(r1)
            android.net.wifi.WifiConfiguration r0 = r1.mTargetWifiConfig     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            boolean r0 = r0.fromWifiNetworkSuggestion     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            r0 = 1
            goto Le
        Lb:
            r0 = move-exception
            goto L10
        Ld:
            r0 = 0
        Le:
            monitor-exit(r1)
            return r0
        L10:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wifitrackerlib.StandardWifiEntry.isSuggestion():boolean");
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final synchronized void onNetworkCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        super.onNetworkCapabilitiesChanged(network, networkCapabilities);
        if (canSignIn() && this.mShouldAutoOpenCaptivePortal) {
            this.mShouldAutoOpenCaptivePortal = false;
            if (canSignIn()) {
                ((ConnectivityManager) this.mContext.getSystemService(ConnectivityManager.class)).startCaptivePortalApp(this.mNetwork);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0031, code lost:
    
        if (r0.getDisableReasonCounter(5) > 0) goto L24;
     */
    @Override // com.android.wifitrackerlib.WifiEntry
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized boolean shouldEditBeforeConnect() {
        /*
            r3 = this;
            monitor-enter(r3)
            android.net.wifi.WifiConfiguration r0 = r3.getWifiConfiguration()     // Catch: java.lang.Throwable -> L1b
            r1 = 0
            if (r0 != 0) goto La
            monitor-exit(r3)
            return r1
        La:
            android.net.wifi.WifiConfiguration$NetworkSelectionStatus r0 = r0.getNetworkSelectionStatus()     // Catch: java.lang.Throwable -> L1b
            int r2 = r0.getNetworkSelectionStatus()     // Catch: java.lang.Throwable -> L1b
            if (r2 != 0) goto L1d
            boolean r2 = r0.hasEverConnected()     // Catch: java.lang.Throwable -> L1b
            if (r2 != 0) goto L34
            goto L1d
        L1b:
            r0 = move-exception
            goto L39
        L1d:
            r2 = 2
            int r2 = r0.getDisableReasonCounter(r2)     // Catch: java.lang.Throwable -> L1b
            if (r2 > 0) goto L36
            r2 = 8
            int r2 = r0.getDisableReasonCounter(r2)     // Catch: java.lang.Throwable -> L1b
            if (r2 > 0) goto L36
            r2 = 5
            int r0 = r0.getDisableReasonCounter(r2)     // Catch: java.lang.Throwable -> L1b
            if (r0 <= 0) goto L34
            goto L36
        L34:
            monitor-exit(r3)
            return r1
        L36:
            monitor-exit(r3)
            r3 = 1
            return r3
        L39:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1b
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wifitrackerlib.StandardWifiEntry.shouldEditBeforeConnect():boolean");
    }

    public final void updateAdminRestrictions() {
        int i;
        int i2 = BuildCompat.$r8$clinit;
        UserManager userManager = this.mUserManager;
        if (userManager != null) {
            this.mHasAddConfigUserRestriction = userManager.hasUserRestriction("no_add_wifi_config");
        }
        DevicePolicyManager devicePolicyManager = this.mDevicePolicyManager;
        if (devicePolicyManager != null) {
            int minimumRequiredWifiSecurityLevel = devicePolicyManager.getMinimumRequiredWifiSecurityLevel();
            if (minimumRequiredWifiSecurityLevel != 0) {
                Iterator it = getSecurityTypes().iterator();
                while (it.hasNext()) {
                    switch (((Integer) it.next()).intValue()) {
                        case 0:
                        case 6:
                            i = 0;
                            break;
                        case 1:
                        case 2:
                        case 4:
                        case 7:
                            i = 1;
                            break;
                        case 3:
                        case 8:
                        case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                            i = 2;
                            break;
                        case 5:
                            i = 3;
                            break;
                        case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        default:
                            i = -1;
                            break;
                    }
                    if (i != -1 && minimumRequiredWifiSecurityLevel <= i) {
                    }
                }
                this.mIsAdminRestricted = true;
                return;
            }
            DevicePolicyManager devicePolicyManager2 = this.mDevicePolicyManager;
            int i3 = BuildCompat.$r8$clinit;
            WifiSsidPolicy wifiSsidPolicy = devicePolicyManager2.getWifiSsidPolicy();
            if (wifiSsidPolicy != null) {
                int policyType = wifiSsidPolicy.getPolicyType();
                Set<WifiSsid> ssids = wifiSsidPolicy.getSsids();
                if (policyType == 0 && !ssids.contains(WifiSsid.fromBytes(getSsid().getBytes(StandardCharsets.UTF_8)))) {
                    this.mIsAdminRestricted = true;
                    return;
                } else if (policyType == 1 && ssids.contains(WifiSsid.fromBytes(getSsid().getBytes(StandardCharsets.UTF_8)))) {
                    this.mIsAdminRestricted = true;
                    return;
                }
            }
        }
        this.mIsAdminRestricted = false;
    }

    public final synchronized void updateConfig(List list) {
        if (list == null) {
            try {
                list = Collections.EMPTY_LIST;
            } catch (Throwable th) {
                throw th;
            }
        }
        ScanResultKey scanResultKey = this.mKey.mScanResultKey;
        String str = scanResultKey.mSsid;
        Set set = scanResultKey.mSecurityTypes;
        ((ArrayMap) this.mMatchingWifiConfigs).clear();
        for (WifiConfiguration wifiConfiguration : list) {
            if (!TextUtils.equals(str, WifiInfo.sanitizeSsid(wifiConfiguration.SSID))) {
                throw new IllegalArgumentException("Attempted to update with wrong SSID! Expected: " + str + ", Actual: " + WifiInfo.sanitizeSsid(wifiConfiguration.SSID) + ", Config: " + wifiConfiguration);
            }
            for (Integer num : Utils.getSecurityTypesFromWifiConfiguration(wifiConfiguration)) {
                int iIntValue = num.intValue();
                ArraySet arraySet = (ArraySet) set;
                if (!arraySet.contains(num)) {
                    throw new IllegalArgumentException("Attempted to update with wrong security! Expected one of: " + arraySet + ", Actual: " + iIntValue + ", Config: " + wifiConfiguration);
                }
                if (iIntValue != 4 ? iIntValue != 5 ? iIntValue != 6 ? true : this.mIsEnhancedOpenSupported : this.mIsWpa3SuiteBSupported : this.mIsWpa3SaeSupported) {
                    ((ArrayMap) this.mMatchingWifiConfigs).put(num, wifiConfiguration);
                }
            }
        }
        updateSecurityTypes();
        updateTargetScanResultInfo();
        notifyOnUpdated();
    }

    public final synchronized void updateScanResultInfo(List list) {
        if (list == null) {
            try {
                list = new ArrayList();
            } catch (Throwable th) {
                throw th;
            }
        }
        String str = this.mKey.mScanResultKey.mSsid;
        for (ScanResult scanResult : list) {
            if (!TextUtils.equals(scanResult.SSID, str)) {
                throw new IllegalArgumentException("Attempted to update with wrong SSID! Expected: " + str + ", Actual: " + scanResult.SSID + ", ScanResult: " + scanResult);
            }
        }
        ((ArrayMap) this.mMatchingScanResults).clear();
        Set set = this.mKey.mScanResultKey.mSecurityTypes;
        for (ScanResult scanResult2 : list) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (int i2 : scanResult2.getSecurityTypes()) {
                arrayList.add(Integer.valueOf(i2));
            }
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                if (((ArraySet) set).contains(num)) {
                    if (iIntValue != 4 ? iIntValue != 5 ? iIntValue != 6 ? true : this.mIsEnhancedOpenSupported : this.mIsWpa3SuiteBSupported : this.mIsWpa3SaeSupported) {
                        if (!((ArrayMap) this.mMatchingScanResults).containsKey(num)) {
                            ((ArrayMap) this.mMatchingScanResults).put(num, new ArrayList());
                        }
                        ((List) ((ArrayMap) this.mMatchingScanResults).get(num)).add(scanResult2);
                    }
                }
            }
        }
        updateSecurityTypes();
        updateTargetScanResultInfo();
        notifyOnUpdated();
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final synchronized void updateSecurityTypes() {
        try {
            this.mTargetSecurityTypes.clear();
            WifiInfo wifiInfo = this.mWifiInfo;
            if (wifiInfo != null && wifiInfo.getCurrentSecurityType() != -1) {
                this.mTargetSecurityTypes.add(Integer.valueOf(this.mWifiInfo.getCurrentSecurityType()));
            }
            Set setKeySet = ((ArrayMap) this.mMatchingWifiConfigs).keySet();
            if (this.mTargetSecurityTypes.isEmpty() && this.mKey.mIsTargetingNewNetworks) {
                Set setKeySet2 = ((ArrayMap) this.mMatchingScanResults).keySet();
                Iterator it = setKeySet.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        this.mTargetSecurityTypes.addAll(setKeySet2);
                        break;
                    }
                    Integer num = (Integer) it.next();
                    num.getClass();
                    if (setKeySet2.contains(num)) {
                        break;
                    }
                }
            }
            if (this.mTargetSecurityTypes.isEmpty()) {
                this.mTargetSecurityTypes.addAll(setKeySet);
            }
            if (this.mTargetSecurityTypes.isEmpty()) {
                this.mTargetSecurityTypes.addAll(this.mKey.mScanResultKey.mSecurityTypes);
            }
            this.mTargetWifiConfig = (WifiConfiguration) ((ArrayMap) this.mMatchingWifiConfigs).get(Integer.valueOf(Utils.getSingleSecurityTypeFromMultipleSecurityTypes(this.mTargetSecurityTypes)));
            ArraySet arraySet = new ArraySet();
            for (Integer num2 : this.mTargetSecurityTypes) {
                num2.getClass();
                if (((ArrayMap) this.mMatchingScanResults).containsKey(num2)) {
                    arraySet.addAll((Collection) ((ArrayMap) this.mMatchingScanResults).get(num2));
                }
            }
            this.mTargetScanResults.clear();
            this.mTargetScanResults.addAll(arraySet);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void updateTargetScanResultInfo() {
        try {
            ScanResult bestScanResultByLevel = Utils.getBestScanResultByLevel(this.mTargetScanResults);
            if (getConnectedState() == 0) {
                this.mScanResultLevel = bestScanResultByLevel != null ? this.mWifiManager.calculateSignalLevel(bestScanResultByLevel.level) : -1;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void connect(InternetDetailsContentController.WifiEntryConnectCallback wifiEntryConnectCallback, boolean z) {
        List<SubscriptionInfo> activeSubscriptionInfoList;
        int i = 0;
        synchronized (this) {
            this.mConnectCallback = wifiEntryConnectCallback;
            boolean zAnyMatch = true;
            this.mShouldAutoOpenCaptivePortal = true;
            this.mWifiManager.stopRestrictingAutoJoinToSubscriptionId();
            if (!isSaved() && !isSuggestion()) {
                WifiConfiguration wifiConfiguration = new WifiConfiguration();
                wifiConfiguration.SSID = "\"" + this.mKey.mScanResultKey.mSsid + "\"";
                wifiConfiguration.setSecurityParams(0);
                wifiConfiguration.shared = z;
                if (!this.mTargetSecurityTypes.contains(6)) {
                    if (this.mTargetSecurityTypes.contains(0)) {
                        this.mWifiManager.connect(wifiConfiguration, new WifiEntry.ConnectActionListener());
                        return;
                    }
                    Handler handler = this.mCallbackHandler;
                    StandardWifiEntry$$ExternalSyntheticLambda5 standardWifiEntry$$ExternalSyntheticLambda5 = new StandardWifiEntry$$ExternalSyntheticLambda5(true ? 1 : 0);
                    standardWifiEntry$$ExternalSyntheticLambda5.f$0 = wifiEntryConnectCallback;
                    VarHandle.storeStoreFence();
                    handler.post(standardWifiEntry$$ExternalSyntheticLambda5);
                    return;
                }
                WifiConfiguration wifiConfiguration2 = new WifiConfiguration(wifiConfiguration);
                wifiConfiguration2.setSecurityParams(6);
                this.mWifiManager.connect(wifiConfiguration2, new WifiEntry.ConnectActionListener());
                if (this.mTargetSecurityTypes.contains(0)) {
                    this.mWifiManager.save(wifiConfiguration, null);
                }
                return;
            }
            WifiEnterpriseConfig wifiEnterpriseConfig = this.mTargetWifiConfig.enterpriseConfig;
            if (wifiEnterpriseConfig != null && wifiEnterpriseConfig.isAuthenticationSimBased()) {
                Context context = this.mContext;
                int i2 = this.mTargetWifiConfig.carrierId;
                SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
                if (subscriptionManager == null || (activeSubscriptionInfoList = subscriptionManager.getActiveSubscriptionInfoList()) == null || activeSubscriptionInfoList.isEmpty()) {
                    zAnyMatch = false;
                } else if (i2 != -1) {
                    Stream<SubscriptionInfo> stream = activeSubscriptionInfoList.stream();
                    Utils$$ExternalSyntheticLambda1 utils$$ExternalSyntheticLambda1 = new Utils$$ExternalSyntheticLambda1();
                    utils$$ExternalSyntheticLambda1.f$0 = i2;
                    VarHandle.storeStoreFence();
                    zAnyMatch = stream.anyMatch(utils$$ExternalSyntheticLambda1);
                }
                if (!zAnyMatch) {
                    Handler handler2 = this.mCallbackHandler;
                    StandardWifiEntry$$ExternalSyntheticLambda5 standardWifiEntry$$ExternalSyntheticLambda52 = new StandardWifiEntry$$ExternalSyntheticLambda5(i);
                    standardWifiEntry$$ExternalSyntheticLambda52.f$0 = wifiEntryConnectCallback;
                    VarHandle.storeStoreFence();
                    handler2.post(standardWifiEntry$$ExternalSyntheticLambda52);
                    return;
                }
            }
            this.mWifiManager.connect(this.mTargetWifiConfig.networkId, new WifiEntry.ConnectActionListener());
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StandardWifiEntryKey {
        public final UserHandle mConfigOwner;
        public final boolean mIsNetworkRequest;
        public final boolean mIsTargetingNewNetworks;
        public final ScanResultKey mScanResultKey;
        public final String mSuggestionProfileKey;

        public StandardWifiEntryKey(ScanResultKey scanResultKey, boolean z) {
            UserHandle userHandleOf = UserHandle.of(ActivityManager.getCurrentUser());
            this.mScanResultKey = scanResultKey;
            this.mIsTargetingNewNetworks = z;
            this.mConfigOwner = userHandleOf;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || StandardWifiEntryKey.class != obj.getClass()) {
                return false;
            }
            StandardWifiEntryKey standardWifiEntryKey = (StandardWifiEntryKey) obj;
            return Objects.equals(this.mScanResultKey, standardWifiEntryKey.mScanResultKey) && TextUtils.equals(this.mSuggestionProfileKey, standardWifiEntryKey.mSuggestionProfileKey) && this.mIsNetworkRequest == standardWifiEntryKey.mIsNetworkRequest && Objects.equals(this.mConfigOwner, standardWifiEntryKey.mConfigOwner);
        }

        public final int hashCode() {
            return Objects.hash(this.mScanResultKey, this.mSuggestionProfileKey, Boolean.valueOf(this.mIsNetworkRequest), this.mConfigOwner);
        }

        public final String toString() {
            JSONObject jSONObject = new JSONObject();
            try {
                ScanResultKey scanResultKey = this.mScanResultKey;
                if (scanResultKey != null) {
                    jSONObject.put("SCAN_RESULT_KEY", scanResultKey.toString());
                }
                String str = this.mSuggestionProfileKey;
                if (str != null) {
                    jSONObject.put("SUGGESTION_PROFILE_KEY", str);
                }
                boolean z = this.mIsNetworkRequest;
                if (z) {
                    jSONObject.put("IS_NETWORK_REQUEST", z);
                }
                boolean z2 = this.mIsTargetingNewNetworks;
                if (z2) {
                    jSONObject.put("IS_TARGETING_NEW_NETWORKS", z2);
                }
                jSONObject.put("CONFIG_OWNER", this.mConfigOwner.getIdentifier());
            } catch (JSONException e) {
                Log.wtf("StandardWifiEntry", "JSONException while converting StandardWifiEntryKey to string: " + e);
            }
            return "StandardWifiEntry:" + jSONObject.toString();
        }

        public StandardWifiEntryKey(WifiConfiguration wifiConfiguration, boolean z) {
            this.mIsTargetingNewNetworks = false;
            this.mScanResultKey = new ScanResultKey(WifiInfo.sanitizeSsid(wifiConfiguration.SSID), Utils.getSecurityTypesFromWifiConfiguration(wifiConfiguration));
            if (wifiConfiguration.fromWifiNetworkSuggestion) {
                this.mSuggestionProfileKey = new StringJoiner(",").add(wifiConfiguration.creatorName).add(String.valueOf(wifiConfiguration.carrierId)).add(String.valueOf(wifiConfiguration.subscriptionId)).toString();
            } else if (wifiConfiguration.fromWifiNetworkSpecifier) {
                this.mIsNetworkRequest = true;
            }
            this.mIsTargetingNewNetworks = z;
            this.mConfigOwner = UserHandle.getUserHandleForUid(wifiConfiguration.creatorUid);
        }
    }

    public final synchronized String getScanResultDescription(int i, int i2) {
        Stream streamDistinct = ((ArrayMap) this.mMatchingScanResults).values().stream().flatMap(new StandardWifiEntry$$ExternalSyntheticLambda0()).distinct();
        StandardWifiEntry$$ExternalSyntheticLambda1 standardWifiEntry$$ExternalSyntheticLambda1 = new StandardWifiEntry$$ExternalSyntheticLambda1();
        standardWifiEntry$$ExternalSyntheticLambda1.f$0 = i;
        standardWifiEntry$$ExternalSyntheticLambda1.f$1 = i2;
        VarHandle.storeStoreFence();
        Stream streamFilter = streamDistinct.filter(standardWifiEntry$$ExternalSyntheticLambda1);
        final int i3 = 0;
        List list = (List) streamFilter.sorted(Comparator.comparingInt(new ToIntFunction() { // from class: com.android.wifitrackerlib.StandardWifiEntry$$ExternalSyntheticLambda2
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                ScanResult scanResult = (ScanResult) obj;
                switch (i3) {
                    case 0:
                        return scanResult.level * (-1);
                    default:
                        return scanResult.level;
                }
            }
        })).collect(Collectors.toList());
        int size = list.size();
        if (size == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append(size);
        sb.append(")");
        if (size > 4) {
            final int i4 = 1;
            int asInt = list.stream().mapToInt(new ToIntFunction() { // from class: com.android.wifitrackerlib.StandardWifiEntry$$ExternalSyntheticLambda2
                @Override // java.util.function.ToIntFunction
                public final int applyAsInt(Object obj) {
                    ScanResult scanResult = (ScanResult) obj;
                    switch (i4) {
                        case 0:
                            return scanResult.level * (-1);
                        default:
                            return scanResult.level;
                    }
                }
            }).max().getAsInt();
            sb.append("max=");
            sb.append(asInt);
            sb.append(",");
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        StandardWifiEntry$$ExternalSyntheticLambda4 standardWifiEntry$$ExternalSyntheticLambda4 = new StandardWifiEntry$$ExternalSyntheticLambda4();
        standardWifiEntry$$ExternalSyntheticLambda4.f$0 = this;
        standardWifiEntry$$ExternalSyntheticLambda4.f$1 = sb;
        standardWifiEntry$$ExternalSyntheticLambda4.f$2 = jElapsedRealtime;
        VarHandle.storeStoreFence();
        list.forEach(standardWifiEntry$$ExternalSyntheticLambda4);
        return sb.toString();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ScanResultKey {
        public final Set mSecurityTypes;
        public final String mSsid;

        public ScanResultKey(String str, List list) {
            this.mSecurityTypes = new ArraySet();
            this.mSsid = str;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int iIntValue = num.intValue();
                if (iIntValue == 0) {
                    this.mSecurityTypes.add(6);
                } else if (iIntValue == 6) {
                    this.mSecurityTypes.add(0);
                } else if (iIntValue == 9) {
                    this.mSecurityTypes.add(3);
                } else if (iIntValue == 2) {
                    this.mSecurityTypes.add(4);
                } else if (iIntValue == 3) {
                    this.mSecurityTypes.add(9);
                } else if (iIntValue == 4) {
                    this.mSecurityTypes.add(2);
                } else if (iIntValue == 11 || iIntValue == 12) {
                }
                this.mSecurityTypes.add(num);
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && ScanResultKey.class == obj.getClass()) {
                ScanResultKey scanResultKey = (ScanResultKey) obj;
                if (TextUtils.equals(this.mSsid, scanResultKey.mSsid)) {
                    if (((ArraySet) this.mSecurityTypes).equals(scanResultKey.mSecurityTypes)) {
                        return true;
                    }
                }
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(this.mSsid, this.mSecurityTypes);
        }

        public final String toString() {
            JSONObject jSONObject = new JSONObject();
            try {
                String str = this.mSsid;
                if (str != null) {
                    jSONObject.put("SSID", str);
                }
                if (!((ArraySet) this.mSecurityTypes).isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = ((ArraySet) this.mSecurityTypes).iterator();
                    while (it.hasNext()) {
                        jSONArray.put(((Integer) it.next()).intValue());
                    }
                    jSONObject.put("SECURITY_TYPES", jSONArray);
                }
            } catch (JSONException e) {
                Log.e("StandardWifiEntry", "JSONException while converting ScanResultKey to string: " + e);
            }
            return jSONObject.toString();
        }

        public ScanResultKey(ScanResult scanResult) {
            String str = scanResult.SSID;
            ArrayList arrayList = new ArrayList();
            for (int i : scanResult.getSecurityTypes()) {
                arrayList.add(Integer.valueOf(i));
            }
            this(str, arrayList);
        }
    }

    public StandardWifiEntry(WifiTrackerInjector wifiTrackerInjector, Handler handler, StandardWifiEntryKey standardWifiEntryKey, List list, List list2, WifiManager wifiManager) {
        this(wifiTrackerInjector, handler, standardWifiEntryKey, wifiManager);
        if (list != null && !list.isEmpty()) {
            updateConfig(list);
        }
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        updateScanResultInfo(list2);
    }
}
