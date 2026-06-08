package com.android.systemui.statusbar.connectivity;

import com.android.settingslib.AccessibilityContentDescriptions;
import com.android.settingslib.SignalIcon$IconGroup;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WifiIcons {
    public static final SignalIcon$IconGroup UNMERGED_WIFI;
    public static final int[] WIFI_FULL_ICONS;
    public static final int[] WIFI_NO_INTERNET_ICONS;
    public static final int WIFI_NO_SIGNAL;

    static {
        int[] iArr = {R.drawable.ic_wifi_0, R.drawable.ic_wifi_1, R.drawable.ic_wifi_2, R.drawable.ic_wifi_2, R.drawable.ic_wifi_3};
        WIFI_FULL_ICONS = iArr;
        WIFI_NO_SIGNAL = iArr[0];
        int[] iArr2 = {R.drawable.ic_wifi_0_error, R.drawable.ic_wifi_1_error, R.drawable.ic_wifi_2_error, R.drawable.ic_wifi_2_error, R.drawable.ic_wifi_3_error};
        WIFI_NO_INTERNET_ICONS = iArr2;
        int[][] iArr3 = {iArr2, iArr};
        int length = iArr3[0].length;
        UNMERGED_WIFI = new SignalIcon$IconGroup("Wi-Fi Icons", iArr3, iArr3, AccessibilityContentDescriptions.WIFI_CONNECTION_STRENGTH, R.drawable.ic_wifi_0, android.R.drawable.ic_zen_mode_icon_gym, R.drawable.ic_wifi_0, android.R.drawable.ic_zen_mode_icon_gym, R.string.accessibility_no_wifi);
    }
}
