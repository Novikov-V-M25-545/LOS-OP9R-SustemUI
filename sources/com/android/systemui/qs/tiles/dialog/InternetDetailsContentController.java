package com.android.systemui.qs.tiles.dialog;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.UserHandle;
import android.telephony.NetworkRegistrationInfo;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import android.telephony.satellite.SatelliteManager;
import android.telephony.satellite.SatelliteModemStateCallback;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import androidx.fragment.app.FragmentManagerViewModel$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.settingslib.Utils;
import com.android.settingslib.graph.SignalDrawable;
import com.android.settingslib.mobile.MobileMappings;
import com.android.settingslib.mobile.TelephonyIcons;
import com.android.settingslib.wifi.WifiUtils;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.tiles.dialog.InternetDetailsContentController;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl;
import com.android.systemui.statusbar.connectivity.AccessPointControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.LocationController;
import com.android.systemui.toast.SystemUIToast;
import com.android.systemui.toast.ToastFactory;
import com.android.systemui.util.CarrierConfigTracker;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.wifitrackerlib.MergedCarrierEntry;
import com.android.wifitrackerlib.WifiEntry;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class InternetDetailsContentController {
    static final long SHORT_DURATION_TIMEOUT = 4000;
    static final float TOAST_PARAMS_HORIZONTAL_WEIGHT = 1.0f;
    static final float TOAST_PARAMS_VERTICAL_WEIGHT = 1.0f;
    public final AccessPointControllerImpl mAccessPointController;
    protected ActivityStarter mActivityStarter;
    public final BroadcastDispatcher mBroadcastDispatcher;
    InternetDialogCallback mCallback;
    protected boolean mCanConfigWifi;
    public final CarrierConfigTracker mCarrierConfigTracker;
    protected boolean mCarrierNetworkChangeMode;
    protected ConnectedWifiInternetMonitor mConnectedWifiInternetMonitor;
    public final IntentFilter mConnectionStateFilter;
    public final AnonymousClass3 mConnectionStateReceiver;
    public final ConnectivityManager mConnectivityManager;
    public final DataConnectivityListener mConnectivityManagerNetworkCallback;
    public final Context mContext;
    public final DialogTransitionAnimator mDialogTransitionAnimator;
    public final Executor mExecutor;
    public final FeatureFlags mFeatureFlags;
    public final GlobalSettings mGlobalSettings;
    public final Handler mHandler;
    public boolean mHasActiveSubIdOnDds;
    public boolean mHasWifiEntries;
    protected KeyguardStateController mKeyguardStateController;
    public final KeyguardUpdateMonitorCallback mKeyguardUpdateCallback;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final LocationController mLocationController;
    protected SubscriptionManager.OnSubscriptionsChangedListener mOnSubscriptionsChangedListener;
    public final SatelliteManager mSatelliteManager;
    public final AnonymousClass1 mSatelliteModemStateCallback;
    public final SignalDrawable mSecondarySignalDrawable;
    public final ShadeDialogContextInteractorImpl mShadeDialogContextInteractor;
    public final SignalDrawable mSignalDrawable;
    public final SubscriptionManager mSubscriptionManager;
    public TelephonyManager mTelephonyManager;
    public final ToastFactory mToastFactory;
    protected WifiUtils.InternetIconInjector mWifiIconInjector;
    public final WifiManager mWifiManager;
    public final WifiStateWorker mWifiStateWorker;
    public final WindowManager mWindowManager;
    public final Handler mWorkerHandler;
    public static final Drawable EMPTY_DRAWABLE = new ColorDrawable(0);
    public static final int SUBTITLE_TEXT_WIFI_IS_OFF = R.string.wifi_is_off;
    public static final int SUBTITLE_TEXT_TAP_A_NETWORK_TO_CONNECT = R.string.tap_a_network_to_connect;
    public static final int SUBTITLE_TEXT_UNLOCK_TO_VIEW_NETWORKS = R.string.unlock_to_view_networks;
    public static final int SUBTITLE_TEXT_SEARCHING_FOR_NETWORKS = R.string.wifi_empty_list_wifi_on;
    public static final int SUBTITLE_TEXT_NON_CARRIER_NETWORK_UNAVAILABLE = R.string.non_carrier_network_unavailable;
    public static final int SUBTITLE_TEXT_ALL_CARRIER_NETWORK_UNAVAILABLE = R.string.all_network_unavailable;
    public static final boolean DEBUG = Log.isLoggable("InternetDetailsContentController", 3);
    public static final TelephonyDisplayInfo DEFAULT_TELEPHONY_DISPLAY_INFO = new TelephonyDisplayInfo(0, 0, false, false, false);
    final Map mSubIdTelephonyDisplayInfoMap = new HashMap();
    final Map mSubIdTelephonyManagerMap = new HashMap();
    final Map mSubIdTelephonyCallbackMap = new HashMap();
    public MobileMappings.Config mConfig = null;
    public int mDefaultDataSubId = -1;
    public boolean mIsMobileDataEnabled = false;
    Map mSubIdServiceState = new HashMap();
    protected boolean mHasEthernet = false;
    public int mCurrentSatelliteState = 0;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements SatelliteModemStateCallback {
        public /* synthetic */ InternetDetailsContentController this$0;

        /* JADX WARN: Removed duplicated region for block: B:12:0x0012  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onSatelliteModemStateChanged(int r2) {
            /*
                r1 = this;
                com.android.systemui.qs.tiles.dialog.InternetDetailsContentController r1 = r1.this$0
                r0 = -1
                if (r2 == r0) goto L12
                r0 = 7
                if (r2 == r0) goto L10
                r0 = 4
                if (r2 == r0) goto L12
                r0 = 5
                if (r2 == r0) goto L12
                r2 = 1
                goto L13
            L10:
                r2 = 2
                goto L13
            L12:
                r2 = 0
            L13:
                r1.mCurrentSatelliteState = r2
                com.android.systemui.qs.tiles.dialog.InternetDetailsContentController$InternetDialogCallback r1 = r1.mCallback
                if (r1 == 0) goto L1c
                r1.onSatelliteModemStateChanged()
            L1c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.AnonymousClass1.onSatelliteModemStateChanged(int):void");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController$1DisplayInfo, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C1DisplayInfo {
        public CharSequence originalName;
        public SubscriptionInfo subscriptionInfo;
        public CharSequence uniqueName;
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ InternetDetailsContentController this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onRefreshCarrierInfo() {
            InternetDialogCallback internetDialogCallback = this.this$0.mCallback;
            if (internetDialogCallback != null) {
                internetDialogCallback.onRefreshCarrierInfo();
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onSimStateChanged(int i, int i2, int i3) {
            InternetDialogCallback internetDialogCallback = this.this$0.mCallback;
            if (internetDialogCallback != null) {
                internetDialogCallback.onSimStateChanged();
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements Runnable {
        public /* synthetic */ InternetDetailsContentController this$0;
        public /* synthetic */ SystemUIToast val$systemUIToast;
        public /* synthetic */ View val$toastView;

        @Override // java.lang.Runnable
        public final void run() {
            Animator animator = this.val$systemUIToast.mOutAnimator;
            if (animator != null) {
                animator.start();
                animator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.4.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator2) {
                        AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                        anonymousClass4.this$0.mWindowManager.removeViewImmediate(anonymousClass4.val$toastView);
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public class ConnectedWifiInternetMonitor implements WifiEntry.WifiEntryCallback {
        public WifiEntry mWifiEntry;
        public /* synthetic */ InternetDetailsContentController this$0;

        @Override // com.android.wifitrackerlib.WifiEntry.WifiEntryCallback
        public final void onUpdated() {
            WifiEntry wifiEntry = this.mWifiEntry;
            if (wifiEntry == null) {
                return;
            }
            if (wifiEntry.getConnectedState() != 2) {
                WifiEntry wifiEntry2 = this.mWifiEntry;
                if (wifiEntry2 == null) {
                    return;
                }
                synchronized (wifiEntry2) {
                    wifiEntry2.mListener = null;
                }
                this.mWifiEntry = null;
                return;
            }
            if (wifiEntry.isDefaultNetwork() && wifiEntry.hasInternetAccess()) {
                WifiEntry wifiEntry3 = this.mWifiEntry;
                if (wifiEntry3 != null) {
                    synchronized (wifiEntry3) {
                        wifiEntry3.mListener = null;
                    }
                    this.mWifiEntry = null;
                }
                InternetDetailsContentController internetDetailsContentController = this.this$0;
                Drawable drawable = InternetDetailsContentController.EMPTY_DRAWABLE;
                if (internetDetailsContentController.mCanConfigWifi) {
                    internetDetailsContentController.mAccessPointController.scanForAccessPoints();
                }
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DataConnectivityListener extends ConnectivityManager.NetworkCallback {
        public DataConnectivityListener() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            InternetDetailsContentController.this.mHasEthernet = networkCapabilities.hasTransport(3);
            InternetDetailsContentController internetDetailsContentController = InternetDetailsContentController.this;
            if (internetDetailsContentController.mCanConfigWifi && (internetDetailsContentController.mHasEthernet || networkCapabilities.hasTransport(1))) {
                InternetDetailsContentController internetDetailsContentController2 = InternetDetailsContentController.this;
                if (internetDetailsContentController2.mCanConfigWifi) {
                    internetDetailsContentController2.mAccessPointController.scanForAccessPoints();
                }
            }
            InternetDialogCallback internetDialogCallback = InternetDetailsContentController.this.mCallback;
            if (internetDialogCallback != null) {
                internetDialogCallback.onCapabilitiesChanged();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(Network network) {
            InternetDetailsContentController internetDetailsContentController = InternetDetailsContentController.this;
            internetDetailsContentController.mHasEthernet = false;
            InternetDialogCallback internetDialogCallback = internetDetailsContentController.mCallback;
            if (internetDialogCallback != null) {
                internetDialogCallback.onLost();
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface InternetDialogCallback {
        void dismissDialog();

        void onAccessPointsChanged(List list, WifiEntry wifiEntry, boolean z);

        void onCapabilitiesChanged();

        void onCarrierNetworkChange();

        void onDataConnectionStateChanged();

        void onDisplayInfoChanged();

        void onLost();

        void onRefreshCarrierInfo();

        void onSatelliteModemStateChanged();

        void onServiceStateChanged();

        void onSignalStrengthsChanged();

        void onSimStateChanged();

        void onSubscriptionsChanged(int i);

        void onUserMobileDataStateChanged();

        void onWifiScan(boolean z);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InternetOnSubscriptionChangedListener extends SubscriptionManager.OnSubscriptionsChangedListener {
        public InternetOnSubscriptionChangedListener() {
        }

        @Override // android.telephony.SubscriptionManager.OnSubscriptionsChangedListener
        public final void onSubscriptionsChanged() {
            InternetDetailsContentController.this.refreshHasActiveSubIdOnDds();
            InternetDetailsContentController.m2535$$Nest$mupdateListener(InternetDetailsContentController.this);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InternetTelephonyCallback extends TelephonyCallback implements TelephonyCallback.DataEnabledListener, TelephonyCallback.DataConnectionStateListener, TelephonyCallback.DisplayInfoListener, TelephonyCallback.ServiceStateListener, TelephonyCallback.SignalStrengthsListener, TelephonyCallback.UserMobileDataStateListener, TelephonyCallback.CarrierNetworkListener {
        public final int mSubId;

        public InternetTelephonyCallback(int i) {
            this.mSubId = i;
        }

        @Override // android.telephony.TelephonyCallback.CarrierNetworkListener
        public final void onCarrierNetworkChange(boolean z) {
            InternetDetailsContentController internetDetailsContentController = InternetDetailsContentController.this;
            internetDetailsContentController.mCarrierNetworkChangeMode = z;
            InternetDialogCallback internetDialogCallback = internetDetailsContentController.mCallback;
            if (internetDialogCallback != null) {
                internetDialogCallback.onCarrierNetworkChange();
            }
        }

        @Override // android.telephony.TelephonyCallback.DataConnectionStateListener
        public final void onDataConnectionStateChanged(int i, int i2) {
            InternetDialogCallback internetDialogCallback = InternetDetailsContentController.this.mCallback;
            if (internetDialogCallback != null) {
                internetDialogCallback.onDataConnectionStateChanged();
            }
        }

        public final void onDataEnabledChanged(boolean z, int i) {
            int i2 = this.mSubId;
            InternetDetailsContentController internetDetailsContentController = InternetDetailsContentController.this;
            if (i2 == internetDetailsContentController.mDefaultDataSubId) {
                internetDetailsContentController.mIsMobileDataEnabled = z;
            }
        }

        @Override // android.telephony.TelephonyCallback.DisplayInfoListener
        public final void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
            InternetDetailsContentController.this.mSubIdTelephonyDisplayInfoMap.put(Integer.valueOf(this.mSubId), telephonyDisplayInfo);
            InternetDialogCallback internetDialogCallback = InternetDetailsContentController.this.mCallback;
            if (internetDialogCallback != null) {
                internetDialogCallback.onDisplayInfoChanged();
            }
        }

        @Override // android.telephony.TelephonyCallback.ServiceStateListener
        public final void onServiceStateChanged(ServiceState serviceState) {
            InternetDialogCallback internetDialogCallback = InternetDetailsContentController.this.mCallback;
            if (internetDialogCallback != null) {
                internetDialogCallback.onServiceStateChanged();
            }
            InternetDetailsContentController.this.mSubIdServiceState.put(Integer.valueOf(this.mSubId), serviceState);
        }

        @Override // android.telephony.TelephonyCallback.SignalStrengthsListener
        public final void onSignalStrengthsChanged(SignalStrength signalStrength) {
            InternetDialogCallback internetDialogCallback = InternetDetailsContentController.this.mCallback;
            if (internetDialogCallback != null) {
                internetDialogCallback.onSignalStrengthsChanged();
            }
        }

        @Override // android.telephony.TelephonyCallback.UserMobileDataStateListener
        public final void onUserMobileDataStateChanged(boolean z) {
            InternetDialogCallback internetDialogCallback = InternetDetailsContentController.this.mCallback;
            if (internetDialogCallback != null) {
                internetDialogCallback.onUserMobileDataStateChanged();
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class WifiEntryConnectCallback {
        public ActivityStarter mActivityStarter;
        public InternetDetailsContentController mInternetDetailsContentController;
        public WifiEntry mWifiEntry;

        public final void onConnectResult(int i) {
            boolean z = InternetDetailsContentController.DEBUG;
            if (z) {
                ExifInterface$$ExternalSyntheticOutline0.m(i, "onConnectResult ", "InternetDetailsContentController");
            }
            if (i == 1) {
                String key = this.mWifiEntry.getKey();
                Intent intent = new Intent("com.android.settings.WIFI_DIALOG");
                intent.putExtra("key_chosen_wifientry_key", key);
                intent.putExtra("connect_for_caller", true);
                intent.addFlags(268435456);
                this.mActivityStarter.startActivity(intent, false);
                return;
            }
            if (i == 2) {
                this.mInternetDetailsContentController.makeOverlayToast(R.string.wifi_failed_connect_message);
            } else if (z) {
                ExifInterface$$ExternalSyntheticOutline0.m(i, "connect failure reason=", "InternetDetailsContentController");
            }
        }
    }

    /* JADX INFO: renamed from: -$$Nest$mupdateListener, reason: not valid java name */
    public static void m2535$$Nest$mupdateListener(InternetDetailsContentController internetDetailsContentController) {
        int defaultDataSubscriptionId = SubscriptionManager.getDefaultDataSubscriptionId();
        int i = internetDetailsContentController.mDefaultDataSubId;
        int defaultDataSubscriptionId2 = SubscriptionManager.getDefaultDataSubscriptionId();
        boolean z = DEBUG;
        if (i == defaultDataSubscriptionId2) {
            if (z) {
                Log.d("InternetDetailsContentController", "DDS: no change");
                return;
            }
            return;
        }
        if (z) {
            ExifInterface$$ExternalSyntheticOutline0.m(defaultDataSubscriptionId, "DDS: defaultDataSubId:", "InternetDetailsContentController");
        }
        if (SubscriptionManager.isUsableSubscriptionId(defaultDataSubscriptionId)) {
            TelephonyCallback telephonyCallback = (TelephonyCallback) internetDetailsContentController.mSubIdTelephonyCallbackMap.get(Integer.valueOf(internetDetailsContentController.mDefaultDataSubId));
            if (telephonyCallback != null) {
                internetDetailsContentController.mTelephonyManager.unregisterTelephonyCallback(telephonyCallback);
            } else if (z) {
                Log.e("InternetDetailsContentController", "Unexpected null telephony call back for Sub " + internetDetailsContentController.mDefaultDataSubId);
            }
            internetDetailsContentController.mSubIdTelephonyCallbackMap.remove(Integer.valueOf(internetDetailsContentController.mDefaultDataSubId));
            internetDetailsContentController.mSubIdTelephonyDisplayInfoMap.remove(Integer.valueOf(internetDetailsContentController.mDefaultDataSubId));
            internetDetailsContentController.mSubIdTelephonyManagerMap.remove(Integer.valueOf(internetDetailsContentController.mDefaultDataSubId));
            internetDetailsContentController.mTelephonyManager = internetDetailsContentController.mTelephonyManager.createForSubscriptionId(defaultDataSubscriptionId);
            internetDetailsContentController.mSubIdTelephonyManagerMap.put(Integer.valueOf(defaultDataSubscriptionId), internetDetailsContentController.mTelephonyManager);
            internetDetailsContentController.registerInternetTelephonyCallback(internetDetailsContentController.mTelephonyManager, defaultDataSubscriptionId);
            internetDetailsContentController.mCallback.onSubscriptionsChanged(defaultDataSubscriptionId);
        }
        internetDetailsContentController.mDefaultDataSubId = defaultDataSubscriptionId;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [com.android.systemui.qs.tiles.dialog.InternetDetailsContentController$3] */
    public InternetDetailsContentController(Context context, ActivityStarter activityStarter, AccessPointControllerImpl accessPointControllerImpl, SubscriptionManager subscriptionManager, TelephonyManager telephonyManager, WifiManager wifiManager, ConnectivityManager connectivityManager, Optional optional, Handler handler, Executor executor, BroadcastDispatcher broadcastDispatcher, KeyguardUpdateMonitor keyguardUpdateMonitor, GlobalSettings globalSettings, KeyguardStateController keyguardStateController, WindowManager windowManager, ToastFactory toastFactory, Handler handler2, CarrierConfigTracker carrierConfigTracker, LocationController locationController, DialogTransitionAnimator dialogTransitionAnimator, WifiStateWorker wifiStateWorker, FeatureFlags featureFlags, ShadeDialogContextInteractorImpl shadeDialogContextInteractorImpl) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSatelliteModemStateCallback = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardUpdateCallback = anonymousClass2;
        this.mConnectionStateReceiver = new BroadcastReceiver() { // from class: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.3
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                String action = intent.getAction();
                if (!"android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED".equals(action)) {
                    if ("android.net.wifi.supplicant.CONNECTION_CHANGE".equals(action)) {
                        InternetDetailsContentController.m2535$$Nest$mupdateListener(InternetDetailsContentController.this);
                    }
                } else {
                    if (InternetDetailsContentController.DEBUG) {
                        Log.d("InternetDetailsContentController", "ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED");
                    }
                    InternetDetailsContentController.this.mConfig = MobileMappings.Config.readConfig(context2);
                    InternetDetailsContentController.this.refreshHasActiveSubIdOnDds();
                    InternetDetailsContentController.m2535$$Nest$mupdateListener(InternetDetailsContentController.this);
                }
            }
        };
        if (DEBUG) {
            Log.d("InternetDetailsContentController", "Init InternetDetailsContentController");
        }
        this.mHandler = handler;
        this.mWorkerHandler = handler2;
        this.mExecutor = executor;
        this.mContext = context;
        this.mGlobalSettings = globalSettings;
        this.mWifiManager = wifiManager;
        this.mTelephonyManager = telephonyManager;
        this.mSatelliteManager = (SatelliteManager) optional.orElse(null);
        this.mConnectivityManager = connectivityManager;
        this.mSubscriptionManager = subscriptionManager;
        this.mCarrierConfigTracker = carrierConfigTracker;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mKeyguardStateController = keyguardStateController;
        IntentFilter intentFilter = new IntentFilter();
        this.mConnectionStateFilter = intentFilter;
        intentFilter.addAction("android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED");
        intentFilter.addAction("android.net.wifi.supplicant.CONNECTION_CHANGE");
        this.mActivityStarter = activityStarter;
        this.mAccessPointController = accessPointControllerImpl;
        WifiUtils.InternetIconInjector internetIconInjector = new WifiUtils.InternetIconInjector();
        internetIconInjector.context = context;
        VarHandle.storeStoreFence();
        this.mWifiIconInjector = internetIconInjector;
        this.mConnectivityManagerNetworkCallback = new DataConnectivityListener();
        this.mWindowManager = windowManager;
        this.mToastFactory = toastFactory;
        this.mSignalDrawable = new SignalDrawable(context);
        this.mSecondarySignalDrawable = new SignalDrawable(context);
        this.mLocationController = locationController;
        this.mDialogTransitionAnimator = dialogTransitionAnimator;
        ConnectedWifiInternetMonitor connectedWifiInternetMonitor = new ConnectedWifiInternetMonitor();
        connectedWifiInternetMonitor.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConnectedWifiInternetMonitor = connectedWifiInternetMonitor;
        this.mWifiStateWorker = wifiStateWorker;
        this.mFeatureFlags = featureFlags;
        this.mShadeDialogContextInteractor = shadeDialogContextInteractorImpl;
    }

    public final boolean activeNetworkIsCellular() {
        ConnectivityManager connectivityManager = this.mConnectivityManager;
        if (connectivityManager == null) {
            if (DEBUG) {
                Log.d("InternetDetailsContentController", "ConnectivityManager is null, can not check active network.");
            }
            return false;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            Log.d("InternetDetailsContentController", "getActiveNetwork is null.");
            return false;
        }
        NetworkCapabilities networkCapabilities = this.mConnectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities == null) {
            return false;
        }
        return networkCapabilities.hasTransport(0);
    }

    public final int getActiveAutoSwitchNonDdsSubId() {
        int activeDataSubscriptionId;
        SubscriptionInfo activeSubscriptionInfo;
        if (!((FeatureFlagsClassicDebug) this.mFeatureFlags).isEnabledInternal(Flags.QS_SECONDARY_DATA_SUB_INFO) || (activeDataSubscriptionId = SubscriptionManager.getActiveDataSubscriptionId()) == -1 || this.mDefaultDataSubId == activeDataSubscriptionId || (activeSubscriptionInfo = this.mSubscriptionManager.getActiveSubscriptionInfo(activeDataSubscriptionId)) == null || activeSubscriptionInfo.getSubscriptionId() == this.mDefaultDataSubId || activeSubscriptionInfo.isOpportunistic()) {
            return -1;
        }
        int subscriptionId = activeSubscriptionInfo.getSubscriptionId();
        if (this.mSubIdTelephonyManagerMap.get(Integer.valueOf(subscriptionId)) == null) {
            TelephonyManager telephonyManagerCreateForSubscriptionId = this.mTelephonyManager.createForSubscriptionId(subscriptionId);
            registerInternetTelephonyCallback(telephonyManagerCreateForSubscriptionId, subscriptionId);
            this.mSubIdTelephonyManagerMap.put(Integer.valueOf(subscriptionId), telephonyManagerCreateForSubscriptionId);
        }
        return subscriptionId;
    }

    public final int getActiveDataSubId() {
        int activeDataSubscriptionId = SubscriptionManager.getActiveDataSubscriptionId();
        if (activeDataSubscriptionId == -1) {
            return -1;
        }
        SubscriptionInfo activeSubscriptionInfo = this.mSubscriptionManager.getActiveSubscriptionInfo(this.mDefaultDataSubId);
        Stream stream = this.mKeyguardUpdateMonitor.getFilteredSubscriptionInfo().stream();
        InternetDetailsContentController$$ExternalSyntheticLambda9 internetDetailsContentController$$ExternalSyntheticLambda9 = new InternetDetailsContentController$$ExternalSyntheticLambda9();
        internetDetailsContentController$$ExternalSyntheticLambda9.f$0 = activeDataSubscriptionId;
        VarHandle.storeStoreFence();
        SubscriptionInfo subscriptionInfo = (SubscriptionInfo) stream.filter(internetDetailsContentController$$ExternalSyntheticLambda9).findFirst().orElse(activeSubscriptionInfo);
        if (subscriptionInfo == null) {
            return -1;
        }
        if (DEBUG) {
            Log.d("InternetDetailsContentController", "getActiveDataSubId(), subInfo:" + subscriptionInfo);
        }
        int subscriptionId = subscriptionInfo.getSubscriptionId();
        if (this.mSubIdTelephonyManagerMap.get(Integer.valueOf(subscriptionId)) == null) {
            TelephonyManager telephonyManagerCreateForSubscriptionId = this.mTelephonyManager.createForSubscriptionId(subscriptionId);
            registerInternetTelephonyCallback(telephonyManagerCreateForSubscriptionId, subscriptionId);
            this.mSubIdTelephonyManagerMap.put(Integer.valueOf(subscriptionId), telephonyManagerCreateForSubscriptionId);
        }
        return subscriptionId;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.content.Intent getConfiguratorQrCodeGeneratorIntentOrNull(com.android.wifitrackerlib.WifiEntry r9) {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.getConfiguratorQrCodeGeneratorIntentOrNull(com.android.wifitrackerlib.WifiEntry):android.content.Intent");
    }

    public final String getMobileNetworkSummary(int i) {
        Context context = this.mContext;
        MobileMappings.Config config = this.mConfig;
        TelephonyDisplayInfo telephonyDisplayInfo = (TelephonyDisplayInfo) this.mSubIdTelephonyDisplayInfoMap.getOrDefault(Integer.valueOf(i), DEFAULT_TELEPHONY_DISPLAY_INFO);
        boolean z = DEBUG;
        if (z) {
            Log.d("InternetDetailsContentController", "getNetworkTypeDescription(), subId:" + i + ",telephonyDisplayInfo:" + telephonyDisplayInfo);
        }
        String string = telephonyDisplayInfo.getOverrideNetworkType() == 0 ? Integer.toString(telephonyDisplayInfo.getNetworkType()) : MobileMappings.toDisplayIconKey(telephonyDisplayInfo.getOverrideNetworkType());
        MobileMappings.mapIconSets(config);
        String string2 = "";
        if (MobileMappings.mapIconSets(config).get(string) != null) {
            SignalIcon$MobileIconGroup signalIcon$MobileIconGroup = (SignalIcon$MobileIconGroup) MobileMappings.mapIconSets(config).get(string);
            Objects.requireNonNull(signalIcon$MobileIconGroup);
            int i2 = signalIcon$MobileIconGroup.dataContentDescription;
            if (isCarrierNetworkActive()) {
                i2 = TelephonyIcons.CARRIER_MERGED_WIFI.dataContentDescription;
            } else if (this.mCarrierNetworkChangeMode) {
                i2 = TelephonyIcons.CARRIER_NETWORK_CHANGE.dataContentDescription;
            }
            if (i2 != 0) {
                string2 = SubscriptionManager.getResourcesForSubId(context, i).getString(i2);
            }
        } else if (z) {
            Log.d("InternetDetailsContentController", "The description of network type is empty.");
        }
        if (z) {
            FragmentManagerViewModel$$ExternalSyntheticOutline0.m("getMobileNetworkSummary(), NetworkTypeDescription:", string2, "InternetDetailsContentController");
        }
        Context context2 = this.mContext;
        if (!this.mIsMobileDataEnabled) {
            return context2.getString(R.string.mobile_data_off_summary);
        }
        boolean z2 = i == getActiveDataSubId();
        boolean z3 = getActiveAutoSwitchNonDdsSubId() != -1;
        if (activeNetworkIsCellular() || isCarrierNetworkActive()) {
            return context2.getString(R.string.preference_summary_default_combination, context2.getString(z2 ? z3 ? R.string.mobile_data_poor_connection : R.string.mobile_data_connection_active : R.string.mobile_data_temp_connection_active), string2);
        }
        return !isDataStateInService(i) ? context2.getString(R.string.mobile_data_no_connection) : string2;
    }

    public final CharSequence getMobileNetworkTitle(int i) {
        Context context = this.mContext;
        InternetDetailsContentController$$ExternalSyntheticLambda0 internetDetailsContentController$$ExternalSyntheticLambda0 = new InternetDetailsContentController$$ExternalSyntheticLambda0();
        internetDetailsContentController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        HashSet hashSet = new HashSet();
        Stream stream = (Stream) internetDetailsContentController$$ExternalSyntheticLambda0.get();
        final int i2 = 0;
        InternetDetailsContentController$$ExternalSyntheticLambda1 internetDetailsContentController$$ExternalSyntheticLambda1 = new InternetDetailsContentController$$ExternalSyntheticLambda1(0);
        internetDetailsContentController$$ExternalSyntheticLambda1.f$0 = hashSet;
        VarHandle.storeStoreFence();
        Set set = (Set) stream.filter(internetDetailsContentController$$ExternalSyntheticLambda1).map(new Function() { // from class: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController$$ExternalSyntheticLambda2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                InternetDetailsContentController.C1DisplayInfo c1DisplayInfo = (InternetDetailsContentController.C1DisplayInfo) obj;
                switch (i2) {
                    case 0:
                        return c1DisplayInfo.originalName;
                    case 1:
                        return c1DisplayInfo.uniqueName;
                    case 2:
                        return Integer.valueOf(c1DisplayInfo.subscriptionInfo.getSubscriptionId());
                    default:
                        return c1DisplayInfo.uniqueName;
                }
            }
        }).collect(Collectors.toSet());
        hashSet.clear();
        Stream stream2 = (Stream) internetDetailsContentController$$ExternalSyntheticLambda0.get();
        InternetDetailsContentController$$ExternalSyntheticLambda10 internetDetailsContentController$$ExternalSyntheticLambda10 = new InternetDetailsContentController$$ExternalSyntheticLambda10();
        internetDetailsContentController$$ExternalSyntheticLambda10.f$0 = set;
        internetDetailsContentController$$ExternalSyntheticLambda10.f$1 = context;
        VarHandle.storeStoreFence();
        Stream map = stream2.map(internetDetailsContentController$$ExternalSyntheticLambda10);
        final int i3 = 1;
        InternetDetailsContentController$$ExternalSyntheticLambda1 internetDetailsContentController$$ExternalSyntheticLambda12 = new InternetDetailsContentController$$ExternalSyntheticLambda1(1);
        internetDetailsContentController$$ExternalSyntheticLambda12.f$0 = hashSet;
        VarHandle.storeStoreFence();
        Set set2 = (Set) map.filter(internetDetailsContentController$$ExternalSyntheticLambda12).map(new Function() { // from class: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController$$ExternalSyntheticLambda2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                InternetDetailsContentController.C1DisplayInfo c1DisplayInfo = (InternetDetailsContentController.C1DisplayInfo) obj;
                switch (i3) {
                    case 0:
                        return c1DisplayInfo.originalName;
                    case 1:
                        return c1DisplayInfo.uniqueName;
                    case 2:
                        return Integer.valueOf(c1DisplayInfo.subscriptionInfo.getSubscriptionId());
                    default:
                        return c1DisplayInfo.uniqueName;
                }
            }
        }).collect(Collectors.toSet());
        Stream stream3 = (Stream) internetDetailsContentController$$ExternalSyntheticLambda0.get();
        InternetDetailsContentController$$ExternalSyntheticLambda10 internetDetailsContentController$$ExternalSyntheticLambda102 = new InternetDetailsContentController$$ExternalSyntheticLambda10();
        internetDetailsContentController$$ExternalSyntheticLambda102.f$0 = set;
        internetDetailsContentController$$ExternalSyntheticLambda102.f$1 = context;
        VarHandle.storeStoreFence();
        Stream map2 = stream3.map(internetDetailsContentController$$ExternalSyntheticLambda102);
        InternetDetailsContentController$$ExternalSyntheticLambda5 internetDetailsContentController$$ExternalSyntheticLambda5 = new InternetDetailsContentController$$ExternalSyntheticLambda5(0);
        internetDetailsContentController$$ExternalSyntheticLambda5.f$0 = set2;
        VarHandle.storeStoreFence();
        Stream map3 = map2.map(internetDetailsContentController$$ExternalSyntheticLambda5);
        final int i4 = 2;
        final int i5 = 3;
        CharSequence charSequence = (CharSequence) ((Map) map3.collect(Collectors.toMap(new Function() { // from class: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController$$ExternalSyntheticLambda2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                InternetDetailsContentController.C1DisplayInfo c1DisplayInfo = (InternetDetailsContentController.C1DisplayInfo) obj;
                switch (i4) {
                    case 0:
                        return c1DisplayInfo.originalName;
                    case 1:
                        return c1DisplayInfo.uniqueName;
                    case 2:
                        return Integer.valueOf(c1DisplayInfo.subscriptionInfo.getSubscriptionId());
                    default:
                        return c1DisplayInfo.uniqueName;
                }
            }
        }, new Function() { // from class: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController$$ExternalSyntheticLambda2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                InternetDetailsContentController.C1DisplayInfo c1DisplayInfo = (InternetDetailsContentController.C1DisplayInfo) obj;
                switch (i5) {
                    case 0:
                        return c1DisplayInfo.originalName;
                    case 1:
                        return c1DisplayInfo.uniqueName;
                    case 2:
                        return Integer.valueOf(c1DisplayInfo.subscriptionInfo.getSubscriptionId());
                    default:
                        return c1DisplayInfo.uniqueName;
                }
            }
        }))).getOrDefault(Integer.valueOf(i), "");
        if (DEBUG) {
            Log.d("InternetDetailsContentController", "getUniqueSubscriptionDisplayName(), subscriptionId: " + i + ", displayName:" + ((Object) charSequence));
        }
        return charSequence;
    }

    public Intent getSettingsIntent() {
        return new Intent("android.settings.NETWORK_PROVIDER_SETTINGS").addFlags(268435456);
    }

    public final Drawable getSignalStrengthDrawable(int i) {
        Drawable drawable = this.mContext.getDrawable(R.drawable.ic_signal_strength_zero_bar_no_internet);
        try {
            if (this.mTelephonyManager == null) {
                if (!DEBUG) {
                    return drawable;
                }
                Log.d("InternetDetailsContentController", "TelephonyManager is null");
                return drawable;
            }
            boolean zIsCarrierNetworkActive = isCarrierNetworkActive();
            if (isDataStateInService(i) || isVoiceStateInService(i) || zIsCarrierNetworkActive) {
                AtomicReference atomicReference = new AtomicReference();
                atomicReference.set(getSignalStrengthDrawableWithLevel(i, zIsCarrierNetworkActive));
                drawable = (Drawable) atomicReference.get();
            }
            int colorAttrDefaultColor = Utils.getColorAttrDefaultColor(android.R.attr.textColorTertiary, 0, this.mContext);
            if (activeNetworkIsCellular() || zIsCarrierNetworkActive) {
                colorAttrDefaultColor = this.mContext.getColor(R.color.connected_network_primary_color);
            }
            drawable.setTint(colorAttrDefaultColor);
            return drawable;
        } catch (Throwable th) {
            th.printStackTrace();
            return drawable;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0060 A[PHI: r0
  0x0060: PHI (r0v13 int) = (r0v5 int), (r0v16 int) binds: [B:45:0x008a, B:29:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.drawable.Drawable getSignalStrengthDrawableWithLevel(int r9, boolean r10) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.getSignalStrengthDrawableWithLevel(int, boolean):android.graphics.drawable.Drawable");
    }

    public final CharSequence getSubtitleText(boolean z) {
        boolean z2 = this.mCanConfigWifi;
        boolean z3 = DEBUG;
        if (z2 && !isWifiEnabled()) {
            if (z3) {
                Log.d("InternetDetailsContentController", "Wi-Fi off.");
            }
            return this.mContext.getText(SUBTITLE_TEXT_WIFI_IS_OFF);
        }
        if (isDeviceLocked()) {
            if (z3) {
                Log.d("InternetDetailsContentController", "The device is locked.");
            }
            return this.mContext.getText(SUBTITLE_TEXT_UNLOCK_TO_VIEW_NETWORKS);
        }
        if (this.mHasWifiEntries) {
            if (this.mCanConfigWifi) {
                return this.mContext.getText(SUBTITLE_TEXT_TAP_A_NETWORK_TO_CONNECT);
            }
            return null;
        }
        if (this.mCanConfigWifi && z) {
            return this.mContext.getText(SUBTITLE_TEXT_SEARCHING_FOR_NETWORKS);
        }
        boolean zIsCarrierNetworkActive = isCarrierNetworkActive();
        int i = SUBTITLE_TEXT_NON_CARRIER_NETWORK_UNAVAILABLE;
        if (zIsCarrierNetworkActive) {
            return this.mContext.getText(i);
        }
        if (z3) {
            Log.d("InternetDetailsContentController", "No Wi-Fi item.");
        }
        boolean z4 = false;
        boolean z5 = getActiveAutoSwitchNonDdsSubId() != -1;
        if (!isAirplaneModeEnabled() && this.mTelephonyManager != null) {
            z4 = this.mHasActiveSubIdOnDds;
        }
        int i2 = SUBTITLE_TEXT_ALL_CARRIER_NETWORK_UNAVAILABLE;
        if (!z4 || (!isVoiceStateInService(this.mDefaultDataSubId) && !isDataStateInService(this.mDefaultDataSubId) && !z5)) {
            if (z3) {
                Log.d("InternetDetailsContentController", "No carrier or service is out of service.");
            }
            return this.mContext.getText(i2);
        }
        if (this.mCanConfigWifi && !this.mIsMobileDataEnabled) {
            if (z3) {
                Log.d("InternetDetailsContentController", "Mobile data off");
            }
            return this.mContext.getText(i);
        }
        if (activeNetworkIsCellular()) {
            if (this.mCanConfigWifi) {
                return this.mContext.getText(i);
            }
            return null;
        }
        if (z3) {
            Log.d("InternetDetailsContentController", "No carrier data.");
        }
        return this.mContext.getText(i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.drawable.Drawable getWifiDrawable(com.android.wifitrackerlib.WifiEntry r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.android.wifitrackerlib.HotspotNetworkEntry
            r1 = 0
            r2 = 5
            r3 = 4
            if (r0 == 0) goto L45
            r0 = r7
            com.android.wifitrackerlib.HotspotNetworkEntry r0 = (com.android.wifitrackerlib.HotspotNetworkEntry) r0
            monitor-enter(r0)
            android.net.wifi.sharedconnectivity.app.HotspotNetwork r7 = r0.mHotspotNetworkData     // Catch: java.lang.Throwable -> L42
            if (r7 != 0) goto L11
            monitor-exit(r0)
            goto L1a
        L11:
            android.net.wifi.sharedconnectivity.app.NetworkProviderInfo r7 = r7.getNetworkProviderInfo()     // Catch: java.lang.Throwable -> L42
            int r1 = r7.getDeviceType()     // Catch: java.lang.Throwable -> L42
            monitor-exit(r0)
        L1a:
            android.content.Context r6 = r6.mContext
            r7 = 1
            if (r1 == r7) goto L3a
            r7 = 2
            if (r1 == r7) goto L36
            r7 = 3
            if (r1 == r7) goto L32
            if (r1 == r3) goto L2e
            if (r1 == r2) goto L2a
            goto L3a
        L2a:
            r7 = 2131232719(0x7f0807cf, float:1.8081555E38)
            goto L3d
        L2e:
            r7 = 2131232723(0x7f0807d3, float:1.8081563E38)
            goto L3d
        L32:
            r7 = 2131232720(0x7f0807d0, float:1.8081557E38)
            goto L3d
        L36:
            r7 = 2131232722(0x7f0807d2, float:1.8081561E38)
            goto L3d
        L3a:
            r7 = 2131232721(0x7f0807d1, float:1.808156E38)
        L3d:
            android.graphics.drawable.Drawable r6 = r6.getDrawable(r7)
            return r6
        L42:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L42
            throw r6
        L45:
            int r0 = r7.getLevel()
            r4 = -1
            if (r0 != r4) goto L4e
            r6 = 0
            return r6
        L4e:
            com.android.settingslib.wifi.WifiUtils$InternetIconInjector r6 = r6.mWifiIconInjector
            boolean r0 = r7.shouldShowXLevelIcon()
            int r7 = r7.getLevel()
            android.content.Context r6 = r6.context
            java.lang.String r4 = "Wi-Fi level is out of range! level:"
            java.lang.String r5 = "WifiUtils"
            if (r7 >= 0) goto L64
            com.android.systemui.assist.ui.InvocationLightsView$$ExternalSyntheticOutline0.m(r7, r4, r5)
            goto L6c
        L64:
            if (r7 < r2) goto L6b
            com.android.systemui.assist.ui.InvocationLightsView$$ExternalSyntheticOutline0.m(r7, r4, r5)
            r1 = r3
            goto L6c
        L6b:
            r1 = r7
        L6c:
            if (r0 == 0) goto L73
            int[] r7 = com.android.settingslib.wifi.WifiUtils.NO_INTERNET_WIFI_PIE
            r7 = r7[r1]
            goto L77
        L73:
            int[] r7 = com.android.settingslib.wifi.WifiUtils.WIFI_PIE
            r7 = r7[r1]
        L77:
            android.graphics.drawable.Drawable r6 = r6.getDrawable(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.getWifiDrawable(com.android.wifitrackerlib.WifiEntry):android.graphics.drawable.Drawable");
    }

    public final boolean isAirplaneModeEnabled() {
        return this.mGlobalSettings.getInt(0, "airplane_mode_on") != 0;
    }

    public final boolean isCarrierNetworkActive() {
        MergedCarrierEntry mergedCarrierEntry = this.mAccessPointController.getMergedCarrierEntry();
        return mergedCarrierEntry != null && mergedCarrierEntry.isDefaultNetwork();
    }

    public final boolean isDataStateInService(int i) {
        ServiceState serviceState = (ServiceState) this.mSubIdServiceState.getOrDefault(Integer.valueOf(i), new ServiceState());
        NetworkRegistrationInfo networkRegistrationInfo = serviceState == null ? null : serviceState.getNetworkRegistrationInfo(2, 1);
        if (networkRegistrationInfo == null) {
            return false;
        }
        return networkRegistrationInfo.isRegistered();
    }

    public final boolean isDeviceLocked() {
        return !this.mKeyguardStateController.isUnlocked();
    }

    public final boolean isVoiceStateInService(int i) {
        if (this.mTelephonyManager != null) {
            ServiceState serviceState = (ServiceState) this.mSubIdServiceState.getOrDefault(Integer.valueOf(i), new ServiceState());
            return serviceState != null && serviceState.getState() == 0;
        }
        if (DEBUG) {
            Log.d("InternetDetailsContentController", "TelephonyManager is null, can not detect voice state.");
        }
        return false;
    }

    public final boolean isWifiEnabled() {
        int i = this.mWifiStateWorker.mWifiState;
        return i == 3 || i == 2;
    }

    public final void launchMobileNetworkSettings(View view, int i) {
        if (i == -1) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "launchMobileNetworkSettings fail, invalid subId:", "InternetDetailsContentController");
            return;
        }
        Intent intent = new Intent("android.settings.NETWORK_OPERATOR_SETTINGS");
        Bundle bundle = new Bundle();
        bundle.putString(":settings:fragment_args_key", "auto_data_switch");
        intent.putExtra("android.provider.extra.SUB_ID", i);
        intent.putExtra(":settings:show_fragment_args", bundle);
        startActivity(intent, view);
    }

    public final void launchWifiDetailsSetting(View view, String str) {
        Intent intent;
        if (TextUtils.isEmpty(str)) {
            if (DEBUG) {
                Log.d("InternetDetailsContentController", "connected entry's key is empty");
            }
            intent = null;
        } else {
            Intent intent2 = new Intent("android.settings.WIFI_DETAILS_SETTINGS");
            Bundle bundle = new Bundle();
            bundle.putString("key_chosen_wifientry_key", str);
            intent2.putExtra(":settings:show_fragment_args", bundle);
            intent = intent2;
        }
        if (intent != null) {
            startActivity(intent, view);
        }
    }

    public final void makeOverlayToast(int i) {
        Context context = this.mShadeDialogContextInteractor.getContext();
        Resources resources = context.getResources();
        SystemUIToast systemUIToastCreateToast = this.mToastFactory.createToast(this.mContext, context, resources.getString(i), this.mContext.getPackageName(), UserHandle.myUserId(), resources.getConfiguration().orientation);
        View view = systemUIToastCreateToast.mToastView;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = -2;
        layoutParams.width = -2;
        layoutParams.format = -3;
        layoutParams.type = 2017;
        layoutParams.flags = 152;
        layoutParams.y = systemUIToastCreateToast.getYOffset().intValue();
        int absoluteGravity = Gravity.getAbsoluteGravity(systemUIToastCreateToast.getGravity().intValue(), resources.getConfiguration().getLayoutDirection());
        layoutParams.gravity = absoluteGravity;
        if ((absoluteGravity & 7) == 7) {
            layoutParams.horizontalWeight = 1.0f;
        }
        if ((absoluteGravity & 112) == 112) {
            layoutParams.verticalWeight = 1.0f;
        }
        ((WindowManager) context.getSystemService(WindowManager.class)).addView(view, layoutParams);
        Animator animator = systemUIToastCreateToast.mInAnimator;
        if (animator != null) {
            animator.start();
        }
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        anonymousClass4.val$systemUIToast = systemUIToastCreateToast;
        anonymousClass4.val$toastView = view;
        VarHandle.storeStoreFence();
        this.mHandler.postDelayed(anonymousClass4, SHORT_DURATION_TIMEOUT);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void onAccessPointsChanged(List list) {
        WifiEntry wifiEntry;
        if (this.mCanConfigWifi) {
            int size = list == null ? 0 : list.size();
            boolean z = size > 3;
            ArrayList arrayList = null;
            WifiEntry wifiEntry2 = null;
            if (size > 0) {
                ArrayList arrayList2 = new ArrayList();
                if (z) {
                    size = 3;
                }
                ConnectedWifiInternetMonitor connectedWifiInternetMonitor = this.mConnectedWifiInternetMonitor;
                WifiEntry wifiEntry3 = connectedWifiInternetMonitor.mWifiEntry;
                if (wifiEntry3 != null) {
                    synchronized (wifiEntry3) {
                        wifiEntry3.mListener = null;
                    }
                    connectedWifiInternetMonitor.mWifiEntry = null;
                }
                for (int i = 0; i < size; i++) {
                    WifiEntry wifiEntry4 = (WifiEntry) list.get(i);
                    ConnectedWifiInternetMonitor connectedWifiInternetMonitor2 = this.mConnectedWifiInternetMonitor;
                    if (wifiEntry4 == null) {
                        connectedWifiInternetMonitor2.getClass();
                    } else if (connectedWifiInternetMonitor2.mWifiEntry == null && wifiEntry4.getConnectedState() == 2 && (!wifiEntry4.isDefaultNetwork() || !wifiEntry4.hasInternetAccess())) {
                        connectedWifiInternetMonitor2.mWifiEntry = wifiEntry4;
                        synchronized (wifiEntry4) {
                            wifiEntry4.mListener = connectedWifiInternetMonitor2;
                        }
                    }
                    if (wifiEntry2 == null && wifiEntry4.isDefaultNetwork() && wifiEntry4.hasInternetAccess()) {
                        wifiEntry2 = wifiEntry4;
                    } else {
                        arrayList2.add(wifiEntry4);
                    }
                }
                this.mHasWifiEntries = true;
                wifiEntry = wifiEntry2;
                arrayList = arrayList2;
            } else {
                this.mHasWifiEntries = false;
                wifiEntry = null;
            }
            InternetDialogCallback internetDialogCallback = this.mCallback;
            if (internetDialogCallback != null) {
                internetDialogCallback.onAccessPointsChanged(arrayList, wifiEntry, z);
            }
        }
    }

    public final void onWifiScan(boolean z) {
        if (!isWifiEnabled() || isDeviceLocked()) {
            this.mCallback.onWifiScan(false);
        } else {
            this.mCallback.onWifiScan(z);
        }
    }

    public final void refreshHasActiveSubIdOnDds() {
        if (this.mSubscriptionManager == null) {
            this.mHasActiveSubIdOnDds = false;
            Log.e("InternetDetailsContentController", "SubscriptionManager is null, set mHasActiveSubId = false");
            return;
        }
        int defaultDataSubscriptionId = SubscriptionManager.getDefaultDataSubscriptionId();
        if (defaultDataSubscriptionId == -1) {
            this.mHasActiveSubIdOnDds = false;
            Log.d("InternetDetailsContentController", "DDS is INVALID_SUBSCRIPTION_ID");
            return;
        }
        SubscriptionInfo activeSubscriptionInfo = this.mSubscriptionManager.getActiveSubscriptionInfo(defaultDataSubscriptionId);
        if (activeSubscriptionInfo == null) {
            this.mHasActiveSubIdOnDds = false;
            Log.e("InternetDetailsContentController", "Can't get DDS subscriptionInfo");
        } else if (activeSubscriptionInfo.isOnlyNonTerrestrialNetwork()) {
            this.mHasActiveSubIdOnDds = false;
            Log.d("InternetDetailsContentController", "This is NTN, so do not show mobile data");
        } else {
            this.mHasActiveSubIdOnDds = (activeSubscriptionInfo.isEmbedded() && activeSubscriptionInfo.getProfileClass() == 1) ? false : true;
            Log.i("InternetDetailsContentController", "mHasActiveSubId:" + this.mHasActiveSubIdOnDds);
        }
    }

    public final void registerInternetTelephonyCallback(TelephonyManager telephonyManager, int i) {
        if (this.mSubIdTelephonyCallbackMap.containsKey(Integer.valueOf(i))) {
            return;
        }
        InternetTelephonyCallback internetTelephonyCallback = new InternetTelephonyCallback(i);
        this.mSubIdTelephonyCallbackMap.put(Integer.valueOf(i), internetTelephonyCallback);
        telephonyManager.registerTelephonyCallback(this.mExecutor, internetTelephonyCallback);
    }

    public final void setMobileDataEnabled(int i, Context context, boolean z) {
        TelephonyManager telephonyManager = this.mTelephonyManager;
        boolean z2 = DEBUG;
        if (telephonyManager == null) {
            if (z2) {
                Log.d("InternetDetailsContentController", "TelephonyManager is null, can not set mobile data.");
            }
        } else {
            if (this.mSubscriptionManager == null) {
                if (z2) {
                    Log.d("InternetDetailsContentController", "SubscriptionManager is null, can not set mobile data.");
                    return;
                }
                return;
            }
            telephonyManager.setDataEnabledForReason(0, z);
            InternetDetailsContentController$$ExternalSyntheticLambda8 internetDetailsContentController$$ExternalSyntheticLambda8 = new InternetDetailsContentController$$ExternalSyntheticLambda8();
            internetDetailsContentController$$ExternalSyntheticLambda8.f$0 = this;
            internetDetailsContentController$$ExternalSyntheticLambda8.f$1 = i;
            internetDetailsContentController$$ExternalSyntheticLambda8.f$2 = z;
            VarHandle.storeStoreFence();
            this.mWorkerHandler.post(internetDetailsContentController$$ExternalSyntheticLambda8);
        }
    }

    public final void startActivity(Intent intent, View view) {
        InternetDialogCallback internetDialogCallback;
        DialogTransitionAnimator dialogTransitionAnimator = this.mDialogTransitionAnimator;
        dialogTransitionAnimator.getClass();
        DialogTransitionAnimator.AnonymousClass1 anonymousClass1CreateActivityTransitionController$default = DialogTransitionAnimator.createActivityTransitionController$default(dialogTransitionAnimator, view);
        if (anonymousClass1CreateActivityTransitionController$default == null && (internetDialogCallback = this.mCallback) != null) {
            internetDialogCallback.dismissDialog();
        }
        this.mActivityStarter.postStartActivityDismissingKeyguard(intent, 0, anonymousClass1CreateActivityTransitionController$default);
    }
}
