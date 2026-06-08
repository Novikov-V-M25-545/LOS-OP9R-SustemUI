package com.android.wifitrackerlib;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityDiagnosticsManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.text.format.DateUtils;
import androidx.core.os.BuildCompat;
import com.android.wm.shell.R;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.StringJoiner;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Utils {
    public static ScanResult getBestScanResultByLevel(List list) {
        if (list.isEmpty()) {
            return null;
        }
        return (ScanResult) Collections.max(list, Comparator.comparingInt(new Utils$$ExternalSyntheticLambda0()));
    }

    public static String getConnectedDescription(Context context, WifiConfiguration wifiConfiguration, NetworkCapabilities networkCapabilities, WifiInfo wifiInfo, boolean z, boolean z2, ConnectivityDiagnosticsManager.ConnectivityReport connectivityReport) {
        StringJoiner stringJoiner = new StringJoiner(context.getString(R.string.wifitrackerlib_summary_separator));
        boolean zHasCapability = networkCapabilities.hasCapability(16);
        boolean zHasCapability2 = networkCapabilities.hasCapability(17);
        boolean zHasCapability3 = networkCapabilities.hasCapability(24);
        boolean z3 = wifiConfiguration != null && wifiConfiguration.isNoInternetAccessExpected();
        boolean z4 = !zHasCapability && networkCapabilities.isPrivateDnsBroken();
        boolean z5 = (zHasCapability || zHasCapability3 || connectivityReport != null || z3) ? false : true;
        boolean z6 = networkCapabilities.hasCapability(22) || networkCapabilities.hasCapability(26);
        String suggestionOrSpecifierLabel = (wifiConfiguration == null || !(wifiConfiguration.fromWifiNetworkSuggestion || wifiConfiguration.fromWifiNetworkSpecifier)) ? null : getSuggestionOrSpecifierLabel(context, wifiConfiguration);
        boolean z7 = zHasCapability ? z : !(z5 || zHasCapability2 || z4 || z3) || z6;
        if (TextUtils.isEmpty(suggestionOrSpecifierLabel)) {
            if (z7) {
                stringJoiner.add(context.getResources().getStringArray(R.array.wifitrackerlib_wifi_status)[NetworkInfo.DetailedState.CONNECTED.ordinal()]);
            }
        } else if (z7 || (z && zHasCapability3)) {
            stringJoiner.add(context.getString(R.string.wifitrackerlib_connected_via_app, suggestionOrSpecifierLabel));
        } else {
            stringJoiner.add(context.getString(R.string.wifitrackerlib_available_via_app, suggestionOrSpecifierLabel));
        }
        if (z7 && wifiInfo != null && wifiInfo.getCurrentSecurityType() == 1) {
            stringJoiner.add(context.getString(R.string.wifi_connected_less_secure, getSecurityString(context, Arrays.asList(1), false)));
        }
        if (z2) {
            stringJoiner.add(context.getString(R.string.wifi_connected_low_quality));
        }
        if (zHasCapability2) {
            stringJoiner.add(context.getString(context.getResources().getIdentifier("network_available_sign_in", "string", "android")));
        } else if (zHasCapability3) {
            stringJoiner.add(context.getString(R.string.wifitrackerlib_wifi_limited_connection));
        } else if (z5) {
            stringJoiner.add(context.getString(R.string.wifitrackerlib_checking_for_internet_access));
        } else if (z4) {
            stringJoiner.add(context.getString(R.string.wifitrackerlib_private_dns_broken));
        } else if (!zHasCapability) {
            if (z3) {
                stringJoiner.add(context.getString(R.string.wifitrackerlib_wifi_connected_cannot_provide_internet));
            } else {
                stringJoiner.add(context.getString(R.string.wifitrackerlib_wifi_no_internet));
            }
        }
        return stringJoiner.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String getDisconnectedDescription(com.android.wifitrackerlib.WifiTrackerInjector r5, android.content.Context r6, android.net.wifi.WifiConfiguration r7, boolean r8) {
        /*
            Method dump skipped, instruction units count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wifitrackerlib.Utils.getDisconnectedDescription(com.android.wifitrackerlib.WifiTrackerInjector, android.content.Context, android.net.wifi.WifiConfiguration, boolean):java.lang.String");
    }

    public static String getMeteredDescription(Context context, WifiEntry wifiEntry) {
        return context != null ? (wifiEntry.canSetMeteredChoice() || wifiEntry.getMeteredChoice() == 1) ? wifiEntry.getMeteredChoice() == 1 ? context.getString(R.string.wifitrackerlib_wifi_metered_label) : wifiEntry.getMeteredChoice() == 2 ? context.getString(R.string.wifitrackerlib_wifi_unmetered_label) : wifiEntry.isMetered() ? context.getString(R.string.wifitrackerlib_wifi_metered_label) : "" : "" : "";
    }

    public static InetAddress getNetworkPart(InetAddress inetAddress, int i) {
        byte[] address = inetAddress.getAddress();
        if (i < 0 || i > address.length * 8) {
            throw new IllegalArgumentException("IP address with " + address.length + " bytes has invalid prefix length " + i);
        }
        int i2 = i / 8;
        byte b = (byte) (255 << (8 - (i % 8)));
        if (i2 < address.length) {
            address[i2] = (byte) (b & address[i2]);
        }
        while (true) {
            i2++;
            if (i2 >= address.length) {
                try {
                    return InetAddress.getByAddress(address);
                } catch (UnknownHostException e) {
                    throw new IllegalArgumentException("getNetworkPart error - " + e.toString());
                }
            }
            address[i2] = 0;
        }
    }

    public static String getNetworkSelectionDescription(WifiConfiguration wifiConfiguration) {
        if (wifiConfiguration == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        WifiConfiguration.NetworkSelectionStatus networkSelectionStatus = wifiConfiguration.getNetworkSelectionStatus();
        if (networkSelectionStatus.getNetworkSelectionStatus() != 0) {
            sb.append(" (" + networkSelectionStatus.getNetworkStatusString());
            if (networkSelectionStatus.getDisableTime() > 0) {
                sb.append(" " + DateUtils.formatElapsedTime((System.currentTimeMillis() - networkSelectionStatus.getDisableTime()) / 1000));
            }
            sb.append(")");
        }
        int maxNetworkSelectionDisableReason = WifiConfiguration.NetworkSelectionStatus.getMaxNetworkSelectionDisableReason();
        for (int i = 0; i <= maxNetworkSelectionDisableReason; i++) {
            int disableReasonCounter = networkSelectionStatus.getDisableReasonCounter(i);
            if (disableReasonCounter != 0) {
                sb.append(" ");
                sb.append(WifiConfiguration.NetworkSelectionStatus.getNetworkSelectionDisableReasonString(i));
                sb.append("=");
                sb.append(disableReasonCounter);
            }
        }
        return sb.toString();
    }

    public static String getSecurityString(Context context, List list, boolean z) {
        if (list.size() == 0) {
            return z ? "" : context.getString(R.string.wifitrackerlib_wifi_security_none);
        }
        if (list.size() == 1) {
            int iIntValue = ((Integer) list.get(0)).intValue();
            if (iIntValue == 9) {
                return z ? context.getString(R.string.wifitrackerlib_wifi_security_short_eap_wpa3) : context.getString(R.string.wifitrackerlib_wifi_security_eap_wpa3);
            }
            switch (iIntValue) {
                case 0:
                    return z ? "" : context.getString(R.string.wifitrackerlib_wifi_security_none);
                case 1:
                    return context.getString(R.string.wifitrackerlib_wifi_security_wep);
                case 2:
                    return z ? context.getString(R.string.wifitrackerlib_wifi_security_short_wpa_wpa2) : context.getString(R.string.wifitrackerlib_wifi_security_wpa_wpa2);
                case 3:
                    return z ? context.getString(R.string.wifitrackerlib_wifi_security_short_eap_wpa_wpa2) : context.getString(R.string.wifitrackerlib_wifi_security_eap_wpa_wpa2);
                case 4:
                    return z ? context.getString(R.string.wifitrackerlib_wifi_security_short_sae) : context.getString(R.string.wifitrackerlib_wifi_security_sae);
                case 5:
                    return z ? context.getString(R.string.wifitrackerlib_wifi_security_short_eap_suiteb) : context.getString(R.string.wifitrackerlib_wifi_security_eap_suiteb);
                case 6:
                    return z ? context.getString(R.string.wifitrackerlib_wifi_security_short_owe) : context.getString(R.string.wifitrackerlib_wifi_security_owe);
            }
        }
        if (list.size() == 2) {
            if (list.contains(0) && list.contains(6)) {
                StringJoiner stringJoiner = new StringJoiner("/");
                stringJoiner.add(context.getString(R.string.wifitrackerlib_wifi_security_none));
                stringJoiner.add(z ? context.getString(R.string.wifitrackerlib_wifi_security_short_owe) : context.getString(R.string.wifitrackerlib_wifi_security_owe));
                return stringJoiner.toString();
            }
            if (list.contains(2) && list.contains(4)) {
                return z ? context.getString(R.string.wifitrackerlib_wifi_security_short_wpa_wpa2_wpa3) : context.getString(R.string.wifitrackerlib_wifi_security_wpa_wpa2_wpa3);
            }
            if (list.contains(3) && list.contains(9)) {
                return z ? context.getString(R.string.wifitrackerlib_wifi_security_short_eap_wpa_wpa2_wpa3) : context.getString(R.string.wifitrackerlib_wifi_security_eap_wpa_wpa2_wpa3);
            }
        }
        return z ? "" : context.getString(R.string.wifitrackerlib_wifi_security_none);
    }

    public static List getSecurityTypesFromWifiConfiguration(WifiConfiguration wifiConfiguration) {
        if (wifiConfiguration.allowedKeyManagement.get(14)) {
            return Arrays.asList(8);
        }
        if (wifiConfiguration.allowedKeyManagement.get(13)) {
            return Arrays.asList(7);
        }
        if (wifiConfiguration.allowedKeyManagement.get(10)) {
            return Arrays.asList(5);
        }
        if (wifiConfiguration.allowedKeyManagement.get(9)) {
            return Arrays.asList(6);
        }
        if (wifiConfiguration.allowedKeyManagement.get(8)) {
            return Arrays.asList(4);
        }
        if (wifiConfiguration.allowedKeyManagement.get(4)) {
            return Arrays.asList(2);
        }
        if (wifiConfiguration.allowedKeyManagement.get(2)) {
            return (wifiConfiguration.requirePmf && !wifiConfiguration.allowedPairwiseCiphers.get(1) && wifiConfiguration.allowedProtocols.get(1)) ? Arrays.asList(9) : Arrays.asList(3, 9);
        }
        if (wifiConfiguration.allowedKeyManagement.get(1)) {
            return Arrays.asList(2);
        }
        if (wifiConfiguration.allowedKeyManagement.get(0) && wifiConfiguration.wepKeys != null) {
            int i = 0;
            while (true) {
                String[] strArr = wifiConfiguration.wepKeys;
                if (i >= strArr.length) {
                    break;
                }
                if (strArr[i] != null) {
                    return Arrays.asList(1);
                }
                i++;
            }
        }
        return Arrays.asList(0);
    }

    public static int getSingleSecurityTypeFromMultipleSecurityTypes(List list) {
        if (list.size() == 0) {
            return -1;
        }
        if (list.size() == 1) {
            return ((Integer) list.get(0)).intValue();
        }
        if (list.size() == 2) {
            if (list.contains(0)) {
                return 0;
            }
            if (list.contains(2)) {
                return 2;
            }
            if (list.contains(3)) {
                return 3;
            }
        }
        return ((Integer) list.get(0)).intValue();
    }

    public static String getStandardString(int i, Context context) {
        if (i == 1) {
            return context.getString(R.string.wifitrackerlib_wifi_standard_legacy);
        }
        switch (i) {
            case 4:
                return context.getString(R.string.wifitrackerlib_wifi_standard_11n);
            case 5:
                return context.getString(R.string.wifitrackerlib_wifi_standard_11ac);
            case 6:
                return context.getString(R.string.wifitrackerlib_wifi_standard_11ax);
            case 7:
                return context.getString(R.string.wifitrackerlib_wifi_standard_11ad);
            case 8:
                return context.getString(R.string.wifitrackerlib_wifi_standard_11be);
            default:
                return context.getString(R.string.wifitrackerlib_wifi_standard_unknown);
        }
    }

    public static String getSuggestionOrSpecifierLabel(Context context, WifiConfiguration wifiConfiguration) {
        SubscriptionManager subscriptionManager;
        List<SubscriptionInfo> activeSubscriptionInfoList;
        int subscriptionId;
        TelephonyManager telephonyManager;
        TelephonyManager telephonyManagerCreateForSubscriptionId;
        String string = "";
        if (context == null || wifiConfiguration == null) {
            return "";
        }
        if (wifiConfiguration.carrierId != -1 && (subscriptionManager = (SubscriptionManager) context.getSystemService("telephony_subscription_service")) != null && (activeSubscriptionInfoList = subscriptionManager.getActiveSubscriptionInfoList()) != null && !activeSubscriptionInfoList.isEmpty()) {
            int defaultDataSubscriptionId = SubscriptionManager.getDefaultDataSubscriptionId();
            subscriptionId = -1;
            for (SubscriptionInfo subscriptionInfo : activeSubscriptionInfoList) {
                if (subscriptionInfo.getCarrierId() == wifiConfiguration.carrierId && (subscriptionId = subscriptionInfo.getSubscriptionId()) == defaultDataSubscriptionId) {
                    break;
                }
            }
        } else {
            subscriptionId = -1;
        }
        String simOperatorName = null;
        if (subscriptionId != -1 && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null && (telephonyManagerCreateForSubscriptionId = telephonyManager.createForSubscriptionId(subscriptionId)) != null) {
            simOperatorName = telephonyManagerCreateForSubscriptionId.getSimOperatorName();
        }
        if (!TextUtils.isEmpty(simOperatorName)) {
            return simOperatorName;
        }
        try {
            string = context.getPackageManager().getApplicationInfo(wifiConfiguration.creatorName, 0).loadLabel(context.getPackageManager()).toString();
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return !TextUtils.isEmpty(string) ? string : wifiConfiguration.creatorName;
    }

    public static String getVerboseSummary(WifiEntry wifiEntry) {
        String string;
        StringJoiner stringJoiner = new StringJoiner(" ");
        synchronized (wifiEntry) {
            try {
                StringJoiner stringJoiner2 = new StringJoiner(" ");
                if (wifiEntry.getConnectedState() == 2 && wifiEntry.mWifiInfo != null) {
                    stringJoiner2.add("f = " + wifiEntry.mWifiInfo.getFrequency());
                    String bssid = wifiEntry.mWifiInfo.getBSSID();
                    if (bssid != null) {
                        stringJoiner2.add(bssid);
                    }
                    stringJoiner2.add("standard = " + wifiEntry.getStandardString());
                    stringJoiner2.add("rssi = " + wifiEntry.mWifiInfo.getRssi());
                    stringJoiner2.add("score = " + wifiEntry.mWifiInfo.getScore());
                    stringJoiner2.add(String.format(" tx=%.1f,", Double.valueOf(wifiEntry.mWifiInfo.getSuccessfulTxPacketsPerSecond())));
                    stringJoiner2.add(String.format("%.1f,", Double.valueOf(wifiEntry.mWifiInfo.getRetriedTxPacketsPerSecond())));
                    stringJoiner2.add(String.format("%.1f ", Double.valueOf(wifiEntry.mWifiInfo.getLostTxPacketsPerSecond())));
                    stringJoiner2.add(String.format("rx=%.1f", Double.valueOf(wifiEntry.mWifiInfo.getSuccessfulRxPacketsPerSecond())));
                    int i = BuildCompat.$r8$clinit;
                    if (wifiEntry.mWifiInfo.getApMldMacAddress() != null) {
                        stringJoiner2.add("mldMac = " + wifiEntry.mWifiInfo.getApMldMacAddress());
                        stringJoiner2.add("linkId = " + wifiEntry.mWifiInfo.getApMloLinkId());
                        stringJoiner2.add("affLinks = " + Arrays.toString(wifiEntry.mWifiInfo.getAffiliatedMloLinks().toArray()));
                    }
                }
                string = stringJoiner2.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!TextUtils.isEmpty(string)) {
            stringJoiner.add(string);
        }
        StringBuilder sb = new StringBuilder();
        if (wifiEntry.getConnectedState() == 2) {
            sb.append("hasInternet:");
            sb.append(wifiEntry.hasInternetAccess());
            sb.append(", isDefaultNetwork:");
            sb.append(wifiEntry.isDefaultNetwork());
            sb.append(", isLowQuality:");
            sb.append(wifiEntry.isLowQuality());
        }
        String string2 = sb.toString();
        if (!TextUtils.isEmpty(string2)) {
            stringJoiner.add(string2);
        }
        String scanResultDescription = wifiEntry.getScanResultDescription();
        if (!TextUtils.isEmpty(scanResultDescription)) {
            stringJoiner.add(scanResultDescription);
        }
        String networkSelectionDescription = wifiEntry.getNetworkSelectionDescription();
        if (!TextUtils.isEmpty(networkSelectionDescription)) {
            stringJoiner.add(networkSelectionDescription);
        }
        return stringJoiner.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean isDeviceOrProfileOwner(android.content.Context r4, java.lang.String r5, int r6) {
        /*
            r0 = 0
            if (r5 != 0) goto L4
            goto L49
        L4:
            java.lang.Class<android.app.admin.DevicePolicyManager> r1 = android.app.admin.DevicePolicyManager.class
            java.lang.Object r1 = r4.getSystemService(r1)
            android.app.admin.DevicePolicyManager r1 = (android.app.admin.DevicePolicyManager) r1
            if (r1 != 0) goto L10
        Le:
            r3 = r0
            goto L29
        L10:
            android.os.UserHandle r2 = r1.getDeviceOwnerUser()     // Catch: java.lang.Exception -> L73
            android.content.ComponentName r1 = r1.getDeviceOwnerComponentOnAnyUser()     // Catch: java.lang.Exception -> L73
            if (r2 == 0) goto Le
            if (r1 != 0) goto L1d
            goto Le
        L1d:
            java.lang.String r3 = r1.getPackageName()
            if (r3 != 0) goto L24
            goto Le
        L24:
            android.util.Pair r3 = new android.util.Pair
            r3.<init>(r2, r1)
        L29:
            if (r3 != 0) goto L2c
            goto L49
        L2c:
            java.lang.Object r1 = r3.first
            android.os.UserHandle r1 = (android.os.UserHandle) r1
            android.os.UserHandle r2 = android.os.UserHandle.getUserHandleForUid(r6)
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L49
            java.lang.Object r1 = r3.second
            android.content.ComponentName r1 = (android.content.ComponentName) r1
            java.lang.String r1 = r1.getPackageName()
            boolean r1 = r1.equals(r5)
            if (r1 == 0) goto L49
            goto L71
        L49:
            r1 = 0
            if (r5 != 0) goto L4e
        L4c:
            r4 = r1
            goto L6f
        L4e:
            java.lang.String r2 = r4.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5b
            android.os.UserHandle r6 = android.os.UserHandle.getUserHandleForUid(r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5b
            android.content.Context r4 = r4.createPackageContextAsUser(r2, r1, r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5b
            goto L5c
        L5b:
            r4 = r0
        L5c:
            if (r4 != 0) goto L5f
            goto L68
        L5f:
            java.lang.Class<android.app.admin.DevicePolicyManager> r6 = android.app.admin.DevicePolicyManager.class
            java.lang.Object r4 = r4.getSystemService(r6)
            r0 = r4
            android.app.admin.DevicePolicyManager r0 = (android.app.admin.DevicePolicyManager) r0
        L68:
            if (r0 != 0) goto L6b
            goto L4c
        L6b:
            boolean r4 = r0.isProfileOwnerApp(r5)
        L6f:
            if (r4 == 0) goto L72
        L71:
            r1 = 1
        L72:
            return r1
        L73:
            r4 = move-exception
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "getDeviceOwner error - "
            r6.<init>(r0)
            java.lang.String r4 = r4.toString()
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            r5.<init>(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wifitrackerlib.Utils.isDeviceOrProfileOwner(android.content.Context, java.lang.String, int):boolean");
    }
}
