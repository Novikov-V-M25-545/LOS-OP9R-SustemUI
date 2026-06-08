package org.lineageos.internal.statusbar;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.TrafficStats;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.LineageStatusBarItemHolder;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.function.Function;
import java.util.stream.Stream;
import lineageos.providers.LineageSettings;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class NetworkTraffic extends TextView {
    public static final /* synthetic */ int $r8$clinit = 0;
    public boolean mAutoHide;
    public long mAutoHideThreshold;
    public final ConnectivityManager mConnectivityManager;
    public final AnonymousClass4 mDarkReceiver;
    public AnonymousClass2 mDefaultNetworkCallback;
    public Drawable mDrawable;
    public boolean mHideArrows;
    public int mIconTint;
    public long mLastRxBytes;
    public long mLastTxBytes;
    public long mLastUpdateTime;
    public final HashMap mLinkPropertiesMap;
    public LineageStatusBarItemHolder mManager;
    public int mMode;
    public AnonymousClass2 mNetworkCallback;
    public boolean mNetworkTrafficIsVisible;
    public boolean mNetworksChanged;
    public final SettingsObserver mObserver;
    public int mPosition;
    public long mRxKbps;
    public int mShowUnits;
    public final int mTextSizeMulti;
    public final int mTextSizeSingle;
    public final AnonymousClass1 mTrafficHandler;
    public long mTxKbps;
    public int mUnits;
    public int mViewPosition;
    public final AnonymousClass5 mVisibilityReceiver;

    /* JADX INFO: renamed from: org.lineageos.internal.statusbar.NetworkTraffic$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 {
        public /* synthetic */ NetworkTraffic this$0;
    }

    /* JADX INFO: renamed from: org.lineageos.internal.statusbar.NetworkTraffic$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 {
        public /* synthetic */ NetworkTraffic this$0;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LinkPropertiesHolder {
        public LinkProperties mLinkProperties;
        public Network mNetwork;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SettingsObserver extends ContentObserver {
        public SettingsObserver(AnonymousClass1 anonymousClass1) {
            super(anonymousClass1);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            NetworkTraffic networkTraffic = NetworkTraffic.this;
            int i = NetworkTraffic.$r8$clinit;
            networkTraffic.updateSettings();
        }
    }

    public NetworkTraffic(Context context) {
        this(context, null);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LineageStatusBarItemHolder lineageStatusBarItemHolderFindManager = LineageStatusBarItem.findManager(this);
        this.mManager = lineageStatusBarItemHolderFindManager;
        if (lineageStatusBarItemHolderFindManager != null) {
            AnonymousClass4 anonymousClass4 = this.mDarkReceiver;
            lineageStatusBarItemHolderFindManager.mContext.getColor(R.color.dark_mode_icon_color_dual_tone_fill);
            lineageStatusBarItemHolderFindManager.mContext.getColor(R.color.light_mode_icon_color_dual_tone_fill);
            anonymousClass4.getClass();
            lineageStatusBarItemHolderFindManager.mDarkReceivers.add(anonymousClass4);
            int i = lineageStatusBarItemHolderFindManager.mLastTint;
            NetworkTraffic networkTraffic = anonymousClass4.this$0;
            networkTraffic.mIconTint = i;
            networkTraffic.setTextColor(i);
            Drawable drawable = networkTraffic.mDrawable;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(networkTraffic.mIconTint, PorterDuff.Mode.MULTIPLY));
            }
            LineageStatusBarItemHolder lineageStatusBarItemHolder = this.mManager;
            AnonymousClass5 anonymousClass5 = this.mVisibilityReceiver;
            lineageStatusBarItemHolder.mVisibilityReceivers.add(anonymousClass5);
            boolean z = lineageStatusBarItemHolder.mItemHolderIsVisible;
            NetworkTraffic networkTraffic2 = anonymousClass5.this$0;
            if (networkTraffic2.mNetworkTrafficIsVisible != z) {
                networkTraffic2.mNetworkTrafficIsVisible = z;
                networkTraffic2.mTrafficHandler.sendEmptyMessage(1);
            }
        }
        SettingsObserver settingsObserver = this.mObserver;
        ContentResolver contentResolver = ((TextView) NetworkTraffic.this).mContext.getContentResolver();
        Uri uri = LineageSettings.Secure.CONTENT_URI;
        contentResolver.registerContentObserver(Settings.NameValueTable.getUriFor(uri, "network_traffic_mode"), false, settingsObserver, -1);
        contentResolver.registerContentObserver(Settings.NameValueTable.getUriFor(uri, "network_traffic_position"), false, settingsObserver, -1);
        contentResolver.registerContentObserver(Settings.NameValueTable.getUriFor(uri, "network_traffic_autohide"), false, settingsObserver, -1);
        contentResolver.registerContentObserver(Settings.NameValueTable.getUriFor(uri, "network_traffic_hide_arrows"), false, settingsObserver, -1);
        contentResolver.registerContentObserver(Settings.NameValueTable.getUriFor(uri, "network_traffic_units"), false, settingsObserver, -1);
        contentResolver.registerContentObserver(Settings.NameValueTable.getUriFor(uri, "network_traffic_show_units"), false, settingsObserver, -1);
        updateSettings();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LineageStatusBarItemHolder lineageStatusBarItemHolder = this.mManager;
        if (lineageStatusBarItemHolder != null) {
            lineageStatusBarItemHolder.mDarkReceivers.remove(this.mDarkReceiver);
            LineageStatusBarItemHolder lineageStatusBarItemHolder2 = this.mManager;
            lineageStatusBarItemHolder2.mVisibilityReceivers.remove(this.mVisibilityReceiver);
            this.mManager = null;
        }
        SettingsObserver settingsObserver = this.mObserver;
        ((TextView) NetworkTraffic.this).mContext.getContentResolver().unregisterContentObserver(settingsObserver);
        removeCallbacksAndMessages(null);
        AnonymousClass2 anonymousClass2 = this.mNetworkCallback;
        if (anonymousClass2 != null) {
            this.mConnectivityManager.unregisterNetworkCallback(anonymousClass2);
            this.mNetworkCallback = null;
        }
        AnonymousClass2 anonymousClass22 = this.mDefaultNetworkCallback;
        if (anonymousClass22 != null) {
            this.mConnectivityManager.unregisterNetworkCallback(anonymousClass22);
            this.mDefaultNetworkCallback = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00de  */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.net.ConnectivityManager$NetworkCallback, org.lineageos.internal.statusbar.NetworkTraffic$2] */
    /* JADX WARN: Type inference failed for: r0v7, types: [org.lineageos.internal.statusbar.NetworkTraffic$2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateSettings() {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.lineageos.internal.statusbar.NetworkTraffic.updateSettings():void");
    }

    public NetworkTraffic(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [org.lineageos.internal.statusbar.NetworkTraffic$1] */
    public NetworkTraffic(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mMode = 0;
        this.mPosition = 1;
        this.mViewPosition = -1;
        this.mIconTint = -1;
        this.mLinkPropertiesMap = new HashMap();
        this.mNetworksChanged = true;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDarkReceiver = anonymousClass4;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mVisibilityReceiver = anonymousClass5;
        Resources resources = getResources();
        this.mTextSizeSingle = resources.getDimensionPixelSize(1057292291);
        this.mTextSizeMulti = resources.getDimensionPixelSize(1057292290);
        this.mNetworkTrafficIsVisible = false;
        this.mConnectivityManager = (ConnectivityManager) ((TextView) this).mContext.getSystemService(ConnectivityManager.class);
        ?? r1 = new Handler(((TextView) this).mContext.getMainLooper()) { // from class: org.lineageos.internal.statusbar.NetworkTraffic.1
            public final void displayStatsAndReschedule() {
                int i2;
                NetworkTraffic networkTraffic = NetworkTraffic.this;
                boolean z = true;
                boolean z2 = (networkTraffic.mMode == 0 || networkTraffic.mPosition != networkTraffic.mViewPosition || networkTraffic.mConnectivityManager.getActiveNetwork() == null) ? false : true;
                int i3 = networkTraffic.mMode;
                boolean z3 = i3 == 1 || i3 == 3;
                boolean z4 = i3 == 2 || i3 == 3;
                if (!networkTraffic.mAutoHide || ((z3 && networkTraffic.mTxKbps >= networkTraffic.mAutoHideThreshold) || (z4 && networkTraffic.mRxKbps >= networkTraffic.mAutoHideThreshold))) {
                    z = false;
                }
                if (!z2 || z) {
                    networkTraffic.setText("");
                    networkTraffic.setVisibility(8);
                } else {
                    StringBuilder sb = new StringBuilder();
                    if (z3) {
                        sb.append(formatOutput(networkTraffic.mTxKbps));
                    }
                    if (z3 && z4) {
                        sb.append("\n");
                        i2 = networkTraffic.mTextSizeMulti;
                    } else {
                        i2 = networkTraffic.mTextSizeSingle;
                    }
                    if (z4) {
                        sb.append(formatOutput(networkTraffic.mRxKbps));
                    }
                    if (!sb.toString().contentEquals(networkTraffic.getText())) {
                        networkTraffic.setTextSize(0, i2);
                        networkTraffic.setText(sb.toString());
                    }
                    networkTraffic.setVisibility(0);
                }
                networkTraffic.mTrafficHandler.removeMessages(0);
                if (z2 && networkTraffic.mNetworkTrafficIsVisible) {
                    networkTraffic.mTrafficHandler.sendEmptyMessageDelayed(0, 2000L);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x001c  */
            /* JADX WARN: Removed duplicated region for block: B:17:0x0025  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.String formatOutput(long r7) {
                /*
                    r6 = this;
                    org.lineageos.internal.statusbar.NetworkTraffic r6 = org.lineageos.internal.statusbar.NetworkTraffic.this
                    int r0 = r6.mUnits
                    if (r0 == 0) goto L84
                    r1 = 1
                    java.lang.String r2 = "%.1f"
                    if (r0 == r1) goto L70
                    java.lang.String r1 = "%.0f"
                    r3 = 2
                    if (r0 == r3) goto L1c
                    r4 = 3
                    if (r0 == r4) goto L25
                    r4 = 4
                    if (r0 == r4) goto L1c
                    r7 = 0
                    java.lang.String r8 = "unknown"
                    goto L95
                L1c:
                    r4 = 8000(0x1f40, double:3.9525E-320)
                    int r4 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
                    if (r4 < 0) goto L54
                    if (r0 != r3) goto L25
                    goto L54
                L25:
                    r4 = 80000(0x13880, double:3.95253E-319)
                    int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
                    if (r0 >= 0) goto L2f
                    java.lang.String r2 = "%.2f"
                    goto L38
                L2f:
                    r4 = 800000(0xc3500, double:3.952525E-318)
                    int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
                    if (r0 >= 0) goto L37
                    goto L38
                L37:
                    r2 = r1
                L38:
                    float r7 = (float) r7
                    r8 = 1174011904(0x45fa0000, float:8000.0)
                    float r7 = r7 / r8
                    java.lang.Float r7 = java.lang.Float.valueOf(r7)
                    java.lang.Object[] r7 = new java.lang.Object[]{r7}
                    java.lang.String r8 = java.lang.String.format(r2, r7)
                    int r7 = r6.mShowUnits
                    if (r7 != r3) goto L50
                    r7 = 1057554477(0x3f09002d, float:0.53515893)
                    goto L95
                L50:
                    r7 = 1057554478(0x3f09002e, float:0.535159)
                    goto L95
                L54:
                    float r7 = (float) r7
                    r8 = 1090519040(0x41000000, float:8.0)
                    float r7 = r7 / r8
                    java.lang.Float r7 = java.lang.Float.valueOf(r7)
                    java.lang.Object[] r7 = new java.lang.Object[]{r7}
                    java.lang.String r8 = java.lang.String.format(r1, r7)
                    int r7 = r6.mShowUnits
                    if (r7 != r3) goto L6c
                    r7 = 1057554457(0x3f090019, float:0.53515774)
                    goto L95
                L6c:
                    r7 = 1057554458(0x3f09001a, float:0.5351578)
                    goto L95
                L70:
                    float r7 = (float) r7
                    r8 = 1148846080(0x447a0000, float:1000.0)
                    float r7 = r7 / r8
                    java.lang.Float r7 = java.lang.Float.valueOf(r7)
                    java.lang.Object[] r7 = new java.lang.Object[]{r7}
                    java.lang.String r8 = java.lang.String.format(r2, r7)
                    r7 = 1057554476(0x3f09002c, float:0.5351589)
                    goto L95
                L84:
                    java.lang.Long r7 = java.lang.Long.valueOf(r7)
                    java.lang.Object[] r7 = new java.lang.Object[]{r7}
                    java.lang.String r8 = "%d"
                    java.lang.String r8 = java.lang.String.format(r8, r7)
                    r7 = 1057554456(0x3f090018, float:0.5351577)
                L95:
                    int r0 = r6.mShowUnits
                    if (r0 <= 0) goto Laa
                    if (r7 == 0) goto Laa
                    android.content.Context r6 = org.lineageos.internal.statusbar.NetworkTraffic.access$000(r6)
                    java.lang.String r6 = r6.getString(r7)
                    java.lang.String r7 = " "
                    java.lang.String r6 = androidx.concurrent.futures.AbstractResolvableFuture$$ExternalSyntheticOutline0.m(r8, r7, r6)
                    return r6
                Laa:
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: org.lineageos.internal.statusbar.NetworkTraffic.AnonymousClass1.formatOutput(long):java.lang.String");
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                int i2 = message.what;
                NetworkTraffic networkTraffic = NetworkTraffic.this;
                if (i2 != 0) {
                    if (i2 == 1) {
                        displayStatsAndReschedule();
                        return;
                    }
                    if (i2 == 2) {
                        LinkPropertiesHolder linkPropertiesHolder = (LinkPropertiesHolder) message.obj;
                        networkTraffic.mLinkPropertiesMap.put(linkPropertiesHolder.mNetwork, linkPropertiesHolder.mLinkProperties);
                        networkTraffic.mNetworksChanged = true;
                        return;
                    } else {
                        if (i2 != 3) {
                            return;
                        }
                        networkTraffic.mLinkPropertiesMap.remove((Network) message.obj);
                        networkTraffic.mNetworksChanged = true;
                        return;
                    }
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j = jElapsedRealtime - networkTraffic.mLastUpdateTime;
                float f = j;
                if (f >= 1900.0f) {
                    final int i3 = 0;
                    Stream streamFilter = networkTraffic.mLinkPropertiesMap.values().stream().map(new Function() { // from class: org.lineageos.internal.statusbar.NetworkTraffic$1$$ExternalSyntheticLambda0
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            switch (i3) {
                                case 0:
                                    return ((LinkProperties) obj).getInterfaceName();
                                default:
                                    String str = (String) obj;
                                    return Stream.of((Object[]) new String[]{str, AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("v4-", str)});
                            }
                        }
                    }).filter(new NetworkTraffic$1$$ExternalSyntheticLambda1());
                    final int i4 = 1;
                    String[] strArr = (String[]) streamFilter.flatMap(new Function() { // from class: org.lineageos.internal.statusbar.NetworkTraffic$1$$ExternalSyntheticLambda0
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            switch (i4) {
                                case 0:
                                    return ((LinkProperties) obj).getInterfaceName();
                                default:
                                    String str = (String) obj;
                                    return Stream.of((Object[]) new String[]{str, AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("v4-", str)});
                            }
                        }
                    }).toArray(new NetworkTraffic$1$$ExternalSyntheticLambda3());
                    long rxBytes = 0;
                    long txBytes = 0;
                    for (String str : strArr) {
                        txBytes += TrafficStats.getTxBytes(str);
                        rxBytes += TrafficStats.getRxBytes(str);
                    }
                    long j2 = txBytes - networkTraffic.mLastTxBytes;
                    long j3 = rxBytes - networkTraffic.mLastRxBytes;
                    boolean z = networkTraffic.mNetworksChanged;
                    if (!z && j > 0 && j2 >= 0 && j3 >= 0) {
                        float f2 = f / 1000.0f;
                        networkTraffic.mTxKbps = (long) (((j2 * 8.0f) / 1000.0f) / f2);
                        networkTraffic.mRxKbps = (long) (((j3 * 8.0f) / 1000.0f) / f2);
                    } else if (z) {
                        networkTraffic.mTxKbps = 0L;
                        networkTraffic.mRxKbps = 0L;
                        networkTraffic.mNetworksChanged = false;
                    }
                    networkTraffic.mLastTxBytes = txBytes;
                    networkTraffic.mLastRxBytes = rxBytes;
                    networkTraffic.mLastUpdateTime = jElapsedRealtime;
                }
                displayStatsAndReschedule();
            }
        };
        this.mTrafficHandler = r1;
        this.mObserver = new SettingsObserver(r1);
        updateSettings();
    }
}
