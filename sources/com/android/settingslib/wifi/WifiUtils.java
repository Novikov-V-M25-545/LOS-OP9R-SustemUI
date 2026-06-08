package com.android.settingslib.wifi;

import android.content.Context;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.os.SystemClock;
import android.util.ArraySet;
import com.android.systemui.qs.tiles.dialog.InternetAdapter$InternetViewHolder$$ExternalSyntheticLambda2;
import com.android.systemui.qs.tiles.dialog.InternetAdapter$InternetViewHolder$$ExternalSyntheticLambda3;
import com.android.wm.shell.R;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class WifiUtils {
    public static final Companion Companion = new Companion();
    public static final int[] WIFI_PIE = {R.drawable.ic_wifi_0, R.drawable.ic_wifi_1, R.drawable.ic_wifi_2, R.drawable.ic_wifi_2, R.drawable.ic_wifi_3};
    public static final int[] NO_INTERNET_WIFI_PIE = {R.drawable.ic_wifi_0_error, R.drawable.ic_wifi_1_error, R.drawable.ic_wifi_2_error, R.drawable.ic_wifi_2_error, R.drawable.ic_wifi_3_error};

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InternetIconInjector {
        public Context context;
    }

    public static final StandaloneCoroutine checkWepAllowed(Context context, CoroutineScope coroutineScope, String str, InternetAdapter$InternetViewHolder$$ExternalSyntheticLambda2 internetAdapter$InternetViewHolder$$ExternalSyntheticLambda2, InternetAdapter$InternetViewHolder$$ExternalSyntheticLambda3 internetAdapter$InternetViewHolder$$ExternalSyntheticLambda3) {
        return BuildersKt.launch$default(coroutineScope, null, null, new WifiUtils$Companion$checkWepAllowed$2(context, internetAdapter$InternetViewHolder$$ExternalSyntheticLambda3, 2009, str, internetAdapter$InternetViewHolder$$ExternalSyntheticLambda2, null), 3);
    }

    public static final String getVisibilityStatus(AccessPoint accessPoint) {
        return Companion.getVisibilityStatus(accessPoint);
    }

    public static final String verboseScanResultSummary(AccessPoint accessPoint, ScanResult scanResult, String str, long j) {
        return Companion.verboseScanResultSummary(accessPoint, scanResult, str, j);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public final String getVisibilityStatus(AccessPoint accessPoint) {
            String bssid;
            Iterator it;
            int i;
            WifiInfo wifiInfo = accessPoint.mInfo;
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            StringBuilder sb4 = new StringBuilder();
            if (!accessPoint.isActive() || wifiInfo == null) {
                bssid = null;
            } else {
                bssid = wifiInfo.getBSSID();
                if (bssid != null) {
                    sb.append(" ");
                    sb.append(bssid);
                }
                sb.append(" standard = ");
                sb.append(wifiInfo.getWifiStandard());
                sb.append(" rssi=");
                sb.append(wifiInfo.getRssi());
                sb.append("  score=");
                sb.append(wifiInfo.getScore());
                if (accessPoint.mSpeed != 0) {
                    sb.append(" speed=");
                    sb.append(AccessPoint.getSpeedLabel(accessPoint.mSpeed, accessPoint.mContext));
                }
                sb.append(String.format(" tx=%.1f,", Arrays.copyOf(new Object[]{Double.valueOf(wifiInfo.getSuccessfulTxPacketsPerSecond())}, 1)));
                sb.append(String.format("%.1f,", Arrays.copyOf(new Object[]{Double.valueOf(wifiInfo.getRetriedTxPacketsPerSecond())}, 1)));
                sb.append(String.format("%.1f ", Arrays.copyOf(new Object[]{Double.valueOf(wifiInfo.getLostTxPacketsPerSecond())}, 1)));
                sb.append(String.format("rx=%.1f", Arrays.copyOf(new Object[]{Double.valueOf(wifiInfo.getSuccessfulRxPacketsPerSecond())}, 1)));
            }
            String str = bssid;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ArraySet arraySet = new ArraySet();
            synchronized (accessPoint.mLock) {
                arraySet.addAll((Collection) accessPoint.mScanResults);
                arraySet.addAll((Collection) accessPoint.mExtraScanResults);
            }
            Iterator it2 = arraySet.iterator();
            int i2 = -127;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = -127;
            int i7 = -127;
            while (it2.hasNext()) {
                ScanResult scanResult = (ScanResult) it2.next();
                if (scanResult == null) {
                    it = it2;
                    i = i2;
                } else {
                    int i8 = scanResult.frequency;
                    int i9 = i2;
                    if (i8 < 4900 || i8 > 5900) {
                        it = it2;
                        i = i9;
                        if (i8 >= 2400 && i8 <= 2500) {
                            i3++;
                            int i10 = scanResult.level;
                            if (i10 > i6) {
                                i6 = i10;
                            }
                            if (i3 <= 4) {
                                sb2.append(verboseScanResultSummary(accessPoint, scanResult, str, jElapsedRealtime));
                            }
                        } else if (i8 >= 58320 && i8 <= 70200) {
                            i5++;
                            int i11 = scanResult.level;
                            if (i11 > i) {
                                i = i11;
                            }
                            if (i5 <= 4) {
                                sb4.append(verboseScanResultSummary(accessPoint, scanResult, str, jElapsedRealtime));
                            }
                        }
                    } else {
                        i4++;
                        int i12 = scanResult.level;
                        if (i12 > i7) {
                            i7 = i12;
                        }
                        if (i4 <= 4) {
                            it = it2;
                            i = i9;
                            sb3.append(verboseScanResultSummary(accessPoint, scanResult, str, jElapsedRealtime));
                        } else {
                            it = it2;
                            i = i9;
                        }
                    }
                }
                i2 = i;
                it2 = it;
            }
            int i13 = i2;
            sb.append(" [");
            if (i3 > 0) {
                sb.append("(");
                sb.append(i3);
                sb.append(")");
                if (i3 > 4) {
                    sb.append("max=");
                    sb.append(i6);
                    sb.append(",");
                }
                sb.append(sb2.toString());
            }
            sb.append(";");
            if (i4 > 0) {
                sb.append("(");
                sb.append(i4);
                sb.append(")");
                if (i4 > 4) {
                    sb.append("max=");
                    sb.append(i7);
                    sb.append(",");
                }
                sb.append(sb3.toString());
            }
            sb.append(";");
            if (i5 > 0) {
                sb.append("(");
                sb.append(i5);
                sb.append(")");
                if (i5 > 4) {
                    sb.append("max=");
                    sb.append(i13);
                    sb.append(",");
                }
                sb.append(sb4.toString());
            }
            sb.append("]");
            return sb.toString();
        }

        public final String verboseScanResultSummary(AccessPoint accessPoint, ScanResult scanResult, String str, long j) {
            StringBuilder sb = new StringBuilder(" \n{");
            sb.append(scanResult.BSSID);
            if (Intrinsics.areEqual(scanResult.BSSID, str)) {
                sb.append("*");
            }
            sb.append("=");
            sb.append(scanResult.frequency);
            sb.append(",");
            sb.append(scanResult.level);
            TimestampedScoredNetwork timestampedScoredNetwork = (TimestampedScoredNetwork) accessPoint.mScoredNetworkCache.get(scanResult.BSSID);
            int iCalculateBadge = timestampedScoredNetwork == null ? 0 : timestampedScoredNetwork.mScore.calculateBadge(scanResult.level);
            if (iCalculateBadge != 0) {
                sb.append(",");
                sb.append(AccessPoint.getSpeedLabel(iCalculateBadge, accessPoint.mContext));
            }
            int i = ((int) (j - (scanResult.timestamp / ((long) 1000)))) / 1000;
            sb.append(",");
            sb.append(i);
            sb.append("s}");
            return sb.toString();
        }

        public static /* synthetic */ void getACTION_WIFI_DIALOG$annotations() {
        }

        public static /* synthetic */ void getEXTRA_CHOSEN_WIFI_ENTRY_KEY$annotations() {
        }

        public static /* synthetic */ void getEXTRA_CONNECT_FOR_CALLER$annotations() {
        }
    }
}
