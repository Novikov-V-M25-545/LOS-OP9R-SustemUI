package com.android.systemui.statusbar.connectivity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkPolicyManager;
import android.net.NetworkRequest;
import android.net.NetworkScoreManager;
import android.net.vcn.VcnUtils;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.net.wifi.WifiNetworkScoreCache;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.Looper;
import android.os.PersistableBundle;
import android.provider.Settings;
import android.telephony.CarrierConfigManager;
import android.telephony.CellSignalStrength;
import android.telephony.ServiceState;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.IndentingPrintWriter;
import android.util.Log;
import android.util.MathUtils;
import android.util.SparseArray;
import androidx.emoji2.text.ConcurrencyHelpers$$ExternalSyntheticLambda0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.settingslib.AccessibilityContentDescriptions;
import com.android.settingslib.SignalIcon$IconGroup;
import com.android.settingslib.mobile.MobileMappings;
import com.android.settingslib.mobile.MobileStatusTracker;
import com.android.settingslib.mobile.TelephonyIcons;
import com.android.settingslib.net.DataUsageController;
import com.android.settingslib.wifi.WifiStatusTracker;
import com.android.settingslib.wifi.WifiStatusTracker$$ExternalSyntheticLambda0;
import com.android.settingslib.wifi.WifiStatusTracker.AnonymousClass3;
import com.android.systemui.Dumpable;
import com.android.systemui.assist.ui.InvocationLightsView$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.demomode.DemoMode;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.qs.tiles.dialog.InternetDialogManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.connectivity.WifiSignalController;
import com.android.systemui.statusbar.pipeline.StatusBarPipelineFlags;
import com.android.systemui.statusbar.pipeline.mobile.util.MobileMappingsProxyImpl;
import com.android.systemui.statusbar.policy.CallbackController;
import com.android.systemui.statusbar.policy.DataSaverControllerImpl;
import com.android.systemui.statusbar.policy.DataSaverControllerImpl.AnonymousClass1;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.telephony.TelephonyListenerManager;
import com.android.systemui.util.CarrierConfigTracker;
import com.android.wifitrackerlib.WifiPickerTracker;
import com.android.wm.shell.R;
import dalvik.annotation.optimization.NeverCompile;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class NetworkControllerImpl extends BroadcastReceiver implements DemoMode, Dumpable, CallbackController {
    public final AccessPointControllerImpl mAccessPoints;
    public int mActiveMobileDataSubscription;
    public boolean mAirplaneMode;
    public final Executor mBgExecutor;
    public final Looper mBgLooper;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public final CallbackHandler mCallbackHandler;
    public final NetworkControllerImpl$$ExternalSyntheticLambda2 mClearForceValidated;
    public MobileMappings.Config mConfig;
    public final BitSet mConnectedTransports;
    public final ConnectivityManager mConnectivityManager;
    public final Context mContext;
    public List mCurrentSubscriptions;
    public final DataSaverControllerImpl mDataSaverController;
    public MobileSignalController mDefaultSignalController;
    public boolean mDemoInetCondition;
    public final DemoModeController mDemoModeController;
    public int mEmergencySource;
    final EthernetSignalController mEthernetSignalController;
    public boolean mForceCellularValidated;
    public final boolean mHasMobileDataFeature;
    public boolean mHasNoSubs;
    public final String[] mHistory;
    public int mHistoryIndex;
    public boolean mInetCondition;
    public final InternetDialogManager mInternetDialogManager;
    public boolean mIsEmergency;
    public NetworkCapabilities mLastDefaultNetworkCapabilities;
    ServiceState mLastServiceState;
    boolean mListening;
    public Locale mLocale;
    public final Object mLock;
    public final LogBuffer mLogBuffer;
    public final Handler mMainHandler;
    public final MobileSignalControllerFactory mMobileFactory;
    final SparseArray mMobileSignalControllers;
    public boolean mNoDefaultNetwork;
    public boolean mNoNetworksAvailable;
    public final TelephonyManager mPhone;
    public final NetworkControllerImpl$$ExternalSyntheticLambda6 mPhoneStateListener;
    public final Handler mReceiverHandler;
    public final NetworkControllerImpl$$ExternalSyntheticLambda2 mRegisterListeners;
    public boolean mSimDetected;
    public final MobileStatusTracker.SubscriptionDefaults mSubDefaults;
    public SubListener mSubscriptionListener;
    public final SubscriptionManager mSubscriptionManager;
    public final TelephonyListenerManager mTelephonyListenerManager;
    public final UserTracker.Callback mUserChangedCallback;
    public boolean mUserSetup;
    public final BitSet mValidatedTransports;
    public final WifiManager mWifiManager;
    final WifiSignalController mWifiSignalController;
    public static final boolean DEBUG = Log.isLoggable("NetworkController", 3);
    public static final boolean CHATTY = Log.isLoggable("NetworkControllerChat", 3);
    public static final SimpleDateFormat SSDF = new SimpleDateFormat("MM-dd HH:mm:ss.SSS");

    /* JADX INFO: renamed from: com.android.systemui.statusbar.connectivity.NetworkControllerImpl$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements UserTracker.Callback {
        public /* synthetic */ NetworkControllerImpl this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            NetworkControllerImpl networkControllerImpl = this.this$0;
            networkControllerImpl.mAccessPoints.mCurrentUser = i;
            networkControllerImpl.updateConnectivity();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.connectivity.NetworkControllerImpl$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements DeviceProvisionedController.DeviceProvisionedListener {
        public /* synthetic */ NetworkControllerImpl this$0;
        public /* synthetic */ DeviceProvisionedController val$deviceProvisionedController;

        @Override // com.android.systemui.statusbar.policy.DeviceProvisionedController.DeviceProvisionedListener
        public final void onUserSetupChanged() {
            NetworkControllerImpl networkControllerImpl = this.this$0;
            boolean zIsCurrentUserSetup = ((DeviceProvisionedControllerImpl) this.val$deviceProvisionedController).isCurrentUserSetup();
            boolean z = NetworkControllerImpl.DEBUG;
            Handler handler = networkControllerImpl.mReceiverHandler;
            NetworkControllerImpl$$ExternalSyntheticLambda12 networkControllerImpl$$ExternalSyntheticLambda12 = new NetworkControllerImpl$$ExternalSyntheticLambda12();
            networkControllerImpl$$ExternalSyntheticLambda12.f$0 = networkControllerImpl;
            networkControllerImpl$$ExternalSyntheticLambda12.f$1 = zIsCurrentUserSetup;
            VarHandle.storeStoreFence();
            handler.post(networkControllerImpl$$ExternalSyntheticLambda12);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.connectivity.NetworkControllerImpl$8, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass8 implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int simSlotIndex;
            int simSlotIndex2;
            SubscriptionInfo subscriptionInfo = (SubscriptionInfo) obj;
            SubscriptionInfo subscriptionInfo2 = (SubscriptionInfo) obj2;
            if (subscriptionInfo.getSimSlotIndex() == subscriptionInfo2.getSimSlotIndex()) {
                simSlotIndex = subscriptionInfo.getSubscriptionId();
                simSlotIndex2 = subscriptionInfo2.getSubscriptionId();
            } else {
                simSlotIndex = subscriptionInfo.getSimSlotIndex();
                simSlotIndex2 = subscriptionInfo2.getSimSlotIndex();
            }
            return simSlotIndex - simSlotIndex2;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SubListener extends SubscriptionManager.OnSubscriptionsChangedListener {
        public SubListener(Looper looper) {
            super(looper);
        }

        @Override // android.telephony.SubscriptionManager.OnSubscriptionsChangedListener
        public final void onSubscriptionsChanged() {
            NetworkControllerImpl networkControllerImpl = NetworkControllerImpl.this;
            boolean z = NetworkControllerImpl.DEBUG;
            networkControllerImpl.updateMobileControllers();
        }
    }

    /* JADX INFO: renamed from: -$$Nest$mgetProcessedTransportTypes, reason: not valid java name */
    public static int[] m2571$$Nest$mgetProcessedTransportTypes(NetworkControllerImpl networkControllerImpl, NetworkCapabilities networkCapabilities) {
        int[] transportTypes = networkCapabilities.getTransportTypes();
        for (int i = 0; i < transportTypes.length; i++) {
            if (transportTypes[i] == 0 && VcnUtils.getWifiInfoFromVcnCaps(networkControllerImpl.mConnectivityManager, networkCapabilities) != null) {
                transportTypes[i] = 1;
                return transportTypes;
            }
        }
        return transportTypes;
    }

    public NetworkControllerImpl(Context context, Looper looper, Executor executor, SubscriptionManager subscriptionManager, CallbackHandler callbackHandler, DeviceProvisionedController deviceProvisionedController, BroadcastDispatcher broadcastDispatcher, UserTracker userTracker, ConnectivityManager connectivityManager, TelephonyManager telephonyManager, TelephonyListenerManager telephonyListenerManager, WifiManager wifiManager, AccessPointControllerImpl accessPointControllerImpl, StatusBarPipelineFlags statusBarPipelineFlags, DemoModeController demoModeController, CarrierConfigTracker carrierConfigTracker, WifiStatusTrackerFactory wifiStatusTrackerFactory, MobileSignalControllerFactory mobileSignalControllerFactory, Handler handler, InternetDialogManager internetDialogManager, DumpManager dumpManager, LogBuffer logBuffer) {
        MobileMappings.Config config = MobileMappings.Config.readConfig(context);
        DataUsageController dataUsageController = new DataUsageController();
        dataUsageController.mContext = context;
        NetworkPolicyManager.from(context);
        dataUsageController.mSubscriptionId = -1;
        VarHandle.storeStoreFence();
        this(context, connectivityManager, telephonyManager, telephonyListenerManager, wifiManager, subscriptionManager, config, looper, executor, callbackHandler, accessPointControllerImpl, statusBarPipelineFlags, dataUsageController, new MobileStatusTracker.SubscriptionDefaults(), deviceProvisionedController, broadcastDispatcher, userTracker, demoModeController, carrierConfigTracker, wifiStatusTrackerFactory, mobileSignalControllerFactory, handler, dumpManager, logBuffer);
        this.mReceiverHandler.post(this.mRegisterListeners);
        this.mInternetDialogManager = internetDialogManager;
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        SignalCallback signalCallback = (SignalCallback) obj;
        signalCallback.setSubs(this.mCurrentSubscriptions);
        signalCallback.setIsAirplaneMode(new IconState(R.drawable.stat_sys_airplane_mode, this.mContext.getString(R.string.accessibility_airplane_mode), this.mAirplaneMode));
        signalCallback.setNoSims(this.mHasNoSubs, this.mSimDetected);
        signalCallback.setConnectivityStatus(this.mNoDefaultNetwork, !this.mInetCondition, this.mNoNetworksAvailable);
        this.mWifiSignalController.notifyListeners(signalCallback);
        this.mEthernetSignalController.notifyListeners(signalCallback);
        for (int i = 0; i < this.mMobileSignalControllers.size(); i++) {
            ((MobileSignalController) this.mMobileSignalControllers.valueAt(i)).notifyListeners(signalCallback);
        }
        this.mCallbackHandler.obtainMessage(7, 1, 0, signalCallback).sendToTarget();
    }

    public final SubscriptionInfo addDemoModeSignalController(int i, int i2) {
        SubscriptionInfo subscriptionInfo = new SubscriptionInfo(i, "", i2, "", "", 0, 0, "", 0, null, null, null, "", false, null, null);
        MobileSignalController mobileSignalControllerCreateMobileSignalController = this.mMobileFactory.createMobileSignalController(this.mConfig, this.mHasMobileDataFeature, this.mPhone.createForSubscriptionId(subscriptionInfo.getSubscriptionId()), this, subscriptionInfo, this.mSubDefaults, this.mReceiverHandler.getLooper());
        this.mMobileSignalControllers.put(i, mobileSignalControllerCreateMobileSignalController);
        ((MobileState) mobileSignalControllerCreateMobileSignalController.mCurrentState).userSetup = true;
        return subscriptionInfo;
    }

    @Override // com.android.systemui.demomode.DemoMode
    public final List demoCommands() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("network");
        return arrayList;
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void dispatchDemoCommand(Bundle bundle, String str) {
        if (this.mDemoModeController.isInDemoMode) {
            String string = bundle.getString("airplane");
            if (string != null) {
                this.mCallbackHandler.setIsAirplaneMode(new IconState(R.drawable.stat_sys_airplane_mode, this.mContext.getString(R.string.accessibility_airplane_mode), string.equals("show")));
            }
            String string2 = bundle.getString("fully");
            if (string2 != null) {
                this.mDemoInetCondition = Boolean.parseBoolean(string2);
                BitSet bitSet = new BitSet();
                if (this.mDemoInetCondition) {
                    bitSet.set(this.mWifiSignalController.mTransportType);
                }
                this.mWifiSignalController.updateConnectivity(bitSet, bitSet);
                for (int i = 0; i < this.mMobileSignalControllers.size(); i++) {
                    MobileSignalController mobileSignalController = (MobileSignalController) this.mMobileSignalControllers.valueAt(i);
                    if (this.mDemoInetCondition) {
                        bitSet.set(mobileSignalController.mTransportType);
                    }
                    mobileSignalController.updateConnectivity(bitSet, bitSet);
                }
            }
            String string3 = bundle.getString("sims");
            if (string3 != null) {
                int iConstrain = MathUtils.constrain(Integer.parseInt(string3), 1, 8);
                ArrayList arrayList = new ArrayList();
                if (iConstrain != this.mMobileSignalControllers.size()) {
                    this.mMobileSignalControllers.clear();
                    int activeSubscriptionInfoCountMax = this.mSubscriptionManager.getActiveSubscriptionInfoCountMax();
                    for (int i2 = activeSubscriptionInfoCountMax; i2 < activeSubscriptionInfoCountMax + iConstrain; i2++) {
                        arrayList.add(addDemoModeSignalController(i2, i2));
                    }
                    this.mCallbackHandler.setSubs(arrayList);
                    for (int i3 = 0; i3 < this.mMobileSignalControllers.size(); i3++) {
                        ((MobileSignalController) this.mMobileSignalControllers.get(this.mMobileSignalControllers.keyAt(i3))).notifyListeners();
                    }
                }
            }
            String string4 = bundle.getString("nosim");
            if (string4 != null) {
                boolean zEquals = string4.equals("show");
                this.mHasNoSubs = zEquals;
                this.mCallbackHandler.setNoSims(zEquals, this.mSimDetected);
            }
            String string5 = bundle.getString("mobile");
            if (string5 != null) {
                boolean zEquals2 = string5.equals("show");
                String string6 = bundle.getString("datatype");
                String string7 = bundle.getString("slot");
                int iConstrain2 = MathUtils.constrain(TextUtils.isEmpty(string7) ? 0 : Integer.parseInt(string7), 0, 8);
                String string8 = bundle.getString("carrierid");
                int i4 = TextUtils.isEmpty(string8) ? 0 : Integer.parseInt(string8);
                ArrayList arrayList2 = new ArrayList();
                while (this.mMobileSignalControllers.size() <= iConstrain2) {
                    int size = this.mMobileSignalControllers.size();
                    arrayList2.add(addDemoModeSignalController(size, size));
                }
                if (!arrayList2.isEmpty()) {
                    this.mCallbackHandler.setSubs(arrayList2);
                }
                MobileSignalController mobileSignalController2 = (MobileSignalController) this.mMobileSignalControllers.valueAt(iConstrain2);
                if (i4 != 0) {
                    ((MobileState) mobileSignalController2.mCurrentState).carrierId = i4;
                }
                ConnectivityState connectivityState = mobileSignalController2.mCurrentState;
                MobileState mobileState = (MobileState) connectivityState;
                mobileState.dataSim = string6 != null;
                mobileState.isDefault = string6 != null;
                mobileState.dataConnected = string6 != null;
                if (string6 != null) {
                    mobileState.iconGroup = string6.equals("1x") ? TelephonyIcons.ONE_X : string6.equals("3g") ? TelephonyIcons.THREE_G : string6.equals("4g") ? TelephonyIcons.FOUR_G : string6.equals("4g+") ? TelephonyIcons.FOUR_G_PLUS : string6.equals("5g") ? TelephonyIcons.NR_5G : string6.equals("5ge") ? TelephonyIcons.LTE_CA_5G_E : string6.equals("5g+") ? TelephonyIcons.NR_5G_PLUS : string6.equals("e") ? TelephonyIcons.E : string6.equals("g") ? TelephonyIcons.G : string6.equals("h") ? TelephonyIcons.H : string6.equals("h+") ? TelephonyIcons.H_PLUS : string6.equals("lte") ? TelephonyIcons.LTE : string6.equals("lte+") ? TelephonyIcons.LTE_PLUS : string6.equals("dis") ? TelephonyIcons.DATA_DISABLED : string6.equals("not") ? TelephonyIcons.NOT_DEFAULT_DATA : TelephonyIcons.UNKNOWN;
                }
                if (bundle.containsKey("roam")) {
                    ((MobileState) connectivityState).roaming = "show".equals(bundle.getString("roam"));
                }
                String string9 = bundle.getString("level");
                if (string9 != null) {
                    MobileState mobileState2 = (MobileState) connectivityState;
                    int iMin = string9.equals("null") ? -1 : Math.min(Integer.parseInt(string9), CellSignalStrength.getNumSignalStrengthLevels());
                    mobileState2.level = iMin;
                    mobileState2.connected = iMin >= 0;
                }
                if (bundle.containsKey("inflate")) {
                    for (int i5 = 0; i5 < this.mMobileSignalControllers.size(); i5++) {
                        ((MobileSignalController) this.mMobileSignalControllers.valueAt(i5)).mInflateSignalStrengths = "true".equals(bundle.getString("inflate"));
                    }
                }
                String string10 = bundle.getString("activity");
                if (string10 != null) {
                    ((MobileState) connectivityState).dataConnected = true;
                    string10.hashCode();
                    switch (string10) {
                        case "in":
                            mobileSignalController2.setActivity(1);
                            break;
                        case "out":
                            mobileSignalController2.setActivity(2);
                            break;
                        case "inout":
                            mobileSignalController2.setActivity(3);
                            break;
                        default:
                            mobileSignalController2.setActivity(0);
                            break;
                    }
                } else {
                    mobileSignalController2.setActivity(0);
                }
                ((MobileState) connectivityState).enabled = zEquals2;
                mobileSignalController2.notifyListeners();
            }
            String string11 = bundle.getString("carriernetworkchange");
            if (string11 != null) {
                boolean zEquals3 = string11.equals("show");
                for (int i6 = 0; i6 < this.mMobileSignalControllers.size(); i6++) {
                    MobileSignalController mobileSignalController3 = (MobileSignalController) this.mMobileSignalControllers.valueAt(i6);
                    ((MobileState) mobileSignalController3.mCurrentState).carrierNetworkChangeMode = zEquals3;
                    mobileSignalController3.updateTelephony();
                }
            }
        }
    }

    public void doUpdateMobileControllers() {
        List completeActiveSubscriptionInfoList = this.mSubscriptionManager.getCompleteActiveSubscriptionInfoList();
        if (completeActiveSubscriptionInfoList == null) {
            completeActiveSubscriptionInfoList = Collections.EMPTY_LIST;
        }
        if (completeActiveSubscriptionInfoList.size() == 2) {
            SubscriptionInfo subscriptionInfo = completeActiveSubscriptionInfoList.get(0);
            SubscriptionInfo subscriptionInfo2 = completeActiveSubscriptionInfoList.get(1);
            if (subscriptionInfo.getGroupUuid() != null && subscriptionInfo.getGroupUuid().equals(subscriptionInfo2.getGroupUuid()) && (subscriptionInfo.isOpportunistic() || subscriptionInfo2.isOpportunistic())) {
                if (CarrierConfigManager.getDefaultConfig().getBoolean("always_show_primary_signal_bar_in_opportunistic_network_boolean")) {
                    if (!subscriptionInfo.isOpportunistic()) {
                        subscriptionInfo = subscriptionInfo2;
                    }
                    completeActiveSubscriptionInfoList.remove(subscriptionInfo);
                } else {
                    if (subscriptionInfo.getSubscriptionId() == this.mActiveMobileDataSubscription) {
                        subscriptionInfo = subscriptionInfo2;
                    }
                    completeActiveSubscriptionInfoList.remove(subscriptionInfo);
                }
            }
        }
        if (hasCorrectMobileControllers(completeActiveSubscriptionInfoList)) {
            updateNoSims();
            return;
        }
        synchronized (this.mLock) {
            setCurrentSubscriptionsLocked(completeActiveSubscriptionInfoList);
        }
        updateNoSims();
        recalculateEmergency();
    }

    @Override // com.android.systemui.Dumpable
    @NeverCompile
    public final void dump(PrintWriter printWriter, String[] strArr) {
        String str;
        StringBuilder sbM = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(printWriter, "NetworkController state:", "  mUserSetup=");
        sbM.append(this.mUserSetup);
        printWriter.println(sbM.toString());
        printWriter.println("  - telephony ------");
        printWriter.print("  hasVoiceCallingFeature()=");
        printWriter.println(this.mPhone.getPhoneType() != 0);
        StringBuilder sbM2 = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("  mListening="), this.mListening, printWriter, "  mActiveMobileDataSubscription=");
        sbM2.append(this.mActiveMobileDataSubscription);
        printWriter.println(sbM2.toString());
        printWriter.println("  - connectivity ------");
        printWriter.print("  mConnectedTransports=");
        printWriter.println(this.mConnectedTransports);
        printWriter.print("  mValidatedTransports=");
        printWriter.println(this.mValidatedTransports);
        printWriter.print("  mInetCondition=");
        printWriter.println(this.mInetCondition);
        printWriter.print("  mAirplaneMode=");
        printWriter.println(this.mAirplaneMode);
        printWriter.print("  mLocale=");
        printWriter.println(this.mLocale);
        printWriter.print("  mLastServiceState=");
        printWriter.println(this.mLastServiceState);
        printWriter.print("  mIsEmergency=");
        printWriter.println(this.mIsEmergency);
        printWriter.print("  mEmergencySource=");
        int i = this.mEmergencySource;
        if (i > 300) {
            str = "ASSUMED_VOICE_CONTROLLER(" + (i - 200) + ")";
        } else if (i > 300) {
            str = "NO_SUB(" + (i - 300) + ")";
        } else if (i > 200) {
            str = "VOICE_CONTROLLER(" + (i - 200) + ")";
        } else if (i > 100) {
            str = "FIRST_CONTROLLER(" + (i - 100) + ")";
        } else {
            str = i == 0 ? "NO_CONTROLLERS" : "UNKNOWN_SOURCE";
        }
        printWriter.println(str);
        printWriter.println("  - DefaultNetworkCallback -----");
        int i2 = 0;
        for (int i3 = 0; i3 < 16; i3++) {
            if (this.mHistory[i3] != null) {
                i2++;
            }
        }
        for (int i4 = this.mHistoryIndex + 15; i4 >= (this.mHistoryIndex + 16) - i2; i4 += -1) {
            printWriter.println("  Previous NetworkCallback(" + ((this.mHistoryIndex + 16) - i4) + "): " + this.mHistory[i4 & 15]);
        }
        printWriter.println("  - config ------");
        for (int i5 = 0; i5 < this.mMobileSignalControllers.size(); i5++) {
            ((MobileSignalController) this.mMobileSignalControllers.valueAt(i5)).dump(printWriter);
        }
        this.mWifiSignalController.dump(printWriter);
        this.mEthernetSignalController.dump(printWriter);
        AccessPointControllerImpl accessPointControllerImpl = this.mAccessPoints;
        accessPointControllerImpl.getClass();
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter);
        indentingPrintWriter.println("AccessPointControllerImpl:");
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("Callbacks: " + Arrays.toString(accessPointControllerImpl.mCallbacks.toArray()));
        indentingPrintWriter.println("WifiPickerTracker: " + accessPointControllerImpl.mWifiPickerTracker.toString());
        if (accessPointControllerImpl.mWifiPickerTracker != null && !accessPointControllerImpl.mCallbacks.isEmpty()) {
            indentingPrintWriter.println("Connected: " + accessPointControllerImpl.mWifiPickerTracker.mConnectedWifiEntry);
            StringBuilder sb = new StringBuilder("Other wifi entries: ");
            WifiPickerTracker wifiPickerTracker = accessPointControllerImpl.mWifiPickerTracker;
            wifiPickerTracker.getClass();
            sb.append(Arrays.toString(new ArrayList(wifiPickerTracker.mWifiEntries).toArray()));
            indentingPrintWriter.println(sb.toString());
        } else if (accessPointControllerImpl.mWifiPickerTracker != null) {
            indentingPrintWriter.println("WifiPickerTracker not started, cannot get reliable entries");
        }
        indentingPrintWriter.decreaseIndent();
        CallbackHandler callbackHandler = this.mCallbackHandler;
        String[] strArr2 = callbackHandler.mHistory;
        printWriter.println("  - CallbackHandler -----");
        int i6 = 0;
        for (int i7 = 0; i7 < 64; i7++) {
            if (strArr2[i7] != null) {
                i6++;
            }
        }
        for (int i8 = callbackHandler.mHistoryIndex + 63; i8 >= (callbackHandler.mHistoryIndex + 64) - i6; i8 += -1) {
            printWriter.println("  Previous Callback(" + ((callbackHandler.mHistoryIndex + 64) - i8) + "): " + strArr2[i8 & 63]);
        }
    }

    public final MobileSignalController getControllerWithSubId(int i) {
        if (!SubscriptionManager.isValidSubscriptionId(i)) {
            if (DEBUG) {
                Log.e("NetworkController", "No data sim selected");
            }
            return this.mDefaultSignalController;
        }
        if (this.mMobileSignalControllers.indexOfKey(i) >= 0) {
            return (MobileSignalController) this.mMobileSignalControllers.get(i);
        }
        if (DEBUG) {
            InvocationLightsView$$ExternalSyntheticOutline0.m(i, "Cannot find controller for data sub: ", "NetworkController");
        }
        return this.mDefaultSignalController;
    }

    public void handleConfigurationChanged() {
        updateMobileControllers();
        for (int i = 0; i < this.mMobileSignalControllers.size(); i++) {
            MobileSignalController mobileSignalController = (MobileSignalController) this.mMobileSignalControllers.valueAt(i);
            mobileSignalController.mConfig = this.mConfig;
            Context context = mobileSignalController.mContext;
            int subscriptionId = mobileSignalController.mSubscriptionInfo.getSubscriptionId();
            CarrierConfigManager carrierConfigManager = (CarrierConfigManager) context.getSystemService(CarrierConfigManager.class);
            PersistableBundle configForSubId = carrierConfigManager != null ? carrierConfigManager.getConfigForSubId(subscriptionId) : null;
            mobileSignalController.mInflateSignalStrengths = configForSubId != null && configForSubId.getBoolean("inflate_signal_strength_bool", false);
            MobileMappingsProxyImpl mobileMappingsProxyImpl = mobileSignalController.mMobileMappingsProxy;
            MobileMappings.Config config = mobileSignalController.mConfig;
            mobileMappingsProxyImpl.getClass();
            mobileSignalController.mNetworkToIconLookup = MobileMappings.mapIconSets(config);
            mobileSignalController.mDefaultIcons = MobileMappingsProxyImpl.getDefaultIcons(mobileSignalController.mConfig);
            mobileSignalController.updateTelephony();
        }
        refreshLocale();
    }

    public boolean hasCorrectMobileControllers(List list) {
        if (list.size() != this.mMobileSignalControllers.size()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (this.mMobileSignalControllers.indexOfKey(((SubscriptionInfo) it.next()).getSubscriptionId()) < 0) {
                return false;
            }
        }
        return true;
    }

    public boolean isUserSetup() {
        return this.mUserSetup;
    }

    public final void notifyAllListeners() {
        notifyListeners$1();
        for (int i = 0; i < this.mMobileSignalControllers.size(); i++) {
            ((MobileSignalController) this.mMobileSignalControllers.valueAt(i)).notifyListeners();
        }
        this.mWifiSignalController.notifyListeners();
        this.mEthernetSignalController.notifyListeners();
    }

    public final void notifyListeners$1() {
        this.mCallbackHandler.setIsAirplaneMode(new IconState(R.drawable.stat_sys_airplane_mode, this.mContext.getString(R.string.accessibility_airplane_mode), this.mAirplaneMode));
        this.mCallbackHandler.setNoSims(this.mHasNoSubs, this.mSimDetected);
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeFinished() {
        if (DEBUG) {
            Log.d("NetworkController", "Exiting demo mode");
        }
        updateMobileControllers();
        for (int i = 0; i < this.mMobileSignalControllers.size(); i++) {
            MobileSignalController mobileSignalController = (MobileSignalController) this.mMobileSignalControllers.valueAt(i);
            mobileSignalController.mCurrentState.copyFrom(mobileSignalController.mLastState);
        }
        WifiSignalController wifiSignalController = this.mWifiSignalController;
        wifiSignalController.mCurrentState.copyFrom(wifiSignalController.mLastState);
        this.mReceiverHandler.post(this.mRegisterListeners);
        notifyAllListeners();
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeStarted() {
        if (DEBUG) {
            Log.d("NetworkController", "Entering demo mode");
        }
        this.mListening = false;
        for (int i = 0; i < this.mMobileSignalControllers.size(); i++) {
            MobileSignalController mobileSignalController = (MobileSignalController) this.mMobileSignalControllers.valueAt(i);
            mobileSignalController.mMobileStatusTracker.setListening(false);
            mobileSignalController.mContext.getContentResolver().unregisterContentObserver(mobileSignalController.mObserver);
        }
        this.mSubscriptionManager.removeOnSubscriptionsChangedListener(this.mSubscriptionListener);
        this.mBroadcastDispatcher.unregisterReceiver(this);
        this.mDemoInetCondition = this.mInetCondition;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int i;
        int i2;
        if (CHATTY) {
            Log.d("NetworkController", "onReceive: intent=" + intent);
        }
        String action = intent.getAction();
        LogBuffer logBuffer = this.mLogBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("NetworkController", LogLevel.INFO, new NetworkControllerImpl$$ExternalSyntheticLambda8(), null);
        logMessageObtain.setStr1(action);
        logBuffer.commit(logMessageObtain);
        action.hashCode();
        i = 2;
        i2 = 6;
        switch (action) {
            case "android.intent.action.SERVICE_STATE":
                this.mLastServiceState = ServiceState.newFromBundle(intent.getExtras());
                if (this.mMobileSignalControllers.size() == 0) {
                    recalculateEmergency();
                    return;
                }
                return;
            case "android.intent.action.ACTION_DEFAULT_VOICE_SUBSCRIPTION_CHANGED":
                recalculateEmergency();
                return;
            case "android.net.conn.CONNECTIVITY_CHANGE":
                updateConnectivity();
                return;
            case "android.telephony.action.CARRIER_CONFIG_CHANGED":
                this.mConfig = MobileMappings.Config.readConfig(this.mContext);
                Handler handler = this.mReceiverHandler;
                NetworkControllerImpl$$ExternalSyntheticLambda2 networkControllerImpl$$ExternalSyntheticLambda2 = new NetworkControllerImpl$$ExternalSyntheticLambda2(i2);
                networkControllerImpl$$ExternalSyntheticLambda2.f$0 = this;
                VarHandle.storeStoreFence();
                handler.post(networkControllerImpl$$ExternalSyntheticLambda2);
                return;
            case "android.intent.action.AIRPLANE_MODE":
                refreshLocale();
                updateAirplaneMode(false);
                return;
            case "android.telephony.action.SUBSCRIPTION_CARRIER_IDENTITY_CHANGED":
                int intExtra = intent.getIntExtra("android.telephony.extra.SUBSCRIPTION_ID", -1);
                if (!SubscriptionManager.isValidSubscriptionId(intExtra) || this.mMobileSignalControllers.indexOfKey(intExtra) < 0) {
                    return;
                }
                ((MobileSignalController) this.mMobileSignalControllers.get(intExtra)).handleBroadcast(intent);
                return;
            case "android.intent.action.SIM_STATE_CHANGED":
                if (intent.getBooleanExtra("rebroadcastOnUnlock", false)) {
                    return;
                }
                updateMobileControllers();
                return;
            case "android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED":
                break;
            case "android.settings.panel.action.INTERNET_CONNECTIVITY":
                Handler handler2 = this.mMainHandler;
                NetworkControllerImpl$$ExternalSyntheticLambda2 networkControllerImpl$$ExternalSyntheticLambda22 = new NetworkControllerImpl$$ExternalSyntheticLambda2(i);
                networkControllerImpl$$ExternalSyntheticLambda22.f$0 = this;
                VarHandle.storeStoreFence();
                handler2.post(networkControllerImpl$$ExternalSyntheticLambda22);
                return;
            default:
                int intExtra2 = intent.getIntExtra("android.telephony.extra.SUBSCRIPTION_INDEX", -1);
                if (SubscriptionManager.isValidSubscriptionId(intExtra2)) {
                    if (this.mMobileSignalControllers.indexOfKey(intExtra2) >= 0) {
                        ((MobileSignalController) this.mMobileSignalControllers.get(intExtra2)).handleBroadcast(intent);
                        return;
                    } else {
                        updateMobileControllers();
                        return;
                    }
                }
                WifiSignalController wifiSignalController = this.mWifiSignalController;
                wifiSignalController.getClass();
                WifiSignalController$$ExternalSyntheticLambda2 wifiSignalController$$ExternalSyntheticLambda2 = new WifiSignalController$$ExternalSyntheticLambda2();
                wifiSignalController$$ExternalSyntheticLambda2.f$0 = wifiSignalController;
                wifiSignalController$$ExternalSyntheticLambda2.f$1 = intent;
                VarHandle.storeStoreFence();
                wifiSignalController.doInBackground(wifiSignalController$$ExternalSyntheticLambda2);
                return;
        }
        for (int i3 = 0; i3 < this.mMobileSignalControllers.size(); i3++) {
            ((MobileSignalController) this.mMobileSignalControllers.valueAt(i3)).handleBroadcast(intent);
        }
        this.mConfig = MobileMappings.Config.readConfig(this.mContext);
        Handler handler3 = this.mReceiverHandler;
        NetworkControllerImpl$$ExternalSyntheticLambda2 networkControllerImpl$$ExternalSyntheticLambda23 = new NetworkControllerImpl$$ExternalSyntheticLambda2(i2);
        networkControllerImpl$$ExternalSyntheticLambda23.f$0 = this;
        VarHandle.storeStoreFence();
        handler3.post(networkControllerImpl$$ExternalSyntheticLambda23);
    }

    public final void pushConnectivityToSignals() {
        for (int i = 0; i < this.mMobileSignalControllers.size(); i++) {
            ((MobileSignalController) this.mMobileSignalControllers.valueAt(i)).updateConnectivity(this.mConnectedTransports, this.mValidatedTransports);
        }
        this.mWifiSignalController.updateConnectivity(this.mConnectedTransports, this.mValidatedTransports);
        EthernetSignalController ethernetSignalController = this.mEthernetSignalController;
        BitSet bitSet = this.mConnectedTransports;
        BitSet bitSet2 = this.mValidatedTransports;
        ConnectivityState connectivityState = ethernetSignalController.mCurrentState;
        int i2 = ethernetSignalController.mTransportType;
        connectivityState.connected = bitSet.get(i2);
        connectivityState.inetCondition = bitSet2.get(i2) ? 1 : 0;
        ethernetSignalController.notifyListenersIfNecessary();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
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
    public final void recalculateEmergency() {
        ?? r1 = 1;
        r1 = 1;
        if (this.mMobileSignalControllers.size() == 0) {
            this.mEmergencySource = 0;
            ServiceState serviceState = this.mLastServiceState;
            if (serviceState == null || !serviceState.isEmergencyOnly()) {
                r1 = 0;
            }
        } else {
            this.mSubDefaults.getClass();
            int defaultVoiceSubscriptionId = SubscriptionManager.getDefaultVoiceSubscriptionId();
            if (!SubscriptionManager.isValidSubscriptionId(defaultVoiceSubscriptionId)) {
                for (int i = 0; i < this.mMobileSignalControllers.size(); i++) {
                    MobileSignalController mobileSignalController = (MobileSignalController) this.mMobileSignalControllers.valueAt(i);
                    if (!((MobileState) mobileSignalController.mCurrentState).isEmergency) {
                        this.mEmergencySource = mobileSignalController.mSubscriptionInfo.getSubscriptionId() + 100;
                        if (DEBUG) {
                            Log.d("NetworkController", "Found emergency " + mobileSignalController.mTag);
                        }
                        r1 = 0;
                    }
                }
            }
            if (this.mMobileSignalControllers.indexOfKey(defaultVoiceSubscriptionId) >= 0) {
                this.mEmergencySource = defaultVoiceSubscriptionId + 200;
                if (DEBUG) {
                    ExifInterface$$ExternalSyntheticOutline0.m(defaultVoiceSubscriptionId, "Getting emergency from ", "NetworkController");
                }
                r1 = ((MobileState) ((MobileSignalController) this.mMobileSignalControllers.get(defaultVoiceSubscriptionId)).mCurrentState).isEmergency;
            } else if (this.mMobileSignalControllers.size() == 1) {
                this.mEmergencySource = this.mMobileSignalControllers.keyAt(0) + 400;
                if (DEBUG) {
                    Log.d("NetworkController", "Getting assumed emergency from " + this.mMobileSignalControllers.keyAt(0));
                }
                r1 = ((MobileState) ((MobileSignalController) this.mMobileSignalControllers.valueAt(0)).mCurrentState).isEmergency;
            } else {
                if (DEBUG) {
                    InvocationLightsView$$ExternalSyntheticOutline0.m(defaultVoiceSubscriptionId, "Cannot find controller for voice sub: ", "NetworkController");
                }
                this.mEmergencySource = defaultVoiceSubscriptionId + 300;
            }
        }
        this.mIsEmergency = r1;
        this.mCallbackHandler.obtainMessage(0, r1, 0).sendToTarget();
    }

    public final void refreshLocale() {
        Locale locale = this.mContext.getResources().getConfiguration().locale;
        if (locale.equals(this.mLocale)) {
            return;
        }
        this.mLocale = locale;
        WifiStatusTracker wifiStatusTracker = this.mWifiSignalController.mWifiTracker;
        wifiStatusTracker.updateStatusLabel();
        Handler handler = wifiStatusTracker.mMainThreadHandler;
        WifiStatusTracker$$ExternalSyntheticLambda0 wifiStatusTracker$$ExternalSyntheticLambda0 = new WifiStatusTracker$$ExternalSyntheticLambda0(0);
        wifiStatusTracker$$ExternalSyntheticLambda0.f$0 = wifiStatusTracker;
        VarHandle.storeStoreFence();
        handler.post(wifiStatusTracker$$ExternalSyntheticLambda0);
        notifyAllListeners();
    }

    public void registerListeners() {
        int i = 0;
        for (int i2 = 0; i2 < this.mMobileSignalControllers.size(); i2++) {
            ((MobileSignalController) this.mMobileSignalControllers.valueAt(i2)).registerListener();
        }
        if (this.mSubscriptionListener == null) {
            this.mSubscriptionListener = new SubListener(this.mBgLooper);
        }
        this.mSubscriptionManager.addOnSubscriptionsChangedListener(this.mSubscriptionListener);
        TelephonyListenerManager telephonyListenerManager = this.mTelephonyListenerManager;
        telephonyListenerManager.mTelephonyCallback.mActiveDataSubscriptionIdListeners.add(this.mPhoneStateListener);
        telephonyListenerManager.updateListening();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.telephony.action.CARRIER_CONFIG_CHANGED");
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.intent.action.AIRPLANE_MODE");
        intentFilter.addAction("android.intent.action.SERVICE_STATE");
        intentFilter.addAction("android.intent.action.SIM_STATE_CHANGED");
        intentFilter.addAction("android.settings.panel.action.INTERNET_CONNECTIVITY");
        intentFilter.addAction("android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED");
        intentFilter.addAction("android.intent.action.ACTION_DEFAULT_VOICE_SUBSCRIPTION_CHANGED");
        intentFilter.addAction("android.telephony.action.SERVICE_PROVIDERS_UPDATED");
        intentFilter.addAction("android.telephony.action.SUBSCRIPTION_CARRIER_IDENTITY_CHANGED");
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        this.mBroadcastDispatcher.registerReceiverWithHandler(this, intentFilter, this.mReceiverHandler);
        this.mListening = true;
        Handler handler = this.mReceiverHandler;
        NetworkControllerImpl$$ExternalSyntheticLambda2 networkControllerImpl$$ExternalSyntheticLambda2 = new NetworkControllerImpl$$ExternalSyntheticLambda2(1);
        networkControllerImpl$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        handler.post(networkControllerImpl$$ExternalSyntheticLambda2);
        Handler handler2 = this.mReceiverHandler;
        WifiSignalController wifiSignalController = this.mWifiSignalController;
        Objects.requireNonNull(wifiSignalController);
        NetworkControllerImpl$$ExternalSyntheticLambda2 networkControllerImpl$$ExternalSyntheticLambda22 = new NetworkControllerImpl$$ExternalSyntheticLambda2(7);
        networkControllerImpl$$ExternalSyntheticLambda22.f$0 = wifiSignalController;
        VarHandle.storeStoreFence();
        handler2.post(networkControllerImpl$$ExternalSyntheticLambda22);
        Handler handler3 = this.mReceiverHandler;
        NetworkControllerImpl$$ExternalSyntheticLambda2 networkControllerImpl$$ExternalSyntheticLambda23 = new NetworkControllerImpl$$ExternalSyntheticLambda2(i);
        networkControllerImpl$$ExternalSyntheticLambda23.f$0 = this;
        VarHandle.storeStoreFence();
        handler3.post(networkControllerImpl$$ExternalSyntheticLambda23);
        updateMobileControllers();
        Handler handler4 = this.mReceiverHandler;
        NetworkControllerImpl$$ExternalSyntheticLambda2 networkControllerImpl$$ExternalSyntheticLambda24 = new NetworkControllerImpl$$ExternalSyntheticLambda2(3);
        networkControllerImpl$$ExternalSyntheticLambda24.f$0 = this;
        VarHandle.storeStoreFence();
        handler4.post(networkControllerImpl$$ExternalSyntheticLambda24);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        this.mCallbackHandler.obtainMessage(7, 0, 0, (SignalCallback) obj).sendToTarget();
    }

    public void setCurrentSubscriptionsLocked(List list) {
        Collections.sort(list, new AnonymousClass8());
        Locale locale = Locale.US;
        List list2 = this.mCurrentSubscriptions;
        Log.i("NetworkController", "Subscriptions changed: ".concat(String.format(locale, "old=%s, new=%s", list2 != null ? (List) list2.stream().map(new NetworkControllerImpl$$ExternalSyntheticLambda7()).collect(Collectors.toList()) : null, list != null ? (List) list.stream().map(new NetworkControllerImpl$$ExternalSyntheticLambda7()).collect(Collectors.toList()) : null)));
        this.mCurrentSubscriptions = list;
        SparseArray sparseArray = new SparseArray();
        for (int i = 0; i < this.mMobileSignalControllers.size(); i++) {
            sparseArray.put(this.mMobileSignalControllers.keyAt(i), (MobileSignalController) this.mMobileSignalControllers.valueAt(i));
        }
        this.mMobileSignalControllers.clear();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            int subscriptionId = ((SubscriptionInfo) list.get(i2)).getSubscriptionId();
            if (sparseArray.indexOfKey(subscriptionId) >= 0) {
                this.mMobileSignalControllers.put(subscriptionId, (MobileSignalController) sparseArray.get(subscriptionId));
                sparseArray.remove(subscriptionId);
            } else {
                MobileSignalController mobileSignalControllerCreateMobileSignalController = this.mMobileFactory.createMobileSignalController(this.mConfig, this.mHasMobileDataFeature, this.mPhone.createForSubscriptionId(subscriptionId), this, (SubscriptionInfo) list.get(i2), this.mSubDefaults, this.mReceiverHandler.getLooper());
                ((MobileState) mobileSignalControllerCreateMobileSignalController.mCurrentState).userSetup = this.mUserSetup;
                mobileSignalControllerCreateMobileSignalController.notifyListenersIfNecessary();
                this.mMobileSignalControllers.put(subscriptionId, mobileSignalControllerCreateMobileSignalController);
                if (((SubscriptionInfo) list.get(i2)).getSimSlotIndex() == 0) {
                    this.mDefaultSignalController = mobileSignalControllerCreateMobileSignalController;
                }
                if (this.mListening) {
                    mobileSignalControllerCreateMobileSignalController.registerListener();
                }
            }
        }
        if (this.mListening) {
            for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                int iKeyAt = sparseArray.keyAt(i3);
                if (sparseArray.get(iKeyAt) == this.mDefaultSignalController) {
                    this.mDefaultSignalController = null;
                }
                MobileSignalController mobileSignalController = (MobileSignalController) sparseArray.get(iKeyAt);
                mobileSignalController.mMobileStatusTracker.setListening(false);
                mobileSignalController.mContext.getContentResolver().unregisterContentObserver(mobileSignalController.mObserver);
            }
        }
        this.mCallbackHandler.setSubs(list);
        notifyAllListeners();
        pushConnectivityToSignals();
        updateAirplaneMode(true);
    }

    public void setNoNetworksAvailable(boolean z) {
        this.mNoNetworksAvailable = z;
    }

    public final void updateAirplaneMode(boolean z) {
        boolean z2 = Settings.Global.getInt(this.mContext.getContentResolver(), "airplane_mode_on", 0) == 1;
        if (z2 != this.mAirplaneMode || z) {
            this.mAirplaneMode = z2;
            for (int i = 0; i < this.mMobileSignalControllers.size(); i++) {
                MobileSignalController mobileSignalController = (MobileSignalController) this.mMobileSignalControllers.valueAt(i);
                ((MobileState) mobileSignalController.mCurrentState).airplaneMode = this.mAirplaneMode;
                mobileSignalController.notifyListenersIfNecessary();
            }
            notifyListeners$1();
        }
    }

    public final void updateConnectivity() {
        this.mConnectedTransports.clear();
        this.mValidatedTransports.clear();
        NetworkCapabilities networkCapabilities = this.mLastDefaultNetworkCapabilities;
        boolean z = false;
        if (networkCapabilities != null) {
            for (int i : networkCapabilities.getTransportTypes()) {
                if (i == 0 || i == 1 || i == 3) {
                    if (i != 0 || VcnUtils.getWifiInfoFromVcnCaps(this.mConnectivityManager, this.mLastDefaultNetworkCapabilities) == null) {
                        this.mConnectedTransports.set(i);
                        if (this.mLastDefaultNetworkCapabilities.hasCapability(16)) {
                            this.mValidatedTransports.set(i);
                        }
                    } else {
                        this.mConnectedTransports.set(1);
                        if (this.mLastDefaultNetworkCapabilities.hasCapability(16)) {
                            this.mValidatedTransports.set(1);
                        }
                    }
                }
            }
        }
        if (this.mForceCellularValidated) {
            this.mValidatedTransports.set(0);
        }
        if (CHATTY) {
            Log.d("NetworkController", "updateConnectivity: mConnectedTransports=" + this.mConnectedTransports);
            Log.d("NetworkController", "updateConnectivity: mValidatedTransports=" + this.mValidatedTransports);
        }
        this.mInetCondition = this.mValidatedTransports.get(0) || this.mValidatedTransports.get(1) || this.mValidatedTransports.get(3);
        pushConnectivityToSignals();
        if (!this.mConnectedTransports.get(0) && !this.mConnectedTransports.get(1) && !this.mConnectedTransports.get(3)) {
            z = true;
        }
        this.mNoDefaultNetwork = z;
        this.mCallbackHandler.setConnectivityStatus(z, !this.mInetCondition, this.mNoNetworksAvailable);
    }

    public final void updateMobileControllers() {
        if (this.mListening) {
            doUpdateMobileControllers();
        }
    }

    public void updateNoSims() {
        boolean z = false;
        boolean z2 = this.mHasMobileDataFeature && this.mMobileSignalControllers.size() == 0;
        int activeModemCount = this.mPhone.getActiveModemCount();
        int i = 0;
        while (true) {
            if (i < activeModemCount) {
                int simState = this.mPhone.getSimState(i);
                if (simState != 1 && simState != 0) {
                    z = true;
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        if (z2 == this.mHasNoSubs && z == this.mSimDetected) {
            return;
        }
        this.mHasNoSubs = z2;
        this.mSimDetected = z;
        this.mCallbackHandler.setNoSims(z2, z);
    }

    public NetworkControllerImpl(Context context, ConnectivityManager connectivityManager, TelephonyManager telephonyManager, TelephonyListenerManager telephonyListenerManager, WifiManager wifiManager, SubscriptionManager subscriptionManager, MobileMappings.Config config, Looper looper, Executor executor, CallbackHandler callbackHandler, AccessPointControllerImpl accessPointControllerImpl, StatusBarPipelineFlags statusBarPipelineFlags, DataUsageController dataUsageController, MobileStatusTracker.SubscriptionDefaults subscriptionDefaults, DeviceProvisionedController deviceProvisionedController, BroadcastDispatcher broadcastDispatcher, UserTracker userTracker, DemoModeController demoModeController, CarrierConfigTracker carrierConfigTracker, WifiStatusTrackerFactory wifiStatusTrackerFactory, MobileSignalControllerFactory mobileSignalControllerFactory, Handler handler, DumpManager dumpManager, LogBuffer logBuffer) {
        this.mLock = new Object();
        this.mActiveMobileDataSubscription = -1;
        this.mMobileSignalControllers = new SparseArray();
        this.mConnectedTransports = new BitSet();
        this.mValidatedTransports = new BitSet();
        this.mAirplaneMode = false;
        this.mNoDefaultNetwork = false;
        this.mNoNetworksAvailable = true;
        this.mLocale = null;
        this.mCurrentSubscriptions = new ArrayList();
        this.mHistory = new String[16];
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass2;
        NetworkControllerImpl$$ExternalSyntheticLambda2 networkControllerImpl$$ExternalSyntheticLambda2 = new NetworkControllerImpl$$ExternalSyntheticLambda2(4);
        networkControllerImpl$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mClearForceValidated = networkControllerImpl$$ExternalSyntheticLambda2;
        NetworkControllerImpl$$ExternalSyntheticLambda2 networkControllerImpl$$ExternalSyntheticLambda22 = new NetworkControllerImpl$$ExternalSyntheticLambda2(5);
        networkControllerImpl$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        this.mRegisterListeners = networkControllerImpl$$ExternalSyntheticLambda22;
        this.mContext = context;
        this.mTelephonyListenerManager = telephonyListenerManager;
        this.mConfig = config;
        this.mMainHandler = handler;
        Handler handler2 = new Handler(looper);
        this.mReceiverHandler = handler2;
        this.mBgLooper = looper;
        this.mBgExecutor = executor;
        this.mCallbackHandler = callbackHandler;
        DataSaverControllerImpl dataSaverControllerImpl = new DataSaverControllerImpl();
        dataSaverControllerImpl.mHandler = new Handler(Looper.getMainLooper());
        dataSaverControllerImpl.mListeners = new ArrayList();
        dataSaverControllerImpl.mPolicyListener = dataSaverControllerImpl.new AnonymousClass1();
        dataSaverControllerImpl.mPolicyManager = NetworkPolicyManager.from(context);
        VarHandle.storeStoreFence();
        this.mDataSaverController = dataSaverControllerImpl;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mMobileFactory = mobileSignalControllerFactory;
        this.mSubscriptionManager = subscriptionManager;
        this.mSubDefaults = subscriptionDefaults;
        this.mConnectivityManager = connectivityManager;
        boolean zIsDataCapable = telephonyManager.isDataCapable();
        this.mHasMobileDataFeature = zIsDataCapable;
        this.mDemoModeController = demoModeController;
        this.mLogBuffer = logBuffer;
        this.mPhone = telephonyManager;
        this.mWifiManager = wifiManager;
        this.mLocale = context.getResources().getConfiguration().locale;
        this.mAccessPoints = accessPointControllerImpl;
        dataUsageController.getClass();
        WifiSignalController wifiSignalController = new WifiSignalController("WifiSignalController", context, 1, callbackHandler, this);
        SignalIcon$IconGroup signalIcon$IconGroup = WifiIcons.UNMERGED_WIFI;
        wifiSignalController.mUnmergedWifiIconGroup = signalIcon$IconGroup;
        wifiSignalController.mCarrierMergedWifiIconGroup = TelephonyIcons.CARRIER_MERGED_WIFI;
        wifiSignalController.mBgHandler = handler2;
        wifiSignalController.mWifiManager = wifiManager;
        WifiSignalController$$ExternalSyntheticLambda0 wifiSignalController$$ExternalSyntheticLambda0 = new WifiSignalController$$ExternalSyntheticLambda0(0);
        wifiSignalController$$ExternalSyntheticLambda0.f$0 = wifiSignalController;
        VarHandle.storeStoreFence();
        wifiStatusTrackerFactory.getClass();
        Context context2 = wifiStatusTrackerFactory.mContext;
        WifiManager wifiManager2 = wifiStatusTrackerFactory.mWifiManager;
        NetworkScoreManager networkScoreManager = wifiStatusTrackerFactory.mNetworkScoreManager;
        ConnectivityManager connectivityManager2 = wifiStatusTrackerFactory.mConnectivityManager;
        Handler handler3 = wifiStatusTrackerFactory.mMainHandler;
        WifiStatusTracker wifiStatusTracker = new WifiStatusTracker();
        wifiStatusTracker.mNetworks = new HashSet();
        wifiStatusTracker.mHistory = new String[32];
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().clearCapabilities().addCapability(15).addTransportType(1).addTransportType(0).build();
        WifiStatusTracker.AnonymousClass1 anonymousClass1 = new WifiStatusTracker.AnonymousClass1(wifiStatusTracker, 0);
        wifiStatusTracker.mNetworkCallback = anonymousClass1;
        WifiStatusTracker.AnonymousClass1 anonymousClass12 = new WifiStatusTracker.AnonymousClass1(wifiStatusTracker, 1);
        wifiStatusTracker.mDefaultNetworkCallback = anonymousClass12;
        wifiStatusTracker.mDefaultNetworkCapabilities = null;
        wifiStatusTracker.mContext = context2;
        wifiStatusTracker.mWifiManager = wifiManager2;
        WifiNetworkScoreCache wifiNetworkScoreCache = new WifiNetworkScoreCache(context2);
        wifiStatusTracker.mWifiNetworkScoreCache = wifiNetworkScoreCache;
        wifiStatusTracker.mNetworkScoreManager = networkScoreManager;
        wifiStatusTracker.mConnectivityManager = connectivityManager2;
        wifiStatusTracker.mCallback = wifiSignalController$$ExternalSyntheticLambda0;
        wifiStatusTracker.mHandler = handler2;
        wifiStatusTracker.mMainThreadHandler = handler3 == null ? new Handler(Looper.getMainLooper()) : handler3;
        WifiStatusTracker.AnonymousClass3 anonymousClass3 = wifiStatusTracker.new AnonymousClass3(handler2);
        wifiStatusTracker.mCacheListener = anonymousClass3;
        VarHandle.storeStoreFence();
        wifiSignalController.mWifiTracker = wifiStatusTracker;
        networkScoreManager.registerNetworkScoreCache(1, wifiNetworkScoreCache, 1);
        wifiNetworkScoreCache.registerListener(anonymousClass3);
        connectivityManager2.registerNetworkCallback(networkRequestBuild, anonymousClass1, handler2);
        connectivityManager2.registerDefaultNetworkCallback(anonymousClass12, handler2);
        wifiSignalController.mHasMobileDataFeature = zIsDataCapable;
        if (wifiManager != null) {
            Executor mainExecutor = context.getMainExecutor();
            WifiSignalController.WifiTrafficStateCallback wifiTrafficStateCallback = new WifiSignalController.WifiTrafficStateCallback();
            wifiTrafficStateCallback.this$0 = wifiSignalController;
            VarHandle.storeStoreFence();
            wifiManager.registerTrafficStateCallback(mainExecutor, wifiTrafficStateCallback);
        }
        WifiState wifiState = (WifiState) wifiSignalController.mCurrentState;
        ((WifiState) wifiSignalController.mLastState).iconGroup = signalIcon$IconGroup;
        wifiState.iconGroup = signalIcon$IconGroup;
        VarHandle.storeStoreFence();
        this.mWifiSignalController = wifiSignalController;
        EthernetSignalController ethernetSignalController = new EthernetSignalController("EthernetSignalController", context, 3, callbackHandler, this);
        int[] iArr = AccessibilityContentDescriptions.ETHERNET_CONNECTION_VALUES;
        SignalIcon$IconGroup signalIcon$IconGroup2 = new SignalIcon$IconGroup("Ethernet Icons", EthernetIcons.ETHERNET_ICONS, null, iArr, 0, 0, 0, 0, iArr[0]);
        ethernetSignalController.mLastState.iconGroup = signalIcon$IconGroup2;
        ethernetSignalController.mCurrentState.iconGroup = signalIcon$IconGroup2;
        this.mEthernetSignalController = ethernetSignalController;
        updateAirplaneMode(true);
        ((UserTrackerImpl) userTracker).addCallback(anonymousClass2, new HandlerExecutor(handler));
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        anonymousClass4.val$deviceProvisionedController = deviceProvisionedController;
        VarHandle.storeStoreFence();
        DeviceProvisionedControllerImpl deviceProvisionedControllerImpl = (DeviceProvisionedControllerImpl) deviceProvisionedController;
        deviceProvisionedControllerImpl.addCallback(anonymousClass4);
        boolean zIsCurrentUserSetup = deviceProvisionedControllerImpl.isCurrentUserSetup();
        NetworkControllerImpl$$ExternalSyntheticLambda12 networkControllerImpl$$ExternalSyntheticLambda12 = new NetworkControllerImpl$$ExternalSyntheticLambda12();
        networkControllerImpl$$ExternalSyntheticLambda12.f$0 = this;
        networkControllerImpl$$ExternalSyntheticLambda12.f$1 = zIsCurrentUserSetup;
        VarHandle.storeStoreFence();
        handler2.post(networkControllerImpl$$ExternalSyntheticLambda12);
        WifiManager.ScanResultsCallback scanResultsCallback = new WifiManager.ScanResultsCallback() { // from class: com.android.systemui.statusbar.connectivity.NetworkControllerImpl.5
            @Override // android.net.wifi.WifiManager.ScanResultsCallback
            public final void onScanResultsAvailable() {
                NetworkControllerImpl networkControllerImpl = NetworkControllerImpl.this;
                networkControllerImpl.mNoNetworksAvailable = true;
                Iterator<ScanResult> it = networkControllerImpl.mWifiManager.getScanResults().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (!it.next().SSID.equals(((WifiState) NetworkControllerImpl.this.mWifiSignalController.mCurrentState).ssid)) {
                        NetworkControllerImpl.this.mNoNetworksAvailable = false;
                        break;
                    }
                }
                NetworkControllerImpl networkControllerImpl2 = NetworkControllerImpl.this;
                boolean z = networkControllerImpl2.mNoDefaultNetwork;
                if (z) {
                    networkControllerImpl2.mCallbackHandler.setConnectivityStatus(z, true ^ networkControllerImpl2.mInetCondition, networkControllerImpl2.mNoNetworksAvailable);
                }
            }
        };
        if (wifiManager != null) {
            ConcurrencyHelpers$$ExternalSyntheticLambda0 concurrencyHelpers$$ExternalSyntheticLambda0 = new ConcurrencyHelpers$$ExternalSyntheticLambda0();
            concurrencyHelpers$$ExternalSyntheticLambda0.f$0 = handler2;
            VarHandle.storeStoreFence();
            wifiManager.registerScanResultsCallback(concurrencyHelpers$$ExternalSyntheticLambda0, scanResultsCallback);
        }
        connectivityManager.registerDefaultNetworkCallback(new ConnectivityManager.NetworkCallback() { // from class: com.android.systemui.statusbar.connectivity.NetworkControllerImpl.6
            public Network mLastNetwork;
            public NetworkCapabilities mLastNetworkCapabilities;

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                NetworkCapabilities networkCapabilities2 = this.mLastNetworkCapabilities;
                boolean z = networkCapabilities2 != null && networkCapabilities2.hasCapability(16);
                boolean zHasCapability = networkCapabilities.hasCapability(16);
                if (network.equals(this.mLastNetwork) && zHasCapability == z) {
                    int[] iArrM2571$$Nest$mgetProcessedTransportTypes = NetworkControllerImpl.m2571$$Nest$mgetProcessedTransportTypes(NetworkControllerImpl.this, networkCapabilities);
                    Arrays.sort(iArrM2571$$Nest$mgetProcessedTransportTypes);
                    NetworkCapabilities networkCapabilities3 = this.mLastNetworkCapabilities;
                    int[] iArrM2571$$Nest$mgetProcessedTransportTypes2 = networkCapabilities3 != null ? NetworkControllerImpl.m2571$$Nest$mgetProcessedTransportTypes(NetworkControllerImpl.this, networkCapabilities3) : null;
                    if (iArrM2571$$Nest$mgetProcessedTransportTypes2 != null) {
                        Arrays.sort(iArrM2571$$Nest$mgetProcessedTransportTypes2);
                    }
                    if (Arrays.equals(iArrM2571$$Nest$mgetProcessedTransportTypes, iArrM2571$$Nest$mgetProcessedTransportTypes2)) {
                        return;
                    }
                }
                this.mLastNetwork = network;
                this.mLastNetworkCapabilities = networkCapabilities;
                NetworkControllerImpl.this.mLastDefaultNetworkCapabilities = networkCapabilities;
                String str = NetworkControllerImpl.SSDF.format(Long.valueOf(System.currentTimeMillis())) + ",onCapabilitiesChanged: network=" + network + ",networkCapabilities=" + networkCapabilities;
                NetworkControllerImpl networkControllerImpl = NetworkControllerImpl.this;
                String[] strArr = networkControllerImpl.mHistory;
                int i = networkControllerImpl.mHistoryIndex;
                strArr[i] = str;
                networkControllerImpl.mHistoryIndex = (i + 1) % 16;
                networkControllerImpl.updateConnectivity();
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onLost(Network network) {
                this.mLastNetwork = null;
                this.mLastNetworkCapabilities = null;
                NetworkControllerImpl.this.mLastDefaultNetworkCapabilities = null;
                String str = NetworkControllerImpl.SSDF.format(Long.valueOf(System.currentTimeMillis())) + ",onLost: network=" + network;
                NetworkControllerImpl networkControllerImpl = NetworkControllerImpl.this;
                String[] strArr = networkControllerImpl.mHistory;
                int i = networkControllerImpl.mHistoryIndex;
                strArr[i] = str;
                networkControllerImpl.mHistoryIndex = (i + 1) % 16;
                networkControllerImpl.updateConnectivity();
            }
        }, handler2);
        NetworkControllerImpl$$ExternalSyntheticLambda6 networkControllerImpl$$ExternalSyntheticLambda6 = new NetworkControllerImpl$$ExternalSyntheticLambda6();
        networkControllerImpl$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        this.mPhoneStateListener = networkControllerImpl$$ExternalSyntheticLambda6;
        dumpManager.registerNormalDumpable("NetworkController", this);
    }
}
